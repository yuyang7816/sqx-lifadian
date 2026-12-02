<template>
	<view class="">
		<view class="fixedBox">
			<scroll-view scroll-x="true" class="scroll-view_H">
				<view class="flex align-center justify-between ">
					<view class="tab_item" :class="tabIndex == index?'tab_aic':'tab_item'" @click="changeTabIndex(item.id,index)"
						v-for="item,index in tabLIst" :key="index">{{item.text}}</view>
				</view>
			</scroll-view>
		</view>

		<view class="container_list">
			<view class="list_cont flex align-center justify-between" v-for="item,index in serviceItemList" :key="index"
				@click="routerGo('/shopViews/orderList/orderDetail?orderId='+item.id)">
				<image :src="item.shopImg?item.shopImg:'/static/logo.png'" mode="aspectFill"
					style="width: 162rpx;height: 162rpx;border-radius: 24rpx;">
				</image>
				<view class="" style="width: calc(100% - 178rpx);">
					<view class="flex align-center justify-between" style="width: 100%;">
						<view style="width: 100%;">
							<view class="flex align-center justify-between">
								<view class="text-cut" style="width: 80%;">{{item.itemName||''}}</view>
								<view class="text-bold f28" style="color: #E3193F;">{{orderStatusText(item.status)}}</view>
							</view>
							<view class="f24" style="margin-top: 4rpx;">服务时间:{{item.startTime}} ~ {{item.endTime}}</view>
						</view>
					</view>
					<!-- <view class="c99 f22 text-cut" style="width: 95%;margin-top: 4rpx;">常规发型裁剪，不含渐变等复杂操作发型</view> -->
					<view class="margin-top flex align-center justify-betweenr">
						<view class="text-bold mainColor">￥{{item.amount||'0'}}</view>
						<view class="btnblack" @click.stop="orderVerify(item)" v-if="item.status == 1">核销订单</view>
						<!-- <view class="flex align-center justify-end">
						</view> -->
					</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="serviceItemList.length>0" />
			<empty v-if="serviceItemList.length==0"></empty>
		</view>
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
	import config from '@/common/config.js';

	const tabLIst = ref([{ //	订单状态 0:未支付 1:已支付 2:已完成 3:已取消 4:退款中 5:已退款
		text: '全部',
		id: ''
	}, {
		text: '待服务',
		id: 1
	}, {
		text: '已完成',
		id: 2
	}, {
		text: '已取消',
		id: 3
	}, {
		text: '已退款',
		id: 5
	}])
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

	const totalNum = ref(0);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const serviceItemList = reactive([]);
	// 获取订单列表
	const getOrderList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			hairdresserId: hairdresserId.value,
			status: orderStatus.value
		}
		uni.showLoading({
			title: "加载中..."
		})
		proxy.$http.postJson('/app/order/page', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				totalNum.value = res.data.total;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					serviceItemList.splice(0, serviceItemList.length, ...res.data.records);
				} else {
					serviceItemList.push(...res.data.records);
				}
				console.log(serviceItemList, "serviceItemList")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	const orderStatus = ref(null);
	const tabIndex = ref(0);
	const changeTabIndex = (id, index) => {
		tabIndex.value = index
		orderStatus.value = id
		page.value = 1
		getOrderList()
	}

	const routerGo = (url) => {
		uni.navigateTo({
			url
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
	const hairdresserId = ref('');
	onLoad(option => {
		if (option.hairdresserId) {
			hairdresserId.value = option.hairdresserId
		}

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
</script>

<style lang="scss" scoped>
	page {
		background-color: #F2F2F2;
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
		margin-left: auto;
	}

	.scroll-view_H {
		white-space: nowrap;
		width: calc(100% - 60rpx);
		margin: auto;
	}

	.list_cont {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 100rpx);
		margin: auto;
		padding: 20rpx;
		margin-bottom: 20rpx;

		image {
			display: block;
		}
	}

	.tab_item {
		background-color: #F2F2F2;
		font-size: 28rpx;
		color: #333333;
		width: max-content;
		padding: 8rpx 25rpx;
		border-radius: 50rpx;
		font-size: 24rpx;
	}

	.tab_aic {
		background-color: #FF224C;
		color: #FFFFFF;
	}

	.fixedBox {
		background-color: #FFFFFF;
		position: fixed;
		top: 0;
		width: 100%;
		padding: 30rpx 0;
		z-index: 99;
	}

	.container_list {
		margin-top: 18%;
	}
</style>