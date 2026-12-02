package com.sqx.app.hairdresser.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.appointment.db.service.IAppointmentService;
import com.sqx.app.appointment.domain.entity.Appointment;
import com.sqx.app.hairdresser.db.mapper.HairdresserMapper;
import com.sqx.app.hairdresser.db.service.impl.IHairdresserServiceImpl;
import com.sqx.app.hairdresser.domain.bo.*;
import com.sqx.app.hairdresser.domain.vo.BusyHourBO;
import com.sqx.app.hairdresser.domain.vo.BusyHourVO;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import com.sqx.app.hairdresser.db.service.IHairdresserService;
import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.sqx.app.hairdresser.service.HairdresserService;
import com.sqx.app.hairdresserItem.db.service.IHairdresserItemService;
import com.sqx.app.hairdresserItem.domain.entity.HairdresserItem;
import com.sqx.app.production.db.mapper.ProductionMapper;
import com.sqx.app.production.db.service.IProductionService;
import com.sqx.app.production.domain.entity.Production;
import com.sqx.app.timePeriod.db.service.ITimePeriodService;
import com.sqx.app.timePeriod.domain.entity.TimePeriod;
import com.sqx.app.utils.DateUtil;
import com.sqx.app.utils.model.StartAndEndDate;
import com.sqx.app.wallet.db.service.IUserMoneyService;
import com.sqx.app.wallet.domain.entity.UserMoney;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.common.core.utils.Md5Utils;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 发型师信息 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
@Service
public class HairdresserServiceImpl implements HairdresserService {

    @Resource
    private IHairdresserService iHairdresserService;
    @Resource
    private IProductionService iProductionService;
    @Resource
    private HairdresserMapper hairdresserMapper;
    @Resource
    private IAppointmentService iAppointmentService;
    @Resource
    private ITimePeriodService iTimePeriodService;
    @Resource
    private IHairdresserItemService iHairdresserItemService;
    @Resource
    private IUserService iUserService;
    @Resource
    private IUserMoneyService iUserMoneyService;

    @Override
    public void saveInfo(HairdresserSaveBo hairdresserSaveBo) {
        Hairdresser hairdresser = new Hairdresser();
        BeanUtils.copyProperties(hairdresserSaveBo, hairdresser);
        hairdresser.setStatus(0);

        iHairdresserService.save(hairdresser);
    }

    @Override
    public IPage<HairdresserVo> pageInfo(HairdresserPageBo hairdresserPageBo) {
        Page<Hairdresser> initPage = PageUtil.initPage(hairdresserPageBo.getPage(), hairdresserPageBo.getLimit());
        IPage<HairdresserVo> iPage = iHairdresserService.pageInfo(initPage, hairdresserPageBo);
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            List<Long> hairdresserIds = iPage.getRecords().stream().map(Hairdresser::getId).collect(Collectors.toList());
            List<Appointment> appointments = iAppointmentService.list(new LambdaQueryWrapper<Appointment>().in(Appointment::getHairdresserId, hairdresserIds));
            Map<Long, Long> appointmentMap = appointments.stream().collect(Collectors.groupingBy(Appointment::getHairdresserId, Collectors.counting()));

            Map<Long, LocalTime> appointmentTimeMap = getFirstAppointmentTime(hairdresserIds);

            for (HairdresserVo vo : iPage.getRecords()) {
                if (appointmentMap.containsKey(vo.getId())) {
                    vo.setAppointmentCount(appointmentMap.getOrDefault(vo.getId(), 0L));
                }

                if (appointmentTimeMap.containsKey(vo.getId())) {
                    vo.setAppointmentTime(appointmentTimeMap.get(vo.getId()));
                }

                vo.setProductionCount(countHairdresserProduction(vo.getId()));
            }
        }

