<template>
	<view>
		<view class="tabList">
			<up-tabs :list="tabList" @click="click" :scrollable="false" lineColor="#000000" :activeStyle="{
		        color: '#333333',
		        fontWeight: '500',
						fontSize: '32rpx'
		    }" :inactiveStyle="{
		        color: '#999999',
		        fontSize: '30rpx'
		    }"></up-tabs>
		</view>
		<view style="margin-top: 100rpx;padding-bottom: 30rpx;">
			<view class="ticketList" v-for="item,index in orderList" :key="index"
				@click="routerGo('/shopViews/orderList/orderDetail?orderId='+item.id)">
				<view class="">
					<view class="flex align-center justify-between padding-bottom-sm" style="border-bottom: 1rpx #E6E6E6 solid;">
						<view class="f24 c99">订单编号:{{item.orderNo || ''}}</view>
						<view class="f28 mainColor text-bold">{{orderStatusText(item.status)}}</view>
					</view>
					<view class="margin-top-sm flex align-center justify-between">
						<image :src="item.shopImg?item.shopImg:'/static/logo.png'" mode="aspectFill"
							style="width: 110rpx;height: 110rpx;border-radius: 24rpx;"></image>
						<view class="" style="width: calc(100% - 130rpx);">
							<view class="text-heavy f32">{{item.shopName}}</view>
							<view class="c99 f24" style="margin: 8rpx 0;"><text
									v-if="item.hairdresserName">发型师:{{item.hairdresserName}}</text> <text v-if="item.itemName">/
									服务:{{item.itemName}}</text></view>
							<view class="c99 f24" v-if="item.startTime&&item.endTime">
								{{item.appointmentDate}} {{item.startTime.slice(0,5)}} ~ {{item.endTime.slice(0,5)}}
							</view>
						</view>
					</view>
					<view class="margin-top flex align-center justify-between">
						<view class="mainColor text-bold"><text class="f24">￥</text>{{item.amount || '0'}}</view>
						<view class="flex align-center justify-end" v-if="item.status == 1">
							<view class="btnGray" @click.stop="callUser(item.appointmentPhone)">联系TA</view>
							<view class="btnblack" @click.stop="orderVerify(item)">核销订单</view>
						</view>
					</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="orderList.length>0" />
			<empty v-if="orderList.length==0"></empty>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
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


	// /app/order/update

	const callUser = (phone) => {
		uni.makePhoneCall({
			phoneNumber: phone
		});
	};

	const orderVerify = (item) => {
		uni.showModal({
			title: "提示",
			content: "确认核销该订单吗?",
			success: function(res) {
				if (res.confirm) {
					let data = {
						id: item.id
					}
					proxy.$http.postJson("/app/order/verify", data).then(res => {
						uni.hideLoading()
						if (res && res.code == 0) {
							console.log(res)
							uni.showToast({
								title: '核销成功'
							})
							setTimeout(() => {
								getOrderList()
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

	// 申请退款
	const orderRefund = (item) => {
		uni.showModal({
			title: "提示",
			content: "确认申请退款吗?",
			success: function(res) {
				if (res.confirm) {
					let data = {
						orderId: item.id
					}
					proxy.$http.postJson('/app/order/refund', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: "申请成功",
								icon: "none"
							})
							setTimeout(() => {
								getOrderList()
							}, 1000)
						} else {
							uni.showToast({
								title: res.msg,
								icon: "none",
								duration: 2000
							})
						}
					})
				}
			}
		})
	};

	// 立即使用预约订单
	const useOrder = (item) => {
		uni.showModal({
			title: "提示",
			content: "确认使用当前预约订单吗?",
			success: function(res) {
				if (res.confirm) {
					let data = {
						id: item.id
					}
					proxy.$http.postJson('/app/order/verify', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: "使用成功",
								icon: "none"
							})
							setTimeout(() => {
								getOrderList()
							}, 1000)
						} else {
							uni.showToast({
								title: res.msg,
								icon: "none",
								duration: 2000
							})
						}
					})
				}
			}
		})
	};




	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const orderList = reactive([]);
	// 获取订单列表
	const getOrderList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			status: orderStatus.value,
			shopId: uni.getStorageSync('shopId')
		}
		proxy.$http.postJson('/app/order/page', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					orderList.splice(0, orderList.length, ...res.data.records);
				} else {
					orderList.push(...res.data.records);
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};









	const orderStatus = ref('');
	const tabList = reactive([{
		name: '全部',
		id: ""
	}, {
		name: '待服务',
		id: 1
	}, {
		name: '已完成',
		id: 2
	}, {
		name: '退款中',
		id: 4
	}, {
		name: '已退款',
		id: 5
	}]);
	const click = (item) => { //顶部tab点击
		orderStatus.value = item.id
		page.value = 1
		getOrderList()
	};

	const orderStatusText = (val) => {
		switch (val) {
			case 0:
				return '待支付';
			case 1:
				return '待服务';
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




	onLoad(option => {

	});
	onShow(() => {
		getOrderList()
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getOrderList()
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getOrderList()
		}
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

	.btnGray {
		background-color: #F5F5F5;
		color: #999999;
		font-size: 24rpx;
		border-radius: 8rpx;
		width: 150rpx;
		height: 60rpx;
		text-align: center;
		line-height: 60rpx;
		margin-left: 20rpx;
	}

	.btnblack_border {
		border: solid #000000 1rpx;
		color: #000000;
		font-size: 24rpx;
		border-radius: 8rpx;
		width: 150rpx;
		height: 56rpx;
		text-align: center;
		line-height: 60rpx;
		margin-left: 20rpx;
	}

	.btnblack {
		background-color: #000000;
		color: #FFFFFF;
		font-size: 24rpx;
		border-radius: 8rpx;
		width: 150rpx;
		height: 60rpx;
		text-align: center;
		line-height: 60rpx;
		margin-left: 20rpx;
	}

	.ticketList {
		background-color: #FFFFFF;
		width: calc(100% - 120rpx);
		margin: auto;
		border-radius: 16rpx;
		padding: 30rpx;
		margin-bottom: 20rpx;
	}

	.useBtn {
		color: #FF130A;
		border: solid #FF130A 1rpx;
		border-radius: 24rpx;
		font-size: 24rpx;
		width: 128rpx;
		height: 48rpx;
		text-align: center;
		line-height: 48rpx;
	}

	.tabList {
		position: fixed;
		top: 0;
		width: 100%;
		background-color: #FFFFFF;
		z-index: 999;
	}
</style>