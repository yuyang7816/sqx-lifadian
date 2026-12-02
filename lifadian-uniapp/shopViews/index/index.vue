<template>
	<view class="">
		<view class="backBox">
			<view class="searchBox justify-between">
				<view class="flex align-center">
					<image src="/static/image/my/shopTx.png" mode=""
						style="width: 45rpx;height: 41rpx;border-radius: 4rpx;margin-right: 10rpx;"></image>
					<view class="text-bold cFF">{{shopInfo.name||'码上理发店'}}</view>
				</view>
				<view class="padding-left  flex align-center">
					<view class=" cFF" style="font-size: 26rpx;margin-right:15rpx ;">营业中/已打烊</view>
					<up-switch v-model="storeStatus" @change="change" asyncChange size="20" space="3" inactiveColor="#49cc90"
						activeColor="#FFFFFF"></up-switch>
					<!-- <up-switch v-model="value" @change="change" size="20" space="3" activeColor="#FF224C"></up-switch> -->
				</view>
			</view>
			<view class=" flex align-center justify-between text-center"
				style="width: calc(100% - 60rpx);margin: auto;margin-top: 40rpx;">
				<view class="">
					<view class="cFF f42 text-heavy"><text class="f24">￥</text>{{shopProfitInfo.dayProfit||'0'}}</view>
					<view class="f24 cFF">今日收益</view>
				</view>
				<view class="">
					<view class="cFF f42 text-heavy"><text class="f24">￥</text>{{shopProfitInfo.monthProfit||'0'}}</view>
					<view class="f24 cFF">本月收益</view>
				</view>
				<view class="">
					<view class="cFF f42 text-heavy"><text class="f24">￥</text>{{shopProfitInfo.totalProfit||'0'}}</view>
					<view class="f24 cFF">总收益</view>
				</view>
			</view>
		</view>
		<view class="tjBox">
			<view class="tjBox_item" @click="routerGo('/my/wallet/wallet?shopView=true')">
				<view class="">
					<view class=" f28 text-heavy">收益概览</view>
					<view class=" f42 text-heavy">{{amount||'0.00'}}</view>
				</view>
				<view class="cashBtn">提现</view>
			</view>
			<view class="tjBox_item" @click="routerGo('/shopViews/employee/indexList')">
				<view class="">
					<view class=" f28 text-heavy">理发师管理</view>
					<view class=" f42 "><text class="f24">总理发师数</text>{{hairdresserNum||'0'}}</view>
				</view>
				<view class="">
					<image src="/shopViews/static/right.png" mode="" style="width: 40rpx;height: 40rpx;"></image>
				</view>
			</view>
		</view>
		<view class="orderCont">
			<view class="flex justify-between" style="align-items: baseline;">
				<view class="f28 text-bold padding-top padding-bottom-sm">服务订单</view>
				<view class="flex align-center" @click="routerGo('/shopViews/orderList/orderList')">
					<view class="f26 c99">查看全部</view>
					<up-icon name="arrow-right" color="#999999" size="12" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view class="tjBox_ flex align-center justify-between text-center">
				<view class="">
					<view class=" f42 text-heavy">{{servedNum||'0'}}</view>
					<view class="f26 ">待服务</view>
				</view>
				<view class="">
					<view class=" f42 text-heavy">{{completeNum||'0'}}</view>
					<view class="f26 ">已完成</view>
				</view>
				<view class="">
					<view class=" f42 text-heavy">{{refundedNum||'0'}}</view>
					<view class="f26 ">已退款</view>
				</view>
			</view>
		</view>
		<view class="orderCont">
			<view class="flex justify-between" style="align-items: baseline;">
				<view class="f28 text-bold padding-top padding-bottom-sm">服务管理</view>
				<view class="flex align-center" @click="routerGo('/shopViews/service/serviceList')">
					<view class="f24 c99">查看全部</view>
					<up-icon name="arrow-right" color="#999999" size="12" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view class="tjBox_ flex align-center justify-between text-center">
				<view class="">
					<view class=" f42 text-heavy">{{shangjiaNum||'0'}}</view>
					<view class="f24 ">上架中</view>
				</view>
				<view class="">
					<view class=" f42 text-heavy">{{xiajiaNum||'0'}}</view>
					<view class="f24 ">已下架</view>
				</view>
				<view class="" @click="routerGo('/shopViews/service/addAervice')">
					<image src="/shopViews/static/add.png" mode="" style="width: 46rpx;height: 46rpx;"></image>
					<view class="f24 ">添加服务</view>
				</view>
			</view>
		</view>
		<view class="orderCont">
			<view class="flex justify-between" style="align-items: baseline;"
				@click="routerGo('/shopViews/orderList/orderList')">
				<view class="f28 text-bold padding-top padding-bottom-sm">今日订单</view>
				<view class="flex align-center">
					<view class="f24 c99">查看全部</view>
					<up-icon name="arrow-right" color="#999999" size="12" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view class="tjBox_ flex align-center" style="padding: 30rpx;" v-for="item,index in orderList" :key="index"
				@click="routerGo('/shopViews/orderList/orderDetail?orderId='+item.id)">
				<view class="padding-left-xs text-center">
					<view class="f24">今天</view>
					<view class="f28 mainColor text-heavy margin-top-xs" v-if="item.startTime&&item.endTime">
						{{item.startTime.slice(0,5)}} ~{{item.endTime.slice(0,5)}}
					</view>
					<view class="f28 mainColor text-heavy margin-top-xs" v-else>暂无</view>
				</view>
				<view class="line"></view>
				<view style="width: calc(100% - 250rpx);">
					<view class="c33 f30 text-heavy text-cut">{{item.itemName||'暂无'}}</view>
					<view class="c99 f26 text-cut flex align-center" style="margin-top: 12rpx;width: 100%;">预定人：<view class="c33"
							style="width: calc(100% - 100rpx);">{{item.appointmentName||'暂无'}}</view>
					</view>
					<view class="flex align-center justify-between " style="margin-top: 4rpx;width: 100%;"
						@click.stop="callUser(item.appointmentPhone)">
						<view class="c99 f26">预定手机号：<text class="c33">{{maskedPhone(item.appointmentPhone) || '暂无'}}</text>
						</view>
						<image src="/employeeVIews/static/dianhua.png" style="width: 34rpx;height: 34rpx;"></image>
					</view>
					<view class="c99 f26 text-cut flex align-center" style="margin-top: 4rpx;width: 100%;">预定发型师：<view class="c33"
							style="width: calc(100% - 100rpx);">{{item.hairdresserName||''}}</view>
					</view>
				</view>
			</view>
		</view>
		<view style="height: 180rpx;"></view>
		<view class="hxBtn_fixed">
			<view class="hxBtn" @click="routerGo('/shopViews/orderList/sacnCode')">订单核销</view>
		</view>
		<!-- 日期筛选 -->
		<!-- <up-calendar :show="showDate" mode="range" @confirm="confirmDate" @close="showDate = false"></up-calendar> -->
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

	// 手机号隐藏
	const maskedPhone = (phone) => {
		const val = phone;
		if (val.length < 7) return val;
		return val.slice(0, 3) + '****' + val.slice(-4);
	};

	const callUser = (phone) => {
		uni.makePhoneCall({
			phoneNumber: phone
		});
	};

	const dateTime = ref(null);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const orderList = reactive([]);
	// 获取今日订单列表
	const getOrderList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			status: 1,
			shopId: uni.getStorageSync('shopId'),
			time: dateTime.value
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

	const change = (e) => {
		console.log('change', e);
		uni.showModal({
			title: '提示',
			content: e == true ? '确定切换为打烊状态吗？' : '确定切换为营业状态吗？',
			success: function(res) {
				if (res.confirm) {
					storeStatus.value = e
					uni.showLoading({
						title: "切换中..."
					})
					proxy.$http.postJson('/app/shopInfo/updateStatus', {
						status: e == true ? 0 : 1, //是否营业中 0未营业 1营业中
						shopId: shopInfo.shopId,
						userId: uni.getStorageSync('userId')
					}).then(rep => {
						uni.hideLoading()
						if (rep.code == 0) {
							uni.showToast({
								title: '切换成功'
							})
							setTimeout(() => {
								getStoreInfo(shopInfo.shopId)
							}, 500)
						} else {
							uni.showToast({
								title: rep.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	};


	const routerGo = (url) => {
		uni.navigateTo({
			url
		})
	};
	const servedNum = ref(0);
	const progressNum = ref(0);
	const completeNum = ref(0);
	const refundedNum = ref(0);
	const hairdresserNum = ref(0);
	const shangjiaNum = ref(0);
	const xiajiaNum = ref(0);
	const shopProfitInfo = reactive({});
	const hairdresserServiceInfo = reactive({});
	// 获取收益统计
	const getShopProfit = () => {
		proxy.$http.get('/app/statistics/shopProfit', {
			shopId: uni.getStorageSync('shopId')
		}).then(res => {
			if (res.code == 0) {
				Object.assign(shopProfitInfo, res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
		proxy.$http.get('/app/hairdresser/countShopHairdresser', {
			shopId: uni.getStorageSync('shopId')
		}).then(res => {
			if (res.code == 0) {
				hairdresserNum.value = res.data
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})

		proxy.$http.get('/app/serviceItem/shopServiceItemCount', {
			shopId: uni.getStorageSync('shopId')
		}).then(res => {
			if (res.code == 0) {
				shangjiaNum.value = res.data.find(item => item.status == 1).count
				xiajiaNum.value = res.data.find(item => item.status == 2).count
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})

		proxy.$http.get('/app/order/shopOrderCount', {
			shopId: uni.getStorageSync('shopId')
		}).then(res => {
			if (res.code == 0) {
				servedNum.value = res.data.find(item => item.status == 1).count
				completeNum.value = res.data.find(item => item.status == 2).count
				refundedNum.value = res.data.find(item => item.status == 5).count
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	const shopInfo = reactive({});
	const amount = ref(0.00);
	// 获取店铺信息
	const getApply = () => {
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/shopInfo/myShop').then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				if (res.data) {
					amount.value = res.data.amount
					getStoreInfo(res.data.shopId)
					Object.assign(shopInfo, res.data)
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
	const storeStatus = ref(false); // 0未营业 1营业中 2待审核 3:审核拒绝   组件的true和false是为了配合前面的文字，所以是反着的
	const storeInfo = reactive({});
	// 获取店铺信息
	const getStoreInfo = (shopId) => {
		let data = {
			shopId: shopId
		}
		proxy.$http.postJson('/app/shopInfo/info', data).then(res => {
			if (res.code == 0) {
				storeStatus.value = res.data.status == 0 ? true : false ////是否营业中 0未营业 1营业中
				// Object.assign(storeStatus, res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	onLoad(option => {});
	onShow(() => {
		const now = new Date();
		const year = now.getFullYear();
		const month = String(now.getMonth() + 1).padStart(2, '0'); // 月份记得+1，并转为字符串补零
		const day = String(now.getDate()).padStart(2, '0');

		const formattedDate1 = `${year}-${month}-${day}`;
		dateTime.value = formattedDate1

		if (uni.getStorageSync('shopId')) {
			getShopProfit()
			getApply()
			getOrderList()
		}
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

<style lang="scss">
	page {
		background-color: #FFFFFF;
	}

	.hxBtn_fixed {
		position: fixed;
		bottom: 0;
		width: 100%;
		padding: 30rpx 0;
	}

	.hxBtn {
		background-color: #FF224C;
		color: #FFFFFF;
		font-weight: 500;
		width: calc(100% - 60rpx);
		height: 80rpx;
		border-radius: 24rpx;
		margin: auto;
		text-align: center;
		line-height: 80rpx;
	}

	.line {
		background-color: #E6E6E6;
		width: 2rpx;
		height: 180rpx;
		margin: 0 30rpx;
	}

	.cashBtn {
		background-color: #FF224C;
		padding: 13rpx 27rpx;
		border-radius: 12rpx;
		color: #FFFFFF;
		font-size: 24rpx;
		font-weight: bold;
	}

	.tjBox_item {
		background-color: #F7F7F7;
		border-radius: 16rpx;
		width: calc((100%/2) - 80rpx);
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 25rpx 30rpx;
	}

	.tjBox_ {
		margin: 0;
		background-color: #f9f9f9;
		width: calc(100% - 50rpx);
		border-radius: 16rpx;
		padding: 20rpx;
		margin: auto;
		box-shadow: 0rpx 4rpx 18rpx 0rpx rgba(225, 225, 225, 0.3);
		margin-bottom: 20rpx;
	}

	.orderCont {
		width: calc(100% - 60rpx);
		margin: auto;
	}



	.yanjBox {
		width: calc(100% - 60rpx);
		margin: auto;
		margin-top: 40rpx;
	}

	.yanjLeft {
		width: 43%;
		padding: 20rpx;
		background: linear-gradient(-90deg, #FFF3EA 0%, #FFF3EA 100%);
		color: #E57930;
		border-radius: 16rpx;
	}

	.yanjRight {
		width: 43%;
		padding: 20rpx;
		background: linear-gradient(-90deg, #E9FFF0 0%, #E7FFF6 100%);
		border-radius: 16rpx;
	}

	.tjBox {
		width: calc(100% - 60rpx);
		margin: auto;
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-top: 30rpx;
	}

	.backBox {
		background: #FF224C;
		width: 100%;
		height: 14.5vh;
		padding-top: 50rpx;
		/* #ifdef MP-WEIXIN */
		padding-top: 190rpx;
		/* #endif */
	}

	.searchBox {
		width: calc(100% - 60rpx);
		margin: auto;
		// background-color: #478BFF;
		display: flex;
		align-items: center;
	}
</style>