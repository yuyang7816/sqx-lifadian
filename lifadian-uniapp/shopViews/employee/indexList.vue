<template>
	<view class="">
		<view class="fixedBox">
			<up-search placeholder="搜索理发师名称" v-model="keyword" searchIconSize="30" searchIconColor="#333333" shape="square"
				:showAction="false" style="width: calc(100% - 60rpx);margin: auto;" @search="searchInput" @change="changeInput"
				@clear="clearInput"></up-search>
			<view class="flex align-center justify-between margin-top-xs">
				<view class="tab_item" :class="tabIndex == 0?'tab_aic':'tab_item'" @click="changeTabIndex(0)">全部理发师</view>
				<view class="tab_item" :class="tabIndex == 3?'tab_aic':'tab_item'" @click="changeTabIndex(3)">被踢出理发师</view>
			</view>
		</view>

		<view class="container_list">
			<view class="list_yg" v-for="item,index in hairdresserList" :key="index">
				<view class="flex align-center">
					<view style="width: 70rpx;height: 70rpx;border-radius: 50%;overflow: hidden;">
						<image :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"
							style="width: 100%;height: 100%;"></image>
					</view>
					<view class="text-heavy margin-left-sm">{{item.name}}&nbsp;&nbsp;&nbsp;&nbsp;{{item.phone}}</view>
				</view>
				<view class="line"></view>
				<view class="flex align-center justify-between margin-top-sm" v-if="item.status == 0">
					<view class="text-center" @click="routerGo('/shopViews/employee/serviceList?hairdresserId='+item.id)">
						<image src="/shopViews/static/fw.png" mode="" style="width: 42rpx;height: 42rpx;"></image>
						<view class="f24">TA的订单</view>
					</view>
					<view class="text-center" @click="routerGo('/shopViews/employee/timeList?hairdresserId='+item.id)">
						<image src="/shopViews/static/ms.png" mode="" style="width: 42rpx;height: 42rpx;"></image>
						<view class="f24">TA的忙时</view>
					</view>
					<view class="text-center" @click="removeHairdresser(item)">
						<image src="/shopViews/static/tc.png" mode="" style="width: 42rpx;height: 42rpx;"></image>
						<view class="f24">踢出</view>
					</view>
					<view class="text-center" @click="routerGo('/shopViews/employee/addEmployee?id='+item.id)">
						<image src="/shopViews/static/xg.png" mode="" style="width: 42rpx;height: 42rpx;"></image>
						<view class="f24">修改</view>
					</view>
				</view>
				<view class="flex align-center margin-top-sm justify-between" v-if="item.status == 3">
					<view class="text-center" @click="routerGo('/shopViews/employee/serviceList?hairdresserId='+item.id)">
						<image src="/shopViews/static/fw.png" mode="" style="width: 42rpx;height: 42rpx;"></image>
						<view class="f24">TA的服务</view>
					</view>
					<view class="text-center margin-right" @click="deleteHairdresser(item)">
						<image src="/shopViews/static/del.png" mode="" style="width: 42rpx;height: 42rpx;"></image>
						<view class="f24">删除</view>
					</view>
					<view class="text-center" @click="updateStatus(item)">
						<image src="/shopViews/static/addyg.png" mode="" style="width: 42rpx;height: 42rpx;"></image>
						<view class="f24">添加</view>
					</view>
				</view>
			</view>
		</view>
		<up-loadmore :status="status" v-if="hairdresserList.length>0" />
		<empty v-if="hairdresserList.length==0"></empty>
		<view class="submit_btn" @click="routerGo('/shopViews/employee/addEmployee')">添加理发师</view>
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

	const keyword = ref('');

	const tabIndex = ref(0);
	const changeTabIndex = (index) => {
		tabIndex.value = index
		page.value = 1
		getOrderList()
	}

	const deleteHairdresser = (item) => {
		console.log(item, "itemitemitemitem")
		uni.showModal({
			title: "提示",
			content: "确定删除当前理发师吗？",
			success: function(res) {
				if (res.confirm) {
					proxy.$http.postJson('/app/hairdresser/delete', {
						id: item.id
					}).then(res => {
						if (res.code == 0) {
							setTimeout(() => {
								getOrderList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	};

	const updateStatus = (item) => {
		uni.showModal({
			title: "提示",
			content: "确定重新添加" + item.name + "为本店理发师吗？",
			success: function(res) {
				if (res.confirm) {
					proxy.$http.postJson('/app/hairdresser/updateStatus', {
						hairdresserId: item.id,
						status: 0
					}).then(res => {
						if (res.code == 0) {
							setTimeout(() => {
								getOrderList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	};

	const removeHairdresser = (item) => {
		uni.showModal({
			title: "提示",
			content: "确定踢出理发师：" + item.name + "吗？",
			success: function(res) {
				if (res.confirm) {
					proxy.$http.postJson('/app/hairdresser/remove', {
						hairdresserId: item.id
					}).then(res => {
						if (res.code == 0) {
							setTimeout(() => {
								getOrderList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	}


	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const hairdresserList = reactive([]);
	// 获取订单列表
	const getOrderList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			hairdresserName: keyword.value,
			shopId: uni.getStorageSync('shopId'),
			status: tabIndex.value == 0 ? '' : tabIndex.value //发型师状态 0: 正常 1: 请假 2: 禁用 3:踢出
		}
		uni.showLoading({
			title: "加载中..."
		})
		proxy.$http.postJson('/app/hairdresser/page', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					hairdresserList.splice(0, hairdresserList.length, ...res.data.records);
				} else {
					hairdresserList.push(...res.data.records);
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

	const searchInput = (e) => {
		keyword.value = e
		page.value = 1
		getOrderList()
	}
	const clearInput = () => {
		keyword.value = ""
		page.value = 1
		getOrderList()
	}
	const changeInput = (e) => {
		if (!e) {
			keyword.value = ""
			page.value = 1
			getOrderList()
		}
	}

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
			url
		})
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #F2F2F2;
	}

	.submit_btn {
		background-color: #FF224C;
		width: calc(100% - 60rpx);
		margin: auto;
		color: #FFFFFF;
		text-align: center;
		padding: 20rpx 0;
		border-radius: 12rpx;
		position: fixed;
		bottom: 50rpx;
		left: 0;
		right: 0;
	}

	.line {
		width: 100%;
		height: 1rpx;
		border-top: 0.5rpx solid #E4E1E6;
		margin-top: 20rpx;
	}

	.container_list {
		margin-top: 29%;
	}

	.list_yg {
		width: calc(100% - 120rpx);
		margin: auto;
		background-color: #FFFFFF;
		border-radius: 24rpx;
		padding: 30rpx;
		margin-bottom: 25rpx;
	}

	.tab_item {
		background-color: #FFFFFF;
		font-size: 28rpx;
		color: #333333;
		width: 50%;
		text-align: center;
		height: 88rpx;
		line-height: 88rpx;
	}

	.tab_aic {
		background-color: #FFEFF2;
	}

	.fixedBox {
		background-color: #FFFFFF;
		position: fixed;
		top: 0;
		width: 100%;
		padding-top: 30rpx;
		z-index: 99;
	}
</style>