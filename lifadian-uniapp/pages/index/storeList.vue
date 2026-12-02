<template>
	<view>
		<view class="mdFixed flex align-center justify-between" v-for="item,index in storeList" :key="index">
			<image :src="item.img?item.img:'/static/logo.png'" mode="aspectFill" @click.stop="changeShop(item)"
				style="width: 150rpx;height: 150rpx;border-radius: 16rpx;">
			</image>
			<view style="width: calc(100% - 175rpx);">
				<view class="text-bold" @click.stop="changeShop(item)">{{item.name||'暂无'}}</view>
				<view class="flex align-center margin-tb-xs" @click.stop="changeShop(item)">
					<image src="/static/image/icon/biao.png" mode=""
						style="width: 32rpx;height: 32rpx;margin-right: 8rpx;margin-top: 4rpx;">
					</image>
					<view class="f28 c99">{{item.businessHours||'暂无'}}</view>
				</view>
				<view class="flex align-center justify-between">
					<view class="flex align-center" style="width: 68%;" @click.stop="changeShop(item)">
						<image src="/static/image/icon/dingwei.png" mode="" style="width: 32rpx;height: 34rpx;margin-right: 8rpx;">
						</image>
						<view class="f28 c99 text-cut" style="width: calc(100% - 35rpx);">{{item.address || '暂无'}}</view>
					</view>
					<view class="flex align-center">
						<image src="/static/image/icon/dianhua.png" mode="" style="width: 42rpx;height: 42rpx;margin-right: 40rpx;"
							@click.shop="callShop(item.contact)">
						</image>
						<image src="/static/image/icon/daohang.png" mode="" style="width: 39rpx;height: 39rpx;"
							@click.stop="bindGps(item.lat,item.lng,item.name)">
						</image>
					</view>
				</view>
			</view>
		</view>
		<up-loadmore :status="status" v-if="storeList.length>0" />
		<empty v-if="storeList.length==0"></empty>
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



	// 切换首页店铺
	const changeShop = (item) => {
		uni.setStorageSync('shopId', item.shopId);
		routerGo('/pages/index/index', 'pages')
	};

	// 导航
	const bindGps = (latitude, longitude, name) => {
		uni.openLocation({
			latitude: latitude - 0, //要去的纬度-地址       
			longitude: longitude - 0, //要去的经度-地址
			name: name, //地址名称
			address: name, //详细地址名称
			success: function() {
				console.log('导航成功');
			},
			fail: function(error) {
				console.log(error)
			}
		});
	};

	// 联系店铺
	const callShop = (phone) => {
		uni.makePhoneCall({
			phoneNumber: phone
		})
	};

	const storeList = reactive([]); //所有门店列表
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 获取所有门店
	const getAllStoreList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			status: 1
		}
		proxy.$http.postJson('/app/shopInfo/page', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					storeList.splice(0, storeList.length, ...res.data.records);
				} else {
					storeList.push(...res.data.records);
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


	onLoad(option => {
		getAllStoreList()
	});
	onShow(() => {

	});
	onPullDownRefresh(() => {
		page.value = 1;
		getShopList();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getShopList();
		}
	});
	const routerGo = (url, type) => {
		if (type == 'pages') {
			uni.switchTab({
				url: '/pages/index/index'
			})
		} else {
			uni.navigateTo({
				url: url
			})
		}
	}
</script>

<style lang="scss" scoped>
	page {
		background-color: #F4F4F4;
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

	.yuyBtn {
		color: #FFFFFF;
		background-color: #E3193F;
		width: 110rpx;
		height: 48rpx;
		text-align: center;
		line-height: 48rpx;
		font-size: 24rpx;
		border-radius: 48rpx;
	}

	.list_cont {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 120rpx);
		margin: auto;
		padding: 30rpx 30rpx;
		margin-bottom: 20rpx;

		image {
			display: block;
		}

		// margin-top: 20rpx;
	}

	.swiperBox {
		position: fixed;
		top: 0;
		width: 100%;
		z-index: 99;
	}

	.fixedBox {
		position: fixed;
		top: 28%;
		width: 100%;
		z-index: 999;
		padding-bottom: 10rpx;
	}

	.mdFixed {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 120rpx);
		margin: auto;
		padding: 30rpx 30rpx;
		margin-top: 20rpx;
	}

	.mdFixed_ {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 120rpx);
		margin: auto;
		padding: 10rpx 30rpx;
	}

	.nowBtn {
		color: #6D4A14;
		font-size: 26rpx;
		background: linear-gradient(90deg, #FCE4C2 0%, #E5B978 100%);
		width: 156rpx;
		height: 58rpx;
		text-align: center;
		line-height: 58rpx;
		border-radius: 58rpx;
		margin-top: 30rpx;
	}

	.tabList {
		margin-left: -40rpx;
		margin-right: -30rpx;
		background-color: #F4F4F4;
	}

	.container_box {
		position: absolute;
		top: 69%;
		width: 100%;
		padding-bottom: 100rpx;
	}
</style>