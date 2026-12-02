<template>
	<view class="">
		<view class="backColor">
			<view class="vipBox flex align-center justify-between">
				<view class="flex align-center">
					<view class="userImage">
						<image :src="userInfo.avatar?userInfo.avatar:'/static/logo.png'" mode="aspectFill"
							style="width: 100rpx;height: 100rpx;border-radius: 50%;"></image>
					</view>
					<view class="text-color">
						<view class="f34 text-bold">{{userInfo.userName}}</view>
						<view class="f24" v-if="userInfo.isVip == 0">开通立项专属VIP特权</view>
						<view class="f24" v-if="userInfo.isVip == 1">
							到期时间：{{userInfo.userVip.expireTime.replace(/T/g," ").slice(0,10)}}</view>
					</view>
				</view>
				<image src="/static/image/my/vip_.png" mode="" style="width: 164rpx;height: 146rpx;"></image>
			</view>
			<view class="f32 text-bold text-center margin-tb-lg" style="color: #2E3152;">专属{{vipQyList.length||'6'}}大特权</view>
			<view class="quanyiBox">
				<view class="text-center quanyi_" v-for="item in vipQyList">
					<image :src="item.img" mode="" style="width: 76rpx;height: 76rpx;border-radius: 50%;"></image>
					<view class="f24">{{item.name}}</view>
				</view>
			</view>
		</view>

		<view class="margin-lr" style="margin-top: 190rpx;">
			<scroll-view class="scroll-view_H" scroll-x="true">
				<view class=" text-center" :class="selectIndex == index?'vipPrice_a':'vipPrice'"
					v-for="(item,index) in vipFlList" :key="index" @click="selectMoney(item,index)">
					<view class="text-bold margin-top-xl">{{item.name}}</view>
					<view class="f64 text-bold"><text class="f30">￥</text>{{item.price}}</view>
					<view class="f26" style="text-decoration-line: line-through;">￥{{item.originalPrice}}</view>
				</view>
			</scroll-view>
			<view class="f32 text-bold text-center kaitongBtn margin-top" @click="showPayWay">
				{{userInfo.isVip == 1?'立即续费':'立即开通'}}
			</view>
			<view class="flex align-center justify-center margin-top-xs">
				<up-checkbox label="我已阅读并同意遵守" name="agree" usedAlone v-model:checked="aloneChecked" shape="circle"
					labelSize="12">
				</up-checkbox>
				<view class="f24 margin-top-xs" style="color:#323555;"><text
						@click="routerGo('/package/setting/allNeedShowYx?type=biz_user_service_contract')">《用户协议》</text>和<text
						@click="routerGo('/package/setting/allNeedShowYx?type=biz_user_privacy')">《隐私政策》</text>
				</view>
			</view>

		</view>
		<up-popup :show="payShow" @close="payShow = false" :closeOnClickOverlay="true" round="12" :closeable="true">
			<view class="activity_bm  padding">
				<view class="f30 text-bold margin-bottom-lg">支付方式</view>
				<view class="flex align-center" style="margin: auto;margin-top: 20rpx;" v-for="(item, index) in payList"
					:key="index">
					<view class="">
						<image :src="item.image" mode=""
							style="width: 55rpx;height: 55rpx;margin-right: 20rpx;border-radius: 50rpx;">
						</image>
					</view>
					<up-radio-group v-model="payWay" iconPlacement="right" @change='selectWay(item.id)'>
						<up-radio :customStyle="{marginBottom: '8px'}" :label="item.name" :name="item.id" activeColor="#E3193F"
							inactiveColor="#272833">
						</up-radio>
					</up-radio-group>
				</view>
				<view style="display: flex;height: 100rpx;align-items: center;" class="justify-between">
					<view style="display: flex;width:80%;align-items: center;">
						<image src="/my/static/jb.png" style="width: 55rpx;height: 55rpx;border-radius: 50rpx;"></image>
						<view style="font-size: 30rpx;margin-left: 20rpx;width: 70%;color: #333333;">余额
						</view>
					</view>
					<view class="" @click='selectWay(5)'>
						<image src="/my/static/weixuanzhongyuanquan (2).png" mode=""
							style="width: 38rpx;height: 38rpx;border-radius: 50%;" v-if="!isBalance"></image>
						<image src="/my/static/choose (1).png" mode="" v-if="isBalance"
							style="width: 38rpx;height: 38rpx;border-radius: 50%;"></image>
					</view>
				</view>
				<view class="payBtn" @click="buyCard">立即支付</view>
			</view>
		</up-popup>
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

	const payShow = ref(false);

	const routerGo = (url) => {
		uni.navigateTo({
			url
		})
	}

	const showPayWay = () => {
		if (!uni.getStorageSync('token')) {
			uni.showModal({
				title: '提示',
				content: '您还未登录,请先登录',
				success: function(res) {
					if (res.confirm) {
						uni.navigateTo({
							url: '/pages/public/login'
						})
					}
				}
			})
			return
		}
		if (aloneChecked.value == false) {
			uni.showToast({
				title: "请阅读并同意《用户协议》和《隐私政策》",
				icon: 'none'
			})
			return
		}
		payShow.value = true
	};
	// 购买U礼卡
	const buyCard = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			platform: payWay.value, //支付平台 1微信 2支付宝 3paypal 4stripe 5余额
			businessType: 2, //业务类型 1：预约服务 2：开通vip 3: 购买u礼卡
			redirectUri: '/pages/my/my',
			clientId: 'sys_h5_domain', //新项目如果只有一个端 就是这个,多个就不是，每个端不一样
			amount: viMoney.value,
			extensions: {
				vipInfoId: vipInfoId.value,
				payableAmount: viMoney.value
			}
		}
		// #ifdef H5
		data.tradeType = 'WEB'; //支付类型 应用：APP 网页：WEB 小程序：JSAPI
		// #endif
		// #ifdef APP-PLUS
		data.tradeType = 'APP'
		// #endif
		// #ifdef MP-WEIXIN
		data.tradeType = 'JSAPI'
		// #endif
		uni.showLoading({
			title: '支付中...'
		})
		if (payWay.value == 5) { //余额支付
			proxy.$http.postJson('/app/base/local/pay', data).then(res => {
				uni.hideLoading()
				if (res.code == 0) {
					uni.showToast({
						title: "开通成功",
						icon: 'none',
						duration: 2000
					})
					getUserInfo()
					selectIndex.value = 0
					payShow.value = false
				} else {
					uni.showToast({
						title: res.msg,
						icon: 'none',
						duration: 2000
					})
				}
			})
		} else if (payWay.value == 1) { //微信支付
			data.wxPayParam = {
				clientId: 'sys_h5_domain', //新项目如果只有一个端 就是这个,多个就不是，每个端不一样
				tradeType: data.tradeType
			};
			data.openId = uni.getStorageSync('openId')
			// #ifdef H5
			proxy.$http.postJson('/app/base/wxpay/pay', data).then(red => {
				callPay(red);
			});
			// #endif
			// #ifdef APP-PLUS
			proxy.$http.postJson('/app/base/wxpay/pay', data).then(red => {
				console.log(red, "redred")
				setPayment('wxpay', red.data);
			});
			// #endif
			// #ifdef MP-WEIXIN
			proxy.$http.postJson('/app/base/wxpay/pay', data).then(red => {
				uni.hideLoading()
				let wxPayment = red.data
				uni.requestPayment({
					provider: 'wxpay',
					timeStamp: wxPayment.timeStamp,
					nonceStr: wxPayment.nonceStr,
					package: wxPayment.packageValue,
					signType: wxPayment.signType,
					paySign: wxPayment.paySign,
					success: function(ress) {
						uni.showToast({
							title: "开通成功",
							icon: 'none',
							duration: 2000
						})
						getUserInfo()
						selectIndex.value = 0
						payShow.value = false
					},
					fail: function(err) {
						uni.hideLoading();
						uni.showToast({
							title: '支付失败',
							icon: 'none'
						})
					}
				});
			});
			// #endif
		} else if (payWay.value == 2) { //支付宝
			data.wxPayParam = {
				clientId: 'sys_h5_domain', //新项目如果只有一个端 就是这个,多个就不是，每个端不一样
				tradeType: data.tradeType
			};
			// #ifdef H5
			proxy.$http.postJson('/app/base/alipay/wapPay', data).then(red => {
				const div = document.createElement('div')
				div.innerHTML = red.data //此处form就是后台返回接收到的数据
				document.body.appendChild(div)
				document.forms[0].submit()
			});
			// #endif
			// #ifdef APP-PLUS
			proxy.$http.postJson('/app/base/alipay/appPay', data).then(red => {
				console.log(red,data, "redred")
				setPayment('alipay', red.data);
			});
			// #endif
		}
	};
	const setPayment = (name, order) => {
		console.log(order.data, "orderorder")
		let orderObj = {};
		if (name == 'wxpay') {
			orderObj = {
				appid: order.appId, // 微信开放平台 - 应用 - AppId，注意和微信小程序、公众号 AppId 可能不一致
				noncestr: order.nonceStr, // 随机字符串
				package: order.packageValue, // 固定值
				partnerid: order.partnerId, // 微信支付商户号
				prepayid: order.prepayId, // 统一下单订单号
				timestamp: order.timeStamp, // 时间戳（单位：秒）
				sign: order.sign // 签名，这里用的 MD5/RSA 签名}
			}
		} else {
			orderObj = order
		}
		uni.requestPayment({
			provider: name,
			orderInfo: orderObj, //微信、支付宝订单数据
			success: function(res) {
				console.log(res)
				uni.hideLoading();
				uni.showToast({
					title: "开通成功",
					icon: 'none',
					duration: 2000
				})
				getUserInfo()
				selectIndex.value = 0
				payShow.value = false
			},
			fail: function(err) {
				console.log(err)
				uni.hideLoading();
			},
			complete() {
				uni.hideLoading();
			}
		});
	};
	const callPay = (response) => {
		if (typeof WeixinJSBridge === "undefined") {
			if (document.addEventListener) {
				document.addEventListener('WeixinJSBridgeReady', onBridgeReady(response), false);
			} else if (document.attachEvent) {
				document.attachEvent('WeixinJSBridgeReady', onBridgeReady(response));
				document.attachEvent('onWeixinJSBridgeReady', onBridgeReady(response));
			}
		} else {
			onBridgeReady(response);
		}
	};
	const onBridgeReady = (response) => {
		if (!response.package) {
			return;
		}
		console.log(response, '++++++++')
		WeixinJSBridge.invoke(
			'getBrandWCPayRequest', {
				"appId": response.appid, //公众号名称，由商户传入
				"timeStamp": response.timestamp, //时间戳，自1970年以来的秒数
				"nonceStr": response.noncestr, //随机串
				"package": response.package,
				"signType": response.signType, //微信签名方式：
				"paySign": response.sign //微信签名
			},
			function(res) {
				console.log(res, '/*-/*-/*-')
				if (res.err_msg === "get_brand_wcpay_request:ok") {
					// 使用以上方式判断前端返回,微信团队郑重提示：
					//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
					uni.hideLoading();
					uni.showToast({
						title: "开通成功",
						icon: 'none',
						duration: 2000
					})
					payShow.value = false
					selectIndex.value = 0
					getUserInfo()
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};
	const userInfo = reactive({});
	// 获取用户信息
	const getUserInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.getT('/app/base/user/getUserInfoById', data).then(res => {
			if (res.code == 0) {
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
	const vipQyList = reactive([]);
	// 获取会员权益
	const getVipQy = () => {
		proxy.$http.get('/app/vipEquity/list').then(res => {
			if (res.code == 0) {
				vipQyList.splice(0, vipQyList.length, ...res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	const vipFlList = reactive([]);
	// 获取会员分类
	const getVipFlList = () => {
		proxy.$http.get('/app/vipInfo/list').then(res => {
			if (res.code == 0) {
				vipFlList.splice(0, vipFlList.length, ...res.data)
				viMoney.value = vipFlList[0].price
				vipInfoId.value = vipFlList[0].id
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}





	const payWay = ref('');
	const isBalance = ref(false);
	const payList = reactive([])
	const selectWay = (id) => {
		payWay.value = id;
		if (id == 5) {
			isBalance.value = true
		} else {
			isBalance.value = false
		}
		console.log(payWay.value, 'payWay.value ')
	};

	const aloneChecked = ref(false); //协议
	const selectIndex = ref(0); //所选vip类型
	const viMoney = ref(0);
	const vipInfoId = ref('');
	const selectMoney = (item, index) => { //所选vip类型
		selectIndex.value = index
		viMoney.value = item.price
		vipInfoId.value = item.id
	}
	const checkboxChange = (n) => { //协议
		console.log('change', n);
	};
	onLoad(option => {
		getVipQy()
		getVipFlList()
		getUserInfo()
		// #ifdef MP-WEIXIN
		payList.splice(0, payList.length);
		payWay.value = 1;
		let data = [];
		let data1 = [{
			id: 1,
			image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
			name: '微信'
		}]
		payList.splice(0, payList.length, ...data1)
		// #endif


		// #ifdef APP-PLUS
		payList.splice(0, payList.length);
		payWay.value = 1;
		let data1 = [{
			id: 1,
			image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
			name: '微信'
		}, {
			id: 2,
			image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
			name: '支付宝'
		}]
		payList.splice(0, payList.length, ...data1)
		// #endif

		// #ifdef H5
		let target = navigator.userAgent.toLowerCase();
		let isWeixin = (/micromessenger/.test(target)) ? true : false;
		payList.splice(0, payList.length);
		if (isWeixin) {
			payWay.value = 1;
			let data1 = [{
				id: 1,
				image: 'https://renwu.xiansqx.com/img/20210813/e71382c1b8404e4f96c6d6e89d305329.png',
				name: '微信'
			}]
			payList.splice(0, payList.length, ...data1)
		} else {
			payWay.value = 2;
			let data1 = [{
				id: 2,
				image: 'https://renwu.xiansqx.com/img/20210813/56cde02b040e453ead8b5d2c0dc17e18.png',
				name: '支付宝'
			}]
			payList.splice(0, payList.length, ...data1)
		}
		// #endif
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
		background-color: #EFEFEF;
	}

	.payBtn {
		background-color: #E3193F;
		border-radius: 44rpx;
		height: 88rpx;
		color: #FFFFFF;
		text-align: center;
		line-height: 88rpx;
		width: 100%;
		margin-top: 50rpx;
	}

	:deep().u-checkbox {
		margin: 0rpx !important;
	}

	:deep().u-radio__text {
		font-size: 28rpx !important;
		color: #333333 !important;
	}

	:deep().u-radio {
		// justify-content: space-between;
		width: 100%;
	}

	:deep().u-radio__icon-wrap {
		// background-color: #272833 !important;
		// border: solid #CCCCCC 1rpx !important;
		border-color: #CCCCCC !important;
	}

	:deep() .u-checkbox__icon-wrap--circle {
		width: 32rpx !important;
		height: 32rpx !important;
		margin-top: 6rpx;
		margin-left: 10rpx;
	}

	.kaitongBtn {
		background: linear-gradient(268deg, #E4C18B 0%, #F8E4C1 100%);
		width: calc(100% - 10rpx);
		margin: auto;
		height: 100rpx;
		line-height: 100rpx;
		border-radius: 50rpx;
		margin-top: 55rpx;
	}

	.vipPrice {
		width: 220rpx;
		height: 260rpx;
		margin-right: 10rpx;
		border-radius: 16rpx;
		background: #FFFFFF;
		display: inline-block;
		color: #242424;
	}

	.vipPrice_a {
		width: 220rpx;
		height: 260rpx;
		margin-right: 10rpx;
		border-radius: 16rpx;
		background: linear-gradient(118deg, #FFEBD0 0%, #ECCCA3 100%);
		display: inline-block;
		color: #242424;
	}

	.scroll-view_H {
		white-space: nowrap;
		width: 100%;
	}

	.quanyi_ {
		width: calc(100%/3);
		margin-bottom: 30rpx;
	}

	.quanyiBox {
		background-color: #FBFEFB;
		border-radius: 24rpx;
		display: flex;
		flex-wrap: wrap;
		width: calc(100% - 110rpx);
		margin: auto;
		padding: 35rpx 20rpx;
		padding-bottom: 0;
	}

	.text-color {
		color: #F8ECD0;
	}

	.vipBox {
		width: calc(100% - 120rpx);
		margin: auto;
		background: linear-gradient(90deg, #3D4559 0%, #2D2B3A 100%);
		border-radius: 24rpx;
		padding: 30rpx;
	}

	.backColor {
		background:
			linear-gradient(to bottom, transparent 0%, #EFEFEF 100%) no-repeat center bottom / 100% 200px,
			linear-gradient(90deg, #EFF7EB 0%, #FDE3DE 100%);
		width: 100%;
		height: 500rpx;
		padding-top: 40rpx;
	}

	.userImage {
		border-radius: 50%;
		border: solid 5rpx #F7E8C7;
		width: 100rpx;
		height: 100rpx;
		margin-right: 20rpx;

		image {
			display: block;
			margin: auto;
		}
	}
</style>