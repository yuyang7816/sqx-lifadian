<template>
	<view>
		<view class="searchBox">
			<view class="idBox">
				<view class="flex align-center">
					<image :src="userInfo.avatar?userInfo.avatar:'/static/logo.png'" mode="aspectFill"
						style="width: 105rpx;height: 105rpx;border-radius: 50%;" @click="routerGo('/pages/my/userinfo')"></image>
					<view class="margin-left-sm" v-if="userId">
						<view class="flex align-center">
							<view class="f34 text-bold">{{userInfo.userName||'游客'}}</view>
							<view class="vipBoxTop">VIP{{userInfo.isVip == 0 ?'未开通':'已开通'}}</view>
						</view>
						<view class="c99 f24">{{hideMiddleDigits(userInfo.phone)}}</view>
					</view>
					<view class="margin-left-sm" v-if="!userId">
						<view class="flex align-center">
							<view class="f34 text-bold" @click="routerGo('/pages/public/login')">登录</view>
							<view class="vipBoxTop">VIP未开通</view>
						</view>
					</view>
				</view>
				<view class="vipBox flex align-center justify-between margin-top" v-if="userInfo.isVip == 0 || !userId">
					<view class="">
						<view class="f30 margin-bottom-xs" style="font-weight: 500;">快成为尊贵的VIP用户吧</view>
						<view class="c99 f24">全年不限次</view>
					</view>
					<view class="nowBtn" @click="routerGo('/my/vip/index')">立即开通</view>
				</view>
				<view class="vipBox flex align-center justify-between margin-top" v-if="userInfo.isVip == 1&&userId">
					<view class="">
						<view class="f30 margin-bottom-xs" style="font-weight: 500;">尊贵的VIP用户</view>
						<view class="c99 f24">到期时间：{{userInfo.userVip.expireTime.replace(/T/g," ").slice(0,10)}}</view>
					</view>
					<view class="nowBtn" @click="routerGo('/my/vip/index')">立即查看</view>
				</view>
			</view>
		</view>
		<!-- :style="{top:fixedBoxHeight+'px'}" -->
		<view class="container_box">
			<view class="list_cont">
				<view class="list_cont_" style="width: 25%;" @click="routerGo('/my/wallet/index')">
					<view class="f42 text-bold">{{userData.amount || '0.00'}}</view>
					<view class="f26">总余额</view>
				</view>
				<view class="list_cont_" style="width: 60%;" @click="routerGo('/my/ticket/ticket')">
					<view class="f42 text-bold">{{userData.couponCount || '0'}}</view>
					<view class="f26">优惠券</view>
				</view>
				<view class="list_cont_" style="width: 25%;" @click="routerGo('/my/uGiftCard/uCard')">
					<view class="f42 text-bold">{{userData.cardCount || '0'}}</view>
					<view class="f26">U礼卡</view>
				</view>
			</view>
			<view class="list_cont" style="display: block;">
				<view class="flex align-center justify-between margin-bottom"
					@click="routerGo('/subpackage/orderList/orderList')">
					<view class="f28">我的订单</view>
					<up-icon name="arrow-right" color="#999999" size="16"></up-icon>
				</view>
				<view class="flex align-center justify-between">
					<view class="text-center margin-left-sm"
						@click="routerGo('/subpackage/orderList/orderList?orderStatus=0&index=1')">
						<image src="/static/image/my/dfk.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">待付款</view>
					</view>
					<view class="text-center" @click="routerGo('/subpackage/orderList/orderList?orderStatus=1&index=2')">
						<image src="/static/image/my/dsy.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">待使用</view>
					</view>
					<view class="text-center margin-right-sm"
						@click="routerGo('/subpackage/orderList/orderList?orderStatus=2&index=3')">
						<image src="/static/image/my/ywc.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">已完成</view>
					</view>
				</view>
			</view>
			<view class="list_cont" style="display: block;padding: 40rpx 10rpx;padding-bottom: 0;width: calc(100% - 80rpx);">
				<view class="flex align-center flex-wrap">
					<view class="text-center setting" @click="selectKeFu">
						<image src="/static/image/my/kf.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">联系客服</view>
					</view>
					<view class="text-center setting" @click="routerGo('/my/jiameng/jiameng')"
						v-if="isShop != 1||shopStatus == 2||shopStatus == 3 ">
						<image src="/static/image/my/jm.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">我要加盟</view>
					</view>
					<view class="text-center setting" @click="routerGo('/pages/my/invitationUser')">
						<image src="/static/image/my/fx.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">分享好友</view>
					</view>
					<view class="text-center setting" @click="routerGo('/my/zhaopin/zhaopin')" v-if="isHairdresser != 1">
						<image src="/static/image/my/zp.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">发型师招聘</view>
					</view>
					<view class="text-center setting" @click="routerGoShopCent('/shopViews/index/index')" v-if="isShop == 1">
						<image src="/static/image/my/shop.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">商家中心</view>
					</view>
					<view class="text-center setting" @click="routerGo('/employeeVIews/index/index')"
						v-if="isHairdresser == 1&&userId">
						<image src="/static/image/my/lfs.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">理发师中心</view>
					</view>
					<view class="text-center setting" @click="routerGo('/my/feedbackIndex/feedbackIndex')">
						<image src="/static/image/my/bzzx.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">帮助中心</view>
					</view>
					<view class="text-center setting" @click="routerGo('/my/feedback/index')">
						<image src="/static/image/my/yjfk.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">意见反馈</view>
					</view>
					<view class="text-center setting" @click="routerGo('/package/setting/setting')">
						<image src="/static/image/my/sz.png" mode="" style="width: 50rpx;height: 50rpx;"></image>
						<view class="f24 c66">设置中心</view>
					</view>
				</view>
			</view>
			<view style="height: 100rpx;"></view>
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





	//是否店长 1=是 0=否
	const isShop = ref('');
	// 是否理发师 1=是 0=否
	const isHairdresser = ref('');
	const userInfo = reactive({});
	// 获取用户信息
	const getUserInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.getT('/app/base/user/getUserInfoById', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				isHairdresser.value = res.data.isHairdresser
				isShop.value = res.data.isShop
				Object.assign(userInfo, res.data)
				uni.setStorageSync("isVip", res.data.isVip)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const userData = reactive({});
	// 获取用户数据统计
	const getUserDate = () => {
		proxy.$http.getT('/app/statistics/userData').then(res => {
			if (res.code == 0) {
				Object.assign(userData, res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	// 判断是否为手机号
	const isPhoneNumber = (phone) => {
		// 定义手机号的正则表达式，这里以中国大陆手机号为例
		const regex = /^1[3-9]\d{9}$/;
		return regex.test(phone);
	};
	// 是手机号则隐藏中间四位
	const hideMiddleDigits = (phone) => {
		if (isPhoneNumber(phone)) {
			// 隐藏中间4位，用*代替
			return phone.replace(/(\d{3})\d{4}(\d{4})/, '$1****$2');
		} else {
			// 如果不是手机号，直接返回原字符串
			return phone;
		}
	};


	const routerGo = (url) => {
		if (uni.getStorageSync('token')) {
			uni.navigateTo({
				url: url
			})
		} else {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}
	};
	//联系客服
	const selectKeFu = () => {
		let SelKeFu = uni.getStorageSync('SelKeFu')
		if (SelKeFu + '' == '1') { //手机号
			uni.makePhoneCall({
				phoneNumber: uni.getStorageSync('kefuPhone')
			});
		} else if (SelKeFu + '' == '2') { //企业微信
			// #ifdef MP-WEIXIN
			wx.openCustomerServiceChat({
				extInfo: {
					url: uni.getStorageSync('kefu')
				},
				corpId: uni.getStorageSync('kefuAppId'),
				success(res) {}
			})
			// #endif
			// #ifdef H5
			window.location.href = uni.getStorageSync('kefu')
			// #endif
			// #ifdef APP
			let kefu = uni.getStorageSync('kefu')
			console.log(kefu)
			plus.runtime.openURL(kefu, function(res) {});
			// #endif
		} else { //客服二维码页面
			uni.navigateTo({
				url: '/my/kefu/kefu'
			})
		}
	};

	const fixedBoxHeight = ref('');
	// 获取元素高度
	const calculateHeights = () => { //动态获取团游详细信息内容高度
		const query = uni.createSelectorQuery();
		query.select('.idBox').boundingClientRect(rect => {
			if (rect) {
				fixedBoxHeight.value = rect.height + 45;
			}
		});
		query.exec();
		console.log(fixedBoxHeight.value, "fixedBoxHeight.value")
	};

	// 获取店铺加盟审核状态
	const shopStatus = ref('');
	const shopId = ref('');
	// 获取店铺信息
	const getApply = () => {
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/shopInfo/myShop').then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				if (res.data) {
					shopId.value = res.data.shopId
					shopStatus.value = res.data.status //	是否营业中 0未营业 1营业中 2待审核 3:审核拒绝
					uni.setStorageSync('shopId', shopId.value)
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

	const routerGoShopCent = (url) => {
		if (uni.getStorageSync('token')) {
			if (shopStatus.value == 2) {
				uni.showModal({
					title: '提示',
					content: '店铺加盟申请正在审核中，请耐心等待',
					success: function(res) {
						if (res.confirm) {}
					}
				})
				return
			}
			if (shopStatus.value == 3) {
				uni.showModal({
					title: '提示',
					content: '店铺加盟申请被拒绝，请核对资料修改后重新提交',
					confirmText: '修改',
					success: function(res) {
						if (res.confirm) {
							uni.navigateTo({
								url: '/my/jiameng/jiameng'
							})
						}
					}
				})
				return
			}
			uni.navigateTo({
				url: url
			})
		} else {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}
	};

	onLoad(option => {

	});

	const userId = ref('');
	onShow(() => {
		setTimeout(() => {
			calculateHeights();
		}, 350); // 略大于过渡时间
		userId.value = uni.getStorageSync('userId');
		if (uni.getStorageSync('token')) {
			getUserInfo()
			getUserDate()
			getApply()
		} else {
			Object.keys(userInfo).forEach(key => {
				delete userInfo[key]
			})
			Object.keys(userData).forEach(key => {
				delete userData[key]
			})
		}
	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #F3F4F9;
	}

	.vipBoxTop {
		width: 160rpx;
		height: 42rpx;
		background-image: url('/static/image/my/vip.png');
		background-size: 100% 100%;
		background-repeat: no-repeat;
		text-align: center;
		padding-left: 30rpx;
		font-size: 24rpx;
		line-height: 42rpx;
		color: #FFFFFF;
		margin-left: 30rpx;
	}

	.setting {
		// margin: 0 35rpx;
		margin-bottom: 50rpx;
		width: calc((100%/4) - 1rpx);
		text-align: center;
	}

	// .setting:first-child {
	// 	margin-left: 0 !important;
	// }

	// .setting:nth-child(4n) {
	// 	margin-right: 0 !important;
	// }

	// .setting:nth-child(5) {
	// 	margin-left: 0 !important;
	// }

	.searchBox {
		background-color: #0A101E;
		width: 100%;
		// position: fixed;
		/* #ifdef MP-WEIXIN */
		top: -30rpx;
		/* #endif */
		/* #ifndef MP-WEIXIN */
		top: 80rpx;
		/* #endif */
		z-index: 99;
		padding: 50rpx 0 90rpx 0;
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
	}

	.idBox {
		width: calc(100% - 130rpx);
		margin: auto;
		background: linear-gradient(132deg, #D0D6E2 0%, #AAAEBA 100%);
		border-radius: 32rpx;
		border: solid 4rpx #FFFFFF;
		height: 270rpx;
		padding: 30rpx;
	}

	.vipBox {
		background: linear-gradient(90deg, #F9FEFA 0%, #DBE4F5 100%);
		border-radius: 24rpx;
		padding: 20rpx 30rpx;
	}

	.container_box {
		position: relative;
		// top: 33%;
		width: 100%;
		background-color: #F3F4F9;
		border-radius: 32rpx;
		z-index: 99;
		margin-top: -7%;
		padding-top: 10rpx;
	}

	.list_cont {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 120rpx);
		margin: 30rpx auto;
		padding: 30rpx 30rpx;
		display: flex;

		.list_cont_ {
			text-align: center;
		}
	}
</style>