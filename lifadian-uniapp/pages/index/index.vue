<template>
	<view>
		<view class="swiperBox">
			<up-swiper :list="list1" height="271" keyName="imageUrl"></up-swiper>
		</view>
		<view class="fixedBox">
			<view class="mdFixed">
				<view class="flex align-center justify-between">
					<view class="text-bold f34">{{nearShopInfo.name || ''}}</view>
					<view class="flex align-center" @click="routerGo('/pages/index/storeList')">
						<view class="f24">更多门店</view>
						<u-icon name="arrow-right" color="#000000" size="11"></u-icon>
					</view>
				</view>
				<view class="flex align-center justify-between">
					<view class="margin-top-xs">
						<view class="flex align-center ">
							<image src="/static/image/icon/biao.png" mode="" style="width: 30rpx;height: 30rpx;margin-right: 8rpx;">
							</image>
							<view class="f28 c99" style="font-weight: 400;">{{nearShopInfo.businessHours || '暂无'}}</view>
						</view>
						<view class="flex align-center margin-top-xs">
							<image src="/static/image/icon/dingwei.png" mode=""
								style="width: 30rpx;height: 30rpx;margin-right: 8rpx;">
							</image>
							<view class="f28 c99" style="font-weight: 400;">{{nearShopInfo.address || '暂无'}}</view>
						</view>

					</view>
					<view class="flex align-center" style="margin-top: 20rpx;">
						<image src="/static/image/icon/dianhua.png" mode="" style="width: 55rpx;height: 55rpx;margin-right: 40rpx;"
							@click="callShop">
						</image>
						<image src="/static/image/icon/daohang.png" mode="" style="width: 50rpx;height: 50rpx;" @click="bindGps">
						</image>
					</view>
				</view>

			</view>
			<view style="width: 100%;height: 20rpx;background-color: #F4F4F4;"></view>
			<view class="mdFixed_ flex align-center justify-between" v-if="isVip == 0">
				<view class="">
					<view class="">快成为尊贵的UVIP用户吧</view>
					<view class="f26 margin-top-xs">首单立减10元，洗剪吹/烫染护8.5折</view>
					<view class="nowBtn" @click="routerGo('/my/vip/index')">立即开通</view>
				</view>
				<view class="flex align-center margin-tb-sm">
					<image src="/static/image/icon/vip.png" mode="" style="width: 200rpx;height: 150rpx;margin-right: 8rpx;">
					</image>
				</view>
			</view>
			<view class="mdFixed_ flex align-center justify-between" v-if="isVip == 1">
				<view class="">
					<view class="">尊贵的UVIP用户</view>
					<view class="f26 margin-top-xs">首单立减10元，洗剪吹/烫染护8.5折</view>
					<view class="nowBtn" @click="routerGo('/my/vip/index')">立即查看</view>
				</view>
				<view class="flex align-center margin-tb-sm">
					<image src="/static/image/icon/vip.png" mode="" style="width: 200rpx;height: 150rpx;margin-right: 8rpx;">
					</image>
				</view>
			</view>
			<view class="tabList" v-if="tabList.length > 0">
				<up-tabs :list="tabList" @click="clickTab" :current="tabIndex" :scrollable="false" lineColor="#202020"
					:activeStyle="{
        color: '#333333',
        fontWeight: '500',
    }" :inactiveStyle="{
        color: '#999999',
        fontSize: '28rpx'
    }"></up-tabs>
			</view>
		</view>
		<!-- :style="{top:fixedBoxHeight+'px'}" -->
		<view class="container_box">
			<view class="list_cont flex align-center justify-between" v-for="item,index in shopList" :key="index"
				@click="routerGo('/subpackage/fuwuDetail/index?serviceId='+item.id+'&shopId='+item.shopId)">
				<image :src="item.img?item.img:'/static/logo.png'" mode="aspectFill"
					style="width: 160rpx;height: 160rpx;border-radius: 24rpx;"></image>
				<view class="" style="width: calc(100% - 178rpx);">
					<view class="flex align-center justify-between" style="width: 100%;">
						<view style="width: 80%;">
							<view class="text-cut" style="width: 100%;">{{item.name || ''}}</view>
							<view class="f24 "style="margin-top: 8rpx;">服务时长{{item.itemDuration||'0'}}min</view>
						</view>
						<view class="yuyBtn">预约</view>
					</view>
					<view class="c99 f22 text-cut " style="width: 95%;margin-top: 8rpx;">{{item.description||''}}</view>
					<view class="flex align-center"  style="margin-top: 8rpx;">
						<view class="text-bold mainColor">￥{{item.price||'0'}}</view>
						<view class="vipbox">
							<view class="cFF padding-lr-xs"
								style="background: linear-gradient(122deg, #1F1F1F 0%, #6B696C 46%, #0C0304 100%);border-radius: 4rpx;">
								VIP
							</view>
							<view class=" text-bold" style="padding: 0 8rpx;">￥{{item.vipPrice||'0'}}</view>
						</view>
					</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="shopList.length>0" />
			<empty v-if="shopList.length==0"></empty>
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
	import empty from '@/components/empty/empty.vue';
	import ceshi from '@/components/ceshi.vue';
	const {
		proxy
	} = getCurrentInstance();

	const list1 = reactive([]); //顶部轮播图
	const tabList = reactive([]); //服务类型


	// 获取顶部轮播图
	const getTopBanner = () => {
		let data = {
			classify: 1,
			state: 1
		}
		proxy.$http.postJson('/app/base/banner/page', data).then(res => {
			if (res.code == 0) {
				// list1.splice(0, list1.length, ...res.data.records)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const nearShopInfo = reactive({});
	// 获取首页当前距离最近的门店
	const getStorInfo = (longitude, latitude) => {
		let data = {
			lng: longitude,
			lat: latitude
		}
		proxy.$http.postJson('/app/shopInfo/near', data).then(res => {
			if (res.code == 0) {
				Object.assign(nearShopInfo, res.data)
				getShopList()
				list1.splice(0, list1.length, ...nearShopInfo.sliderImg.split(','))
				uni.setStorageSync('shopIdOther', nearShopInfo.shopId);
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};


	// 获取店铺信息
	const getStoreInfo = () => {
		let data = {
			shopId: uni.getStorageSync('shopIdOther')
		}
		proxy.$http.postJson('/app/shopInfo/info', data).then(res => {
			if (res.code == 0) {
				Object.keys(nearShopInfo).forEach(key => {
					delete nearShopInfo[key]
				})
				Object.assign(nearShopInfo, res.data)
				getShopList()
				list1.splice(0, list1.length, ...nearShopInfo.sliderImg.split(','))
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	// 导航
	const bindGps = (latitude, longitude, name) => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.openLocation({
			latitude: nearShopInfo.lat - 0, //要去的纬度-地址       
			longitude: nearShopInfo.lng - 0, //要去的经度-地址
			name: nearShopInfo.address, //地址名称
			address: nearShopInfo.address, //详细地址名称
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
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.makePhoneCall({
			phoneNumber: nearShopInfo.contact
		})
	};


	// 获取服务类型
	const getServiceType = () => {
		let data = {
			page: 1,
			limit: 999
		}
		proxy.$http.postJson('/app/serviceType/page', data).then(res => {
			if (res.code == 0) {
				const newTabs = [{
					name: '全部',
					id: ''
				}, ...res.data.records];
				tabList.splice(0, tabList.length, ...newTabs);
				tabIndex.value = 0;
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const tabIndex = ref(0);
	const serviceTypeId = ref('');
	// 服务类型切换
	const clickTab = (item) => {
		tabIndex.value = item.index
		serviceTypeId.value = item.id
		page.value = 1
		getShopList()
	};

	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 门店服务类型列表
	const shopList = reactive([])
	// 获取对应服务列表
	const getShopList = () => {
		uni.showLoading({
			title: '加载中...'
		})
		let data = {
			page: page.value,
			limit: limit.value,
			shopId: nearShopInfo.shopId,
			serviceTypeId: serviceTypeId.value
		}
		proxy.$http.postJson('/app/serviceItem/page', data).then(res => {
			uni.hideLoading()
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					shopList.splice(0, shopList.length, ...res.data.records);
				} else {
					shopList.push(...res.data.records);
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

	const fixedBoxHeight = ref('');
	// 获取元素高度
	const calculateHeights = () => { //动态获取团游详细信息内容高度
		const query = uni.createSelectorQuery();
		query.select('.fixedBox').boundingClientRect(rect => {
			if (rect) {
				fixedBoxHeight.value = rect.height + 230;
			}
		});
		query.exec();
		console.log(fixedBoxHeight.value, "fixedBoxHeight.value")
	};

	const isVip = ref(''); //是否是会员(0不是 1是)
	const latitude = ref('');
	const longitude = ref('');
	onLoad(option => {
		getTopBanner()
		getServiceType()
		tabIndex.value = 0
	});
	onShow(() => {
		isVip.value = uni.getStorageSync('isVip');
		setTimeout(() => {
			calculateHeights();
		}, 350); // 略大于过渡时间
		if (!uni.getStorageSync('shopIdOther')) {
			if (!uni.getStorageSync('latitude') && !uni.getStorageSync('longitude')) {
				uni.getLocation({
					type: 'wgs84',
					geocode: true, //设置该参数为true可直接获取经纬度及城市信息
					success: function(res) {
						console.log(res, '地理位置')
						latitude.value = res.latitude
						longitude.value = res.longitude
						uni.setStorageSync('latitude', res.latitude)
						uni.setStorageSync('longitude', res.longitude)
						getStorInfo(longitude.value, latitude.value)
					},
					fail: function() {
						console.log('获取地址失败')
						// getStorInfo()
					}
				})
			} else {
				let longitude = uni.getStorageSync('longitude ');
				let latitude = uni.getStorageSync('latitude');
				getStorInfo(longitude, latitude)
			}
		} else {
			getStoreInfo()
		}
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
	const routerGo = (url) => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.navigateTo({
			url: url
		})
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
	}

	.swiperBox {
		// position: fixed;
		// top: 0;
		width: 100%;
		// z-index: 99;
	}

	.fixedBox {
		// position: fixed;
		// top: 230px;
		width: 100%;
		// z-index: 999;
		padding-bottom: 10rpx;
	}

	.mdFixed {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 120rpx);
		margin: auto;
		padding: 30rpx 30rpx;
		margin-top: -8%;
		position: relative;
		z-index: 9;
	}

	.mdFixed_ {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 120rpx);
		margin: auto;
		padding: 20rpx 30rpx;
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
		// margin-left: -40rpx;
		// margin-right: -30rpx;
		background-color: #F4F4F4;
		width: 100%;
		// border: solid;
	}

	.container_box {
		// position: absolute;
		// top: 66%;
		width: 100%;
		padding-bottom: 100rpx;
	}
</style>