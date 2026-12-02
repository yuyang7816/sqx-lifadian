<template>
	<view class="">
		<view class="backBox">
			<view class="searchBox justify-between">
				<view class="flex align-center">
					<image :src="hairdresserInfo.avatar?hairdresserInfo.avatar:'/static/logo.png'" mode="aspectFill"
						style="width: 48rpx;height: 48rpx;border-radius: 4rpx;margin-right: 10rpx;"></image>
					<view class="text-bold">{{hairdresserInfo.name||'发型师'}}</view>
				</view>
			</view>
		</view>
		<view class="tjBox flex align-center justify-between text-center">
			<view class="">
				<view class="cFF f42 text-heavy">{{hairdresserInfo.dayServiceNum||'0'}}</view>
				<view class="f24 cFF">今日服务量</view>
			</view>
			<view class="">
				<view class="cFF f42 text-heavy">{{hairdresserInfo.monthServiceNum||'0'}}</view>
				<view class="f24 cFF">本月服务量</view>
			</view>
			<view class="">
				<view class="cFF f42 text-heavy">{{hairdresserInfo.totalServiceNum||'0'}}</view>
				<view class="f24 cFF">总服务量</view>
			</view>
		</view>
		<view class="orderCont">
			<view class="flex justify-between" style="align-items: baseline;">
				<view class="f28 text-bold padding-top padding-bottom-sm">服务管理</view>
				<view class="flex align-center" @click="routerGo('/employeeVIews/orderList/orderList')">
					<view class="f26 c99">查看全部</view>
					<up-icon name="arrow-right" color="#999999" size="12" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view class="tjBox_ flex align-center justify-between text-center">
				<view class="">
					<view class=" f42 text-heavy">{{hairdresserInfo.wait||'0'}}</view>
					<view class="f26 ">待服务</view>
				</view>
				<view class="">
					<view class=" f42 text-heavy">{{hairdresserInfo.complete||'0'}}</view>
					<view class="f26 ">已完成</view>
				</view>
				<view class="">
					<view class=" f42 text-heavy">{{hairdresserInfo.cancel||'0'}}</view>
					<view class="f26 ">已取消</view>
				</view>
			</view>
		</view>
		<view class="orderCont">
			<view class="flex justify-between" style="align-items: baseline;">
				<view class="f28 text-bold padding-top padding-bottom-sm">今日服务</view>
				<view class="flex align-center" @click="routerGo('/employeeVIews/orderList/orderList')">
					<view class="f26 c99">查看全部</view>
					<up-icon name="arrow-right" color="#999999" size="12" style="margin-top: 4rpx;"></up-icon>
				</view>
			</view>
			<view class="tjBox_ flex align-center" v-for="item,index in orderList" :key="index"
				@click="routerGo('/employeeVIews/orderList/orderDetail?orderId='+item.orderId)">
				<view class="text-center">
					<view class="f24">今天</view>
					<view class="f28 " style="color: #FF224C;">{{item.appointmentDate.slice(5,16)}} {{item.startTime.slice(10,16)}}
					</view>
				</view>
				<view class="line"></view>
				<view class="">
					<view class="f28 text-bold margin-bottom-xs">{{item.itemName||''}}</view>
					<view class="flex align-center ">
						<image src="/employeeVIews/static/wz.png" mode="" style="width: 24rpx;height: 30rpx;margin-right: 10rpx;">
						</image>
						<view class="f24">{{item.address||''}} {{item.shopName||''}}</view>
					</view>
				</view>
			</view>
			<empty v-if="orderList.length==0"></empty>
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
	const hairdresserInfo = reactive({
		dayServiceNum: 0,
		monthServiceNum: 0,
		totalServiceNum: 0,
		wait: 0,
		complete: 0,
		cancel: 0,
		name: '',
		avatar: uni.getStorageSync('avatar')
	})
	const hairdresserIndex = () => {
		proxy.$http.get('/app/statistics/hairdresserIndex').then(res => {
			if (res.code == 0) {
				hairdresserInfo.dayServiceNum = res.data.dayServiceNum
				hairdresserInfo.monthServiceNum = res.data.monthServiceNum
				hairdresserInfo.totalServiceNum = res.data.totalServiceNum
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
		proxy.$http.get('/app/statistics/hairdresserService').then(res => {
			if (res.code == 0) {
				hairdresserInfo.wait = res.data.wait
				hairdresserInfo.complete = res.data.complete
				hairdresserInfo.cancel = res.data.cancel
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
		proxy.$http.get('/app/hairdresser/hairdresserInfo', {
			userId: uni.getStorageSync('userId')
		}).then(res => {
			if (res.code == 0) {
				hairdresserInfo.name = res.data.name
				uni.setStorageSync('hairdresserId', res.data.id)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const orderList = reactive([]);
	const hairdresserToday = () => {
		proxy.$http.get('/app/statistics/hairdresserToday').then(res => {
			if (res.code == 0) {
				orderList.splice(0, orderList.length, ...res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	}


	const routerGo = (url) => {
		uni.navigateTo({
			url
		})
	};

	onLoad(option => {});
	onShow(() => {
		hairdresserToday()
		hairdresserIndex()
	});
</script>

<style lang="scss">
	page {
		background-color: #FFFFFF;
	}

	.line {
		width: 1rpx;
		min-height: 100rpx;
		height: auto;
		border-left: 0.5rpx solid #E6E6E6;
		margin: 20rpx 30rpx;
	}

	.tjBox_ {
		margin: 0;
		background-color: #FAFAFA;
		width: calc(100% - 50rpx);
		border-radius: 16rpx;
		padding: 20rpx;
		margin: auto;
		margin-bottom: 20rpx;
	}

	.orderCont {
		width: calc(100% - 60rpx);
		margin: auto;
	}

	.hxBtn {
		width: 139rpx;
		height: 50rpx;
		color: #E57930;
		border-radius: 25rpx;
		font-size: 26rpx;
		text-align: center;
		line-height: 52rpx;
		border: solid 1rpx #E57930;
		margin-top: 20rpx;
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
		background-color: #FF224C;
		box-shadow: 0rpx 4rpx 18rpx 0rpx rgba(225, 225, 225, 0.3);
		border-radius: 24rpx 24rpx 0 0;
		width: calc(100% - 100rpx);
		padding: 10rpx 20rpx;
		margin: auto;
		margin-top: 30rpx;
	}

	.backBox {
		// background: #478BFF;
		width: 100%;
		padding-top: 50rpx;
	}

	.searchBox {
		width: calc(100% - 60rpx);
		margin: auto;
		// background-color: #478BFF;
		display: flex;
		align-items: center;
	}
</style>