        return iPage;
    }

    private Long countHairdresserProduction(Long hairdresserId) {
        QueryWrapper<Production> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Production::getHairdresserId, hairdresserId);

        return iProductionService.count(queryWrapper);
    }

    private Map<Long, LocalTime> getFirstAppointmentTime(List<Long> hairdresserIds) {
        Map<Long, LocalTime> timeMap = new HashMap<>();

        // 只查询一次 TimePeriod 列表
        List<TimePeriod> timePeriodList = iTimePeriodService.list(
                new LambdaQueryWrapper<TimePeriod>().orderByAsc(TimePeriod::getStartTime)
        );

        // 如果没有时间段定义，直接返回空 map 或 null
        if (timePeriodList == null || timePeriodList.isEmpty()) {
            for (Long hairdresserId : hairdresserIds) {
                timeMap.put(hairdresserId, null);
            }
            return timeMap;
        }

        // 构建 id 集合用于快速判断是否存在
        Set<Long> allPeriodIds = new HashSet<>();
        for (TimePeriod period : timePeriodList) {
            if (period.getId() != null) {
                allPeriodIds.add(period.getId());
            }
        }

        // 当前日期
        LocalDate today = LocalDate.now();

        // 为每个发型师处理
        for (Long hairdresserId : hairdresserIds) {
            if (hairdresserId == null) {
                timeMap.put(null, null);
                continue;
            }

            // 查询该发型师今天的预约
            QueryWrapper<Appointment> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(Appointment::getHairdresserId, hairdresserId)
                    .eq(Appointment::getAppointmentDate, today);

            List<Appointment> appointments = iAppointmentService.list(queryWrapper);

            // 收集已被该发型师占用的时间段 ID
            Set<Long> occupiedPeriodIds = new HashSet<>();
            for (Appointment appointment : appointments) {
                Long timePeriodId = appointment.getTimePeriodId();
                if (timePeriodId != null && allPeriodIds.contains(timePeriodId)) {
                    occupiedPeriodIds.add(timePeriodId);
                }
            }

            // 遍历预加载的时间段列表，找第一个未被占用的
            LocalTime firstAvailableTime = null;
            for (TimePeriod period : timePeriodList) {
                if (!occupiedPeriodIds.contains(period.getId())) {
                    firstAvailableTime = period.getStartTime();
                    break;
                }
            }

            // 存入结果
            timeMap.put(hairdresserId, firstAvailableTime);
        }

        return timeMap;
    }

    @Override
    public HairdresserVo info(HairdresserInfoBo hairdresserInfoBo) {
        Hairdresser hairdresser = iHairdresserService.getById(hairdresserInfoBo.getId());
        if (Objects.isNull(hairdresser)) {
            throw new BizException("信息不存在");
        }

        HairdresserVo vo = new HairdresserVo();
        BeanUtils.copyProperties(hairdresser, vo);

        UserEntity userEntity = iUserService.getById(hairdresser.getUserId());
        if (Objects.nonNull(userEntity)) {
            vo.setAvatar(userEntity.getAvatar());
        }

        List<Production> productionList = getHairdresserProductionList(hairdresser.getId());
        vo.setProductionList(productionList);
        return vo;
    }

    private List<Production> getHairdresserProductionList(Long hairdresserId) {
        QueryWrapper<Production> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Production::getHairdresserId, hairdresserId)
                .orderByAsc(Production::getSort);

        return iProductionService.list(queryWrapper);
    }

    @Override
    public void updateInfo(HairdresserUpdateBo hairdresserUpdateBo) {
        Hairdresser hairdresser = new Hairdresser();
        BeanUtils.copyProperties(hairdresserUpdateBo, hairdresser);

        iHairdresserService.updateById(hairdresser);


        List<HairdresserItem> items = new ArrayList<>(hairdresserUpdateBo.getItemIds().size());
        if (CollectionUtils.isNotEmpty(hairdresserUpdateBo.getItemIds())) {
            // 删除旧服务
            iHairdresserItemService.remove(new LambdaQueryWrapper<HairdresserItem>()
                    .eq(HairdresserItem::getHairdresserId, hairdresserUpdateBo.getId())
            );

            for (Long itemId : hairdresserUpdateBo.getItemIds()) {
                HairdresserItem item = new HairdresserItem();
                item.setHairdresserId(hairdresser.getId());
                item.setItemId(itemId);

                items.add(item);
            }

            iHairdresserItemService.saveBatch(items);
        }

        List<Production> productions = new ArrayList<>(hairdresserUpdateBo.getProductionItems().size());
        if (CollectionUtils.isNotEmpty(hairdresserUpdateBo.getProductionItems())) {
            // 删除旧作品
            iProductionService.remove(new LambdaQueryWrapper<Production>()
                    .eq(Production::getHairdresserId, hairdresserUpdateBo.getId())
            );

            for (HairdresserUpdateBo.ProductionItem productionItem : hairdresserUpdateBo.getProductionItems()) {
                Production production = new Production();
                production.setShopId(hairdresser.getShopId());
                production.setHairdresserId(hairdresser.getId());
                production.setTitle(productionItem.getTitle());
                production.setImg(productionItem.getImg());
                production.setSort(productionItem.getSort());

                productions.add(production);
            }
        }

        iProductionService.saveBatch(productions);
    }

    @Override
    public void delete(HairdresserInfoBo hairdresserInfoBo) {
        iHairdresserService.removeById(hairdresserInfoBo.getId());
    }

    @Override
    public IPage<HairdresserVo> pageByItem(HairdresserPageByItemBo hairdresserPageByItemBo) {
        Page<Hairdresser> initPage = PageUtil.initPage(hairdresserPageByItemBo.getPage(), hairdresserPageByItemBo.getLimit());

        return hairdresserMapper.pageByItem(initPage, hairdresserPageByItemBo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void save(HairdresserSaveBo hairdresserSaveBo) {
        Hairdresser hairdresser = new Hairdresser();
        BeanUtils.copyProperties(hairdresserSaveBo, hairdresser);
        hairdresser.setStatus(0);

        // 登录注册
        UserEntity user = iUserService.getByPhone(hairdresserSaveBo.getPhone());
        if (Objects.nonNull(user)) {
            // 已经注册过
            hairdresser.setUserId(user.getUserId());

            iUserService.update(new LambdaUpdateWrapper<UserEntity>()
                    .eq(UserEntity::getUserId, hairdresser.getUserId())
                    .set(UserEntity::getIsHairdresser, 1));
        } else {
            UserEntity hairdresserUser = new UserEntity();
            hairdresserUser.setUserName("理发师" + hairdresserSaveBo.getPhone().substring(8));
            hairdresserUser.setPhone(hairdresserSaveBo.getPhone());
            hairdresserUser.setStatus(1);
            hairdresserUser.setUserType(0);
            hairdresserUser.setIsVip(0);
            hairdresserUser.setInvitationCode(GenUtil.genInviteCode(hairdresserSaveBo.getPhone()));
            hairdresserUser.setIsHairdresser(1);

            String encryptPassword = Md5Utils.md5s(hairdresserSaveBo.getPhone());
            hairdresserUser.setPassword(encryptPassword);
            iUserService.save(hairdresserUser);

            UserMoney userMoney = new UserMoney();
            userMoney.setUserId(hairdresserUser.getUserId());
            userMoney.setMoney(BigDecimal.ZERO);
            iUserMoneyService.save(userMoney);
        }

        iHairdresserService.save(hairdresser);

        List<HairdresserItem> items = new ArrayList<>(hairdresserSaveBo.getItemIds().size());
        if (CollectionUtils.isNotEmpty(hairdresserSaveBo.getItemIds())) {
            for (Long itemId : hairdresserSaveBo.getItemIds()) {
                HairdresserItem item = new HairdresserItem();
                item.setHairdresserId(hairdresser.getId());
                item.setItemId(itemId);

                items.add(item);
            }

            iHairdresserItemService.saveBatch(items);
        }

        List<Production> productions = new ArrayList<>(hairdresserSaveBo.getProductionItems().size());
        if (CollectionUtils.isNotEmpty(hairdresserSaveBo.getProductionItems())) {
            for (HairdresserSaveBo.ProductionItem productionItem : hairdresserSaveBo.getProductionItems()) {
                Production production = new Production();
                production.setShopId(hairdresser.getShopId());
                production.setHairdresserId(hairdresser.getId());
                production.setTitle(productionItem.getTitle());
                production.setImg(productionItem.getImg());
                production.setSort(productionItem.getSort());

                productions.add(production);
            }
        }

        iProductionService.saveBatch(productions);
    }

    @Override
    public Long countShopHairdresser(Long shopId) {
        return iHairdresserService.count(new LambdaQueryWrapper<Hairdresser>()
                .eq(Hairdresser::getShopId, shopId)
        );
    }

    @Override
    public HairdresserVo hairdresserInfo(Long userId) {
        Hairdresser hairdresser = iHairdresserService.getByUserId(userId);
        if (Objects.isNull(hairdresser)) {
            throw new BizException("理发师不存在");
        }

        HairdresserVo vo = new HairdresserVo();
        BeanUtils.copyProperties(hairdresser, vo);

        UserEntity user = iUserService.getById(userId);
        if (Objects.nonNull(user)) {
            vo.setAvatar(user.getAvatar());
        }

        return vo;
    }

    @Override
    public void remove(HairdresserRemoveBo hairdresserRemoveBo) {
        iHairdresserService.update(new LambdaUpdateWrapper<Hairdresser>()
                .eq(Hairdresser::getId, hairdresserRemoveBo.getHairdresserId())
                .set(Hairdresser::getStatus, 3)
        );
    }

    @Override
    public void updateStatus(HairdresserUpdateStatusBo hairdresserUpdateStatusBo) {
        iHairdresserService.update(new LambdaUpdateWrapper<Hairdresser>()
                .eq(Hairdresser::getId, hairdresserUpdateStatusBo.getHairdresserId())
                .set(Hairdresser::getStatus, hairdresserUpdateStatusBo.getStatus())
        );
    }

    @Override
    public BusyHourVO busyHour(BusyHourBO busyHourBO) {
        // 获取所有时间
        List<LocalDate> next7Days = DateUtil.getNext7Days();

        // 全天营业时间段
        List<TimePeriod> timePeriods = iTimePeriodService.list();

        StartAndEndDate startAndEndDate = DateUtil.get7DayDateRange();

        // 查询理发师已预约时间段
        List<Appointment> appointments = iAppointmentService.list(new LambdaQueryWrapper<Appointment>()
                .eq(Appointment::getHairdresserId, busyHourBO.getHairdresserId())
                .between(Appointment::getAppointmentDate, startAndEndDate.getStartDate(), startAndEndDate.getEndDate())
        );

        Map<LocalDate, List<Appointment>> appointmentsByDate = appointments.stream()
                .collect(Collectors.groupingBy(Appointment::getAppointmentDate));


        List<BusyHourVO.DayBusyInfo> dayBusyInfos = new ArrayList<>();
        for (LocalDate date : next7Days) {
            List<Appointment> apptsOnDay = appointmentsByDate.getOrDefault(date, Collections.emptyList());

            // 判断当天是否有预约
            boolean hasAppointment = !apptsOnDay.isEmpty();

            // 提取当天所有被占用的 timePeriodId
            Set<Long> busyTimePeriodIds = apptsOnDay.stream()
                    .map(Appointment::getTimePeriodId)
                    .collect(Collectors.toSet());

            // 为每个营业时间段生成 TimeSlot
            List<BusyHourVO.TimeSlot> timeSlots = timePeriods.stream().map(tp -> {
                BusyHourVO.TimeSlot slot = new BusyHourVO.TimeSlot();
                slot.setTimePeriodId(tp.getId());
                slot.setStartTime(tp.getStartTime());
                slot.setEndTime(tp.getEndTime());
                slot.setBusy(busyTimePeriodIds.contains(tp.getId()));
                return slot;
            }).collect(Collectors.toList());

            BusyHourVO.DayBusyInfo dayInfo = new BusyHourVO.DayBusyInfo();
            dayInfo.setDate(date);
            dayInfo.setHasAppointment(hasAppointment);
            dayInfo.setTimeSlots(timeSlots);
            dayBusyInfos.add(dayInfo);
        }

        BusyHourVO vo = new BusyHourVO();
        vo.setDayBusyInfos(dayBusyInfos);
        return vo;
    }
}
