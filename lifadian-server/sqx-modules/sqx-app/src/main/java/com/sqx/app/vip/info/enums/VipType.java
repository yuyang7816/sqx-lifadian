package com.sqx.app.vip.info.enums;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2025/7/8
 */
public enum VipType {
    MONTH(1, "月会员", 30),
    QUARTER(2, "季会员", 90),
    YEAR(3, "年会员", 365),
    ;

    private final Integer code;
    private final String desc;
    private final Integer day;

    VipType(Integer code, String desc, Integer day) {
        this.code = code;
        this.desc = desc;
        this.day = day;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public Integer getDay() {
        return day;
    }

    private static final Map<Integer, Integer> VIP_DAY_MAP = new HashMap<>();

    static {
        Arrays.stream(VipType.values())
                .forEach(vip -> VIP_DAY_MAP.put(vip.getCode(), vip.getDay()));
    }

    /**
     * 获取会员天数
     * @param code 会员类型
     * @return 会员天数
     */
    public static Integer getVipDay(Integer code) {
        return code == null ? null : VIP_DAY_MAP.get(code);
    }
}
