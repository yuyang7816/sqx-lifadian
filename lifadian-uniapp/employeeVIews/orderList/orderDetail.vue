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
			<view class="c99 f24" style="margin: 26rpx 0;">订单编号：{{orderInfo.orderNo||''}}</view>
			<view class="c99 f24">创建时间：{{orderInfo.createTime||''}}</view>
		</view>
		<view class="container_detail">
			<view class="f32">预约详情</view>
			<view class="c99 f24 " style="margin: 26rpx 0;">预定人：<text class="c33">{{orderInfo.appointmentName || ''}}</text>
			</view>
			<view class="  flex align-center justify-between" style="margin: 26rpx 0;"
				@click="makePhoneCall(orderInfo.appointmentPhone)">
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
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.platform">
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
		<!-- <view class="container_detail" v-if="orderInfo.status == 0">
			<view class="f26 flex justify-between align-center"
				@click="routerGo('/my/uGiftCard/uCard?choose=choose&index=1')">
				<view class="f26  c99">U礼卡：</view>
				<view class=" flex align-center">
					<view class="f26" v-if="Object.keys(cardInfo).length > 0">{{cardInfo.name}}</view>
					<view class="f26" v-else>选择U礼卡支付</view>
					<u-icon name="arrow-right" color="#000000" size="15" style="margin-left: 15rpx;"></u-icon>
				</view>
			</view>
			<view class=" f26  flex justify-between align-center margin-top" v-if="Object.keys(cardInfo).length > 0">
				<view class="c99">抵扣金额：</view>
				<view class="f30">￥{{userCardAmount||'0'}}</view>
			</view>
		</view> -->
		<!-- <view class="bg fixedBox">
			<view class="flex align-center justify-end margin-lr">
				<view class="btnblack">开始服务</view>
				<view class="btnblack">结束服务</view>
			</view>
		</view> -->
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
	const maskedPhone = (phone) => {
		const val = phone;
		if (val.length < 7) return val;
		return val.slice(0, 3) + '****' + val.slice(-4);
	};
	const makePhoneCall = (data) => {
		uni.makePhoneCall({
			phoneNumber: data
		});
	}
	const orderInfo = reactive({});
	// 获取订单详情
	const getOrderDetail = () => {
		let data = {
			id: orderId.value
		}
		proxy.$http.postJson('/app/order/info', data).then(res => {
			if (res.code == 0) {
				Object.assign(orderInfo, res.data)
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

<style lang="scss">
	page {
		background-color: #F5F5F5;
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
		width: 200rpx;
		height: 80rpx;
		text-align: center;
		line-height: 80rpx;
		margin-left: 20rpx;
	}

	.btnblack {
		background-color: #000000;
		color: #FFFFFF;
		font-size: 24rpx;
		border-radius: 8rpx;
		width: 100%;
		height: 80rpx;
		text-align: center;
		line-height: 80rpx;
		margin-left: 20rpx;
	}
</style>