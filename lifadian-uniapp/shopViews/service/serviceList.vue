<template>
	<view class="">
		<view class="fixedBox">
			<view class="flex align-center justify-between " style="align-items: baseline;">
				<view class="text-bold f30 padding-left ">共{{totalNum||'0'}}项服务</view>
				<view class="addBtn" @click="routerGo('/shopViews/service/addAervice')" v-if="choose == false">添加</view>
				<view class="addBtn" @click="routerBack" v-if="choose == true">确认</view>
			</view>
			<view class="flex align-center justify-between margin-top-xs">
				<view class="tab_item" :class="tabIndex == 1?'tab_aic':'tab_item'" @click="changeTabIndex(1)">已上架</view>
				<view class="tab_item" :class="tabIndex == 2?'tab_aic':'tab_item'" @click="changeTabIndex(2)">已下架</view>
			</view>
		</view>

		<view class="container_list">
			<view class="list_cont" v-if="serviceItemList.length>0" v-for="item,index in serviceItemList" :key="index">
				<view class="flex align-center justify-between">
					<image :src="item.img?item.img:'/static/logo.png'" mode="aspectFill"
						style="width: 162rpx;height: 162rpx;border-radius: 24rpx;">
					</image>
					<view class="" style="width: calc(100% - 178rpx);">
						<view class="flex align-center justify-between" style="width: 100%;">
							<view style="width: 100%;">
								<view class="flex align-center justify-between">
									<view class="text-cut" style="width: 80%;">{{item.name||''}}</view>
								</view>
								<view class="f24" style="margin-top: 4rpx;">服务时长:{{item.itemDuration}}分钟</view>
							</view>
						</view>
						<view class="c99 f22 text-cut" style="width: 95%;margin-top: 4rpx;">{{ item.description||''}}</view>
						<view class="flex align-center">
							<view class="text-bold mainColor">￥{{ item.price||'0'}}</view>
							<view class="vipbox">
								<view class="cFF padding-lr-xs"
									style="background: linear-gradient(122deg, #1F1F1F 0%, #6B696C 46%, #0C0304 100%);border-radius: 4rpx;">
									VIP
								</view>
								<view class=" text-bold" style="padding: 0 8rpx;">￥{{ item.vipPrice||'0'}}</view>
							</view>
						</view>
					</view>
				</view>
				<view class="line"></view>
				<view class="flex align-center justify-between">
					<view class="" @click="chooseItem(item)" v-if="item.status == 1&&choose == true">
						<up-icon name="checkmark-circle-fill" color="#FF224C" size="20" v-if="item.isChoose == true"></up-icon>
						<up-icon name="checkmark-circle" color="#666666" size="20" v-else></up-icon>
					</view>

					<view class="flex align-center " style="margin-left: auto;">
						<view class="btn_back margin-right-sm" v-if="item.status == 1" @click="updateStatus(item,2)">下架</view>
						<view class="btn_back margin-right-sm" v-if="item.status == 2" @click="delService(item)">删除</view>
						<view class="btn_back_" v-if="item.status == 2" @click="updateStatus(item,1)">上架</view>
						<view class="btn_back_ " v-if="item.status == 1"
							@click="routerGo('/shopViews/service/addAervice?id='+item.id)">编辑服务</view>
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

	const array = reactive([]);

	const routerBack = () => {
		// uni.$emit('serviceLIst', array)
		uni.setStorageSync('serviceLIst', array)
		uni.navigateBack()
		uni.removeStorageSync('selServiceListId')
	}

	const chooseItem = (item) => { // 切换 isChoose 状态
		item.isChoose = !item.isChoose;
		// 如果选中，加入 array；否则从 array 中移除
		if (item.isChoose) {
			array.push(item);
		} else {
			const index = array.findIndex(it => it.id === item.id); // 假设有 id
			if (index !== -1) {
				array.splice(index, 1);
			}
		}
	};

	// 删除
	const delService = (item) => {
		uni.showModal({
			title: "提示",
			content: "确定删除当前服务吗？",
			success: function(res) {
				if (res.confirm) {
					let data = {
						id: item.id
					}
					proxy.$http.postJson('/app/serviceItem/delete', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: "删除成功",
								icon: 'none'
							})
							setTimeout(() => {
								getOrderList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none',
								duration: 2000
							})
						}
					})
				}
			}
		})
	};


	const updateStatus = (item, status) => {
		let data = {
			id: item.id,
			status: status
		}
		proxy.$http.postJson('/app/serviceItem/updateStatus', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: status == 1 ? "上架成功" : '下架成功',
					icon: 'none'
				})
				setTimeout(() => {
					getOrderList()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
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
			shopId: uni.getStorageSync('shopId'),
			status: tabIndex.value
		}
		uni.showLoading({
			title: "加载中..."
		})
		proxy.$http.postJson('/app/serviceItem/page', data).then(res => {
			uni.hideLoading()
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				if (choose.value == true) {
					console.log(serviceId.value, "serviceId.value")
					// res.data.records.map(item => {
					// 	item.isChoose = false
					// 	if (serviceId.value == item.id) {
					// 		item.isChoose = true
					// 	}
					// })
					let selServiceSet = new Set(selServiceListId);
					console.log(uni.getStorageSync('selServiceListId'), "selServiceListId")
					res.data.records.forEach(record => {
						record.isChoose = selServiceSet.has(record.id);
						if (record.isChoose == true) {
							array.push(record)
						}
					});
				}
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

	const choose = ref(false);
	const serviceId = ref('');
	const selServiceListId = reactive([]);
	onLoad(option => {
		if (option.choose) {
			choose.value = true
		}
		console.log(option, "option.serviceId")
		if (option.serviceId) {
			serviceId.value = option.serviceId
		}
		if (uni.getStorageSync('selServiceListId')) {
			selServiceListId.splice(0, selServiceListId.length, ...uni.getStorageSync('selServiceListId'))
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


	const tabLIst = ref([{
		text: '全部'
	}, {
		text: '待服务'
	}, {
		text: '服务中'
	}, {
		text: '已完成'
	}, {
		text: '已取消'
	}])

	const tabIndex = ref(1);
	const changeTabIndex = (index) => {
		tabIndex.value = index
		page.value = 1
		getOrderList()
	}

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

	.btn_back {
		font-size: 24rpx;
		background-color: #CCCCCC;
		border-radius: 30rpx;
		padding: 10rpx 35rpx;
		width: max-content;
		color: #FFFFFF;
	}

	.btn_back_ {
		font-size: 24rpx;
		background-color: #FF224C;
		border-radius: 30rpx;
		padding: 10rpx 35rpx;
		width: max-content;
		color: #FFFFFF;
	}

	.line {
		width: 100%;
		height: 1rpx;
		border-top: 0.5rpx solid #F2F2F2;
		margin: 20rpx 0;
	}

	.vipbox {
		width: max-content;
		background-color: #F1E0CE;
		display: flex;
		align-items: center;
		border-radius: 4rpx;
		height: 28rpx;
		font-size: 20rpx;
		margin-top: 4rpx;
		margin-left: 10rpx;
	}

	.addBtn {
		background-color: #FF224C;
		font-size: 26rpx;
		color: #FFFFFF;
		font-weight: bold;
		padding: 10rpx 35rpx;
		border-radius: 12rpx;
		width: max-content;
		margin-right: 30rpx;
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


	.fixedBox {
		background-color: #FFFFFF;
		position: fixed;
		top: 0;
		width: 100%;
		padding: 30rpx 0 0rpx 0;
		z-index: 99;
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

	.container_list {
		margin-top: 28%;
	}
</style>