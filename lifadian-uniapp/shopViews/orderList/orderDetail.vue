<template>
	<view>
		<view class="container_detail flex align-center">
			<image src="/static/image/icon/shizhong.png" mode="" style="width: 86rpx;height: 86rpx;display: block;"></image>
			<view class="">
				<view class="f34 mainColor">{{orderStatusText(orderInfo.status)}}</view>
				<!-- <view class="c51 f24">订单已提交</view> -->
			</view>
		</view>
		<view class="container_detail">
			<view class="f32">{{orderInfo.shopName || ''}}</view>
			<!-- <view class="c99 f24" style="margin: 5rpx 0;">订单编号：{{orderInfo.orderNo||''}}</view> -->

			<view class="c99 f24 flex align-center" style="margin: 26rpx 0;" @click="copyData(orderInfo.orderNo)">
				订单编号：{{orderInfo.orderNo||''}}<up-icon name="file-text" size="20"></up-icon></view>

			<view class="c99 f24">创建时间：{{orderInfo.createTime||''}}</view>
		</view>
		<view class="container_detail">
			<view class="f32">预约详情</view>
			<view class="c99 f24 " style="margin: 26rpx 0;">预定人：<text class="c33">{{orderInfo.appointmentName || ''}}</text>
			</view>
			<view class="  flex align-center justify-between" style="margin: 26rpx 0;" v-if="orderInfo.appointmentPhone"
				@click="callUser(orderInfo.appointmentPhone)">
				<view class="c99 f24">预定手机号：<text class="c33">{{maskedPhone(orderInfo.appointmentPhone) || '暂无'}}</text></view>
				<image src="/employeeVIews/static/dianhua.png" style="width: 34rpx;height: 34rpx;"></image>
			</view>
			<view class="c99 f24 " style="margin: 26rpx 0;">预定服务：<text class="c33">{{orderInfo.itemName || ''}}</text></view>
			<view class="c99 f24 " style="margin: 26rpx 0;">预定时间：<text
					class="c33">{{orderInfo.appointmentDate?orderInfo.appointmentDate:''}}
					{{orderInfo.startTime?orderInfo.startTime.slice(0,5):''}} ~
					{{orderInfo.endTime?orderInfo.endTime.slice(0,5):''}}</text>
			</view>
			<view class="c99 f24">预定发型师：<text class="c33">{{orderInfo.hairdresserName || ''}}</text></view>
			<view class=" flex justify-between align-center" style="margin-top: 26rpx ;">
				<view class="f26">小计：</view>
				<view class="f30">￥{{orderInfo.amount||'0'}}</view>
			</view>
		</view>
		<view class="container_detail" style="padding-bottom: 10rpx;">
			<view class="f32">订单详情</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.status == 0">
				<view class="c99">应付金额：</view>
				<view class="f30">￥{{orderInfo.amount||'0'}}</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-else>
				<view class="c99">实付金额：</view>
				<view class="f30">￥{{orderInfo.amount||'0'}}</view>
			</view>

			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.couponAmount > 0">
				<view class="c99">优惠券抵扣：</view>
				<view class="f30">￥{{orderInfo.couponAmount||'0'}}</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.cardAmount > 0">
				<view class="c99">U礼卡抵扣：</view>
				<view class="f30">￥{{orderInfo.cardAmount||'0'}}</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.updateTime">
				<view class="c99">付款时间：</view>
				<view class="f30">{{orderInfo.updateTime || ''}}</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;"
				v-if="orderInfo.platform&&orderInfo.status!=0">
				<view class="c99">支付方式：</view>
				<view class="f30" v-if="orderInfo.platform == 5">零钱</view>
				<view class="f30" v-if="orderInfo.platform == 2">支付宝</view>
				<view class="f30" v-if="orderInfo.platform == 1">微信</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.verifyTime">
				<view class="c99">核销时间：</view>
				<view class="f30">{{orderInfo.verifyTime||''}}</view>
			</view>
		</view>
		<view style="height: 180rpx;"></view>
		<view class="bg fixedBox" v-if="orderInfo.status == 1">
			<view class="flex align-center" style="width: calc(100% - 60rpx);margin: auto;">
				<view class="btnblack_border" @click="showTj = true">修改预约时间</view>
				<view class="btnblack" @click="orderVerify">核销订单</view>
			</view>
		</view>

		<!-- 修改预约时间弹框 -->
		<up-modal :show="showTj" title="修改预约时间" :showConfirmButton="false" :closeOnClickOverlay="true"
			@close="showTj = false">
			<view class="slot-content">
				<view class="">
					<view class="flex align-center justify-between yj_item" @click="dateShow = true">
						<view class="f28">预约日期</view>
						<view class="flex align-center">
							<view class="f26" style="color: #666666;margin-right: 10rpx;">{{appointmentDate||''}}</view>
							<u-icon name="arrow-right" color="#666666" size="12"></u-icon>
						</view>
					</view>
					<view class="flex align-center justify-between yj_item" @click="showYyTime">
						<view class="f28">预约时间</view>
						<view class="flex align-center" v-if="timeInfo.startTime&&timeInfo.endTime">
							<view class="f26" style="color: #666666;margin-right: 10rpx;" v-if="timeInfo.startTime&&timeInfo.endTime">
								{{timeInfo.startTime?timeInfo.startTime.slice(0,5):''}} ~
								{{timeInfo.endTime?timeInfo.endTime.slice(0,5):''}}
							</view>
							<view class="f26" style="color: #666666;margin-right: 10rpx;" v-else>
								{{orderInfo.startTime?orderInfo.startTime.slice(0,5):''}} ~
								{{orderInfo.endTime?orderInfo.endTime.slice(0,5):''}}
							</view>
							<u-icon name="arrow-right" color="#666666" size="12" style="margin-top: 2rpx;"></u-icon>
						</view>
						<view class="flex align-center" v-else>
							<view class="f26" style="color: #666666;margin-right: 10rpx;">请选择预约时间段</view>
							
							<u-icon name="arrow-right" color="#666666" size="12" style="margin-top: 2rpx;"></u-icon>
						</view>
					</view>
					<view class="yjConfirmBtn" @click="updateAppointment">确定</view>
				</view>
			</view>
		</up-modal>
		<!-- 预约时间组件 -->
		<up-popup :show="timeListShow" @close="timeListShow = false" :closeable="true" round="12">
			<view>
				<view class="text-center text-bold padding-top-xl padding-bottom-sm">请选择预约时间</view>
				<view class="flex align-center flex-wrap padding">
					<view class="time_box" v-for="item,index in timePeriodList" :key="index"
						:class="item.isSelTime == false?'time_':'time_aic'" @click="chooseItemTime(item)">
						<view class="">{{item.startTime.slice(0,5)}}</view>
						<view class="">|</view>
						<view class="">{{item.endTime.slice(0,5)}}</view>
					</view>
				</view>
			</view>
		</up-popup>
		<!-- 预约日期组件 -->
		<up-calendar :show="dateShow" @confirm="confirmDate" @close="dateShow = false"></up-calendar>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance,
		computed
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();

	// 修改预约时间
	const showTj = ref(false)
	const timeListShow = ref(false);
	const timePeriodList = reactive([]); //当前发型师所有预约时间区间
	// 获取当前时间
	const now = new Date();
	const currentHour = now.getHours();
	const currentMinute = now.getMinutes();
	const appointmentDate = ref('');
	const dateShow = ref(false);
	const timeInfo = reactive({});
	// 获取发型师预约时间
	const getTime = (appointmentDate) => {
		proxy.$http.postJson('/app/appointment/timePeriod', {
			hairdresserId: orderInfo.hairdresserId,
			appointmentDate: appointmentDate
		}).then(res => {
			if (res.code == 0) {
				let currentDate = formatDate(new Date());
				let isSelTime = false;

				// 判断已预约数组不可选择
				timePeriodList.splice(0, timePeriodList.length, ...res.data.timePeriodList)
				// 遍历时间段数组，判断当前时间之后的时间是可以预约的
				// 获取当前时间（时、分）
				const now = new Date();
				const currentHour = now.getHours();
				const currentMinute = now.getMinutes();
				const currentTotalMinutes = currentHour * 60 + currentMinute;
				// 遍历并判断是否可预约
				let timePeriodIdList = new Set(res.data.appointmentList.map(item => item.timePeriodId));
				timePeriodList.forEach(period => {
					const [startHour, startMinute] = period.startTime.split(':').map(Number);
					const startTotalMinutes = startHour * 60 + startMinute;
					let isFutureTime = null;
					let isNotBooked = null;
					if (currentDate == appointmentDate) {
						// 判断：开始时间是否在当前时间之后，且该时间段 ID 不在已预约列表中
						isFutureTime = startTotalMinutes > currentTotalMinutes;
						isNotBooked = !timePeriodIdList.has(period.id);
					}
					// 两个条件都满足才可预约
					period.isSelTime = isFutureTime && isNotBooked;
				});

				console.log(timePeriodList, "timePeriodList")

			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const showYyTime = () => {
		if (!appointmentDate.value) {
			uni.showToast({
				title: '请先选择预约日期',
				icon: 'none'
			})
			return
		}
		timeListShow.value = true
	};

	// 选择预约时间
	const chooseItemTime = (item) => {
		if (item.isSelTime == false) {
			uni.showToast({
				title: '该时间段已过期,请重新选择',
				icon: 'none'
			})
		} else {
			Object.assign(timeInfo, item)
			timeListShow.value = false
		}
	};
	const confirmDate = (e) => {
		orderInfo.startTime = ''
		orderInfo.endTime = ''
		Object.keys(timeInfo).forEach(keys => {
			delete timeInfo[keys]
		})
		appointmentDate.value = e[0]
		dateShow.value = false
		getTime(appointmentDate.value)
		console.log(e, "eeeeeeeee")
	};


	// 格式化函数：将 Date 对象转为 YYYY-MM-DD
	const formatDate = (date) => {
		const year = date.getFullYear();
		// getMonth() 返回 0-11，所以需要 +1，并补零
		const month = String(date.getMonth() + 1).padStart(2, '0');
		// getDate() 返回日期，补零
		const day = String(date.getDate()).padStart(2, '0');

		return `${year}-${month}-${day}`;
	};

	const updateAppointment = () => {
		let data = {
			timePeriodId: timeInfo.id,
			id: orderId.value,
			appointmentDate: appointmentDate.value,
			appointmentId: orderInfo.appointmentId
		}
		uni.showLoading({
			title: '修改中...'
		})
		proxy.$http.postJson('/app/order/update', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '修改成功',
					icon: 'none'
				})
				setTimeout(() => {
					showTj.value = false
					getOrderDetail()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	}



	// 手机号隐藏
	const maskedPhone = (phone) => {
		const val = phone;
		if (val.length < 7) return val;
		return val.slice(0, 3) + '****' + val.slice(-4);
	};
	const callUser = (phone) => {
		uni.makePhoneCall({
			phoneNumber: orderInfo.appointmentPhone
		});
	};
	// 复制内容
	const copyData = (data) => {
		uni.setClipboardData({
			data: data,
			success: r => {
				uni.showToast({
					title: '复制成功'
				})
			}
		});
	};
	const orderVerify = () => {
		uni.showModal({
			title: "提示",
			content: "确认核销该订单吗?",
			success: function(res) {
				if (res.confirm) {
					let data = {
						id: orderId.value
					}
					proxy.$http.postJson("/app/order/verify", data).then(res => {
						uni.hideLoading()
						if (res && res.code == 0) {
							console.log(res)
							uni.showToast({
								title: '核销成功'
							})
							setTimeout(() => {
								getOrderDetail()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: "none"
							})
						}
					})
				}
			}
		})
	};
	const orderInfo = reactive({});
	// 获取订单详情
	const getOrderDetail = () => {
		let data = {
			id: orderId.value
		}
		proxy.$http.postJson('/app/order/info', data).then(res => {
			if (res.code == 0) {
				Object.assign(orderInfo, res.data)
				appointmentDate.value = res.data.appointmentDate
				timeInfo.id = res.data.timePeriodId
				timeInfo.startTime = res.data.startTime
				timeInfo.endTime = res.data.endTime
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const orderStatusText = (val) => {
		switch (val) {
			case 0:
				return '待支付';
			case 1:
				return '待使用';
			case 2:
				return '已完成';
			case 3:
				return '已取消';
			case 4:
				return '退款中';
			case 5:
				return '已退款';
		}
	};

	const platformTypeText = (val) => { //支付平台 1微信 2支付宝 3paypal 4stripe 5余额
		switch (val) {
			case 1:
				return '微信';
			case 2:
				return '支付宝';
			case 4:
				return '余额'
		}
	};


	const orderId = ref('');
	onLoad(option => {
		if (option.orderId) {
			orderId.value = option.orderId
			getOrderDetail()
		}
	});
	onShow(() => {});

	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #F5F5F5;
	}

	.time_aic {
		width: calc((100% - 62rpx)/5);
		padding: 10rpx 0;
		// background-color: #ff3056;
		border: solid 1rpx #FF224C;
		border-radius: 24rpx;
		color: #FF224C;
		margin-right: 10rpx;
		margin-bottom: 15rpx;
		font-size: 26rpx;
		text-align: center;
	}

	.time_ {
		width: calc((100% - 54rpx)/5);
		padding: 10rpx 0;
		background-color: #F7F7F7;
		border-radius: 24rpx;
		color: #333333;
		margin-right: 10rpx;
		margin-bottom: 15rpx;
		font-size: 26rpx;
		text-align: center;
	}

	.time_box:nth-child(5n) {
		margin-right: 0 !important;
	}

	.yjConfirmBtn {
		background-color: #000000;
		height: 87rpx;
		line-height: 90rpx;
		border-radius: 16rpx;
		padding: 0rpx 20rpx;
		width: calc(100% - 40rpx);
		margin: auto;
		color: #FFFFFF;
		text-align: center;
		font-size: 26rpx;
	}

	.slot-content {
		width: 100%;
	}

	.yj_item {
		background-color: #F7F7F7;
		height: 87rpx;
		line-height: 90rpx;
		border-radius: 16rpx;
		padding: 0rpx 20rpx;
		width: calc(100% - 40rpx);
		margin: auto;
		margin-bottom: 30rpx;
	}

	.payBtn {
		background-color: #E3193F;
		border-radius: 44rpx;
		height: 88rpx;
		color: #FFFFFF;
		text-align: center;
		line-height: 88rpx;
		width: 100%;
		margin-top: 50rpx;
	}

	:deep().u-checkbox {
		margin: 0rpx !important;
	}

	:deep().u-radio__text {
		font-size: 28rpx !important;
		color: #333333 !important;
	}

	:deep().u-radio {
		// justify-content: space-between;
		width: 100%;
	}

	:deep().u-radio__icon-wrap {
		// background-color: #272833 !important;
		// border: solid #CCCCCC 1rpx !important;
		border-color: #CCCCCC !important;
	}

	:deep() .u-checkbox__icon-wrap--circle {
		width: 32rpx !important;
		height: 32rpx !important;
		margin-top: 6rpx;
		margin-left: 10rpx;
	}

	.fixedBox {
		position: fixed;
		bottom: 0;
		width: 100%;
		background-color: #FFFFFF;
		padding: 30rpx 0;
	}

	.c51 {
		color: #515151;
	}

	.container_detail {
		width: calc(100% - 100rpx);
		margin: auto;
		border-radius: 24rpx;
		background-color: #FFFFFF;
		padding: 30rpx 20rpx;
		margin-top: 20rpx;
	}

	.btnGray {
		background-color: #F5F5F5;
		color: #999999;
		font-size: 24rpx;
		border-radius: 8rpx;
		width: 49%;
		height: 80rpx;
		text-align: center;
		line-height: 80rpx;
		margin-left: 20rpx;
	}

	.btnblack_border {
		border: #000000 1rpx solid;
		color: #000000;
		font-size: 24rpx;
		border-radius: 8rpx;
		width: 49%;
		height: 76rpx;
		text-align: center;
		line-height: 80rpx;
	}

	.btnblack {
		background-color: #000000;
		color: #FFFFFF;
		font-size: 24rpx;
		border-radius: 8rpx;
		width: 49%;
		height: 80rpx;
		text-align: center;
		line-height: 80rpx;
		margin-left: 20rpx;
	}
</style>