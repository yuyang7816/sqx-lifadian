<template>
	<view class="">
		<view class="swiperBox" v-if="serviceInfo">
			<up-swiper :list="serviceInfo.slideImg.split(',')" height="260" @click="previewImage"></up-swiper>
			<!-- <image :src="serviceInfo.img?serviceInfo.img:'/static/logo.png'" mode="aspectFill" style="width: 100%;height: 480rpx;">
			</image> -->
		</view>
		<view class="bg padding" v-if="serviceInfo">
			<view class="flex align-center justify-between">
				<view class="flex" style="align-items: center;">
					<view class="text-bold mainColor f48"><text class="f32">￥</text>{{serviceInfo.price || '0'}}</view>
					<view class="vipbox">
						<view class="cFF padding-lr-xs"
							style="background: linear-gradient(122deg, #1F1F1F 0%, #6B696C 46%, #0C0304 100%);border-radius: 4rpx;height: 34rpx;">
							VIP
						</view>
						<view class=" text-bold" style="padding: 0 8rpx;">￥{{serviceInfo.vipPrice || '0'}}</view>
					</view>
				</view>
				<view class="f26 c99">服务时长{{serviceInfo.itemDuration || '0'}}min</view>
			</view>
			<view class="f34 text-bold margin-tb-xs">{{serviceInfo.name||'暂无'}}</view>
			<view class="f28 c99">{{serviceInfo.description||'暂无'}}</view>
		</view>
		<view class="bg padding margin-top-sm">
			<view class="text-bold f32">{{storeInfo.name || ''}}</view>
			<view class="flex align-center justify-between">
				<view class=" margin-top-xs" style="width: 80%;">
					<view class="flex align-center ">
						<image src="/static/image/icon/biao.png" mode="" style="width: 30rpx;height: 30rpx;margin-right: 8rpx;">
						</image>
						<view class="f28 c99" style="margin-top: -6rpx;">{{storeInfo.businessHours ||''}}</view>
					</view>
					<view class="flex align-start margin-top-xs" style="width: 100%;">
						<image src="/static/image/icon/dingwei.png" mode="" style="width: 30rpx;height: 30rpx;margin-right: 8rpx;">
						</image>
						<view class="f28 c99" style="width: 80%;margin-top: -6rpx;">
							{{storeInfo.address || ''}}{{storeInfo.name || ''}}
						</view>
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
		<view class="bg fixedBox">
			<view class="margin-left margin-tb-sm" @click="sharUrl">
				<image src="/static/image/icon/fenxiangxiao.png" mode="" style="width: 35rpx;height: 35rpx;"></image>
				<view class="f24 c66 ">分享</view>
			</view>
			<view class="yuyueBtn"
				@click="routerGo('/subpackage/hairstyleDetail/confirmOrder?serviceId='+serviceId+'&shopId='+shopId+'&hairdresserId='+hairdresserId)">
				立即预约</view>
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
	const list1 = reactive([ //顶部轮播图
		'/static/logo.png',
		'/static/logo.png',
		'/static/logo.png'
	]);

	const previewImage = (index) => {
		let imgArr = serviceInfo.slideImg.split(',');
		uni.previewImage({
			urls: imgArr,
			current: imgArr[index]
		});
	};

	const serviceInfo = reactive({});
	// 获取服务项目详情
	const getServiceInfo = () => {
		let data = {
			id: serviceId.value,
			// hairdresserId:''
		}
		uni.showLoading({
			title: "加载中..."
		})
		proxy.$http.postJson('/app/serviceItem/info', data).then(res => {
			// proxy.$http.postJson('/app/hairdresserItem/hairdresserItem', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				Object.assign(serviceInfo, res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const storeInfo = reactive({});
	// 获取店铺信息
	const getStoreInfo = () => {
		let data = {
			shopId: shopId.value
		}
		proxy.$http.postJson('/app/shopInfo/info', data).then(res => {
			if (res.code == 0) {
				Object.assign(storeInfo, res.data)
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
	const bindGps = () => {
		uni.openLocation({
			latitude: storeInfo.lat - 0, //要去的纬度-地址       
			longitude: storeInfo.lng - 0, //要去的经度-地址
			name: storeInfo.name, //地址名称
			address: storeInfo.name, //详细地址名称
			success: function() {
				console.log('导航成功');
			},
			fail: function(error) {
				console.log(error)
			}
		});
	};

	// 联系店铺
	const callShop = () => {
		uni.makePhoneCall({
			phoneNumber: storeInfo.contact
		})
	};

	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};

	//分享
	const sharUrl = () => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		// #ifndef MP-WEIXIN
		let relationId = uni.getStorageSync('invitationCode');
		let modalContent = '';
		modalContent = 'https://lfd.xianmaxiong.com/subpackage/activity/activityDet?serviceId=' +
			serviceId.value + '&otherInviterCode=' + relationId + '&shopId=' + shopId.value + '&hairdresserId=' +
			hairdresserId.value;
		uni.showModal({
			title: '分享好友',
			content: modalContent,
			showCancel: true,
			cancelText: '关闭',
			confirmText: '一键复制',
			confirmColor: '#4CB6FF',
			success: res => {
				if (res.confirm) {
					uni.setClipboardData({
						data: modalContent,
						success: function() {
							console.log('success');
							uni.showToast({
								title: '复制成功',
								icon: 'none'
							})
						}
					});
				}
			}
		});
		// #endif
	};

	const serviceId = ref(''); //服务id
	const shopId = ref(''); //店铺id
	const hairdresserId = ref(''); //发型师id
	onLoad(option => {
		if (option.serviceId) {
			serviceId.value = option.serviceId
			getServiceInfo()
		}
		if (option.shopId) {
			shopId.value = option.shopId
			getStoreInfo()
		}
		if (option.hairdresserId) {
			hairdresserId.value = option.hairdresserId
		}
	});
	onShow(() => {

	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>

<style lang="scss">
	page {
		background-color: #F5F5F5;
	}

	.yuyueBtn {
		background-color: #0B0301;
		padding: 0 240rpx;
		color: #FFFFFF;
		margin-right: 30rpx;
		height: 80rpx;
		line-height: 80rpx;
		border-radius: 40rpx;
		margin-top: 20rpx;
	}

	.fixedBox {
		position: fixed;
		bottom: 0;
		width: 100%;
		height: 120rpx;
		display: flex;
		justify-content: space-between;
	}

	.bg {
		background-color: #FFFFFF;
	}

	.swiperBox {
		width: 100%;
	}

	.vipbox {
		width: max-content;
		background-color: #F1E0CE;
		display: flex;
		align-items: center;
		border-radius: 4rpx;
		height: 34rpx;
		font-size: 20rpx;
		margin-left: 10rpx;
		line-height: 34rpx;
		margin-top: 15rpx;
	}
</style>