<template>
	<view>
		<view class="swiperBox">
			<!-- <up-swiper :list="list1" height="250" style="width: calc(100% - 60rpx);margin: auto;margin-top: 40rpx;"></up-swiper> -->
			<image :src="cardInfo.img" mode=""
				style="height: 500rpx;width: calc(100% - 60rpx);margin: auto;display: block;border-radius: 16rpx;">
			</image>
		</view>
		<view style="margin-top: 0%;padding-bottom: 100rpx;background-color: #FFFFFF;padding: 30rpx;">
			<view class="f28 padding-bottom-sm padding-top-sm">选择面值</view>
			<scroll-view class="scroll-view_H" scroll-x="true" scroll-left="0">
				<view class="flex">
					<view class="wdq_itemview"
						:style="{height:moneyIndex == index?'180rpx':'140rpx',border:moneyIndex == index?'solid #333333 2rpx':'solid #bfbfbf 2rpx'}"
						v-for="(item,index) in cardInfo.cardValueList" @click="selectMoney(item,index)">
						<view class="f50 text-heavy padding-lr-xl padding-top-xs"><text class="f30">￥</text>{{item.price}}</view>
						<view class="f24 c99 padding-lr-xl">面值￥{{item.faceValue}}</view>
						<view class="padding-lr-sm margin-top-xs" v-if="moneyIndex == index">
							<up-number-box v-model="cardNum" @change="valChange" button-size="20" color="#333333" bgColor="#FFFFFF"
								iconStyle="color: #000000;font-size:20rpx;background-color:#FFFFFF;"></up-number-box>
						</view>
					</view>
				</view>
			</scroll-view>
			<view>
				<view class="f28 padding-bottom-sm padding-top-sm">购买须知</view>
				<view class="f26 c99">1、适用范围:可用于优剪线下1500+门店所有项目</view>
				<view class="f26 c99">2、转赠有且允许转赠送一次</view>
				<view class="f26 c99">3、转赠后24小时之内未领取自动回收到转赠人账户</view>
				<view class="f26 c99">4、绑定后无法再赠送</view>
				<view class="f26 c99">5、电子心意卡可多次使用，不可兑换现金，不设找零</view>
				<view class="f26 c99">6、一旦绑定成功或被赠送人领取成功U礼卡不支持退款</view>
			</view>
		</view>
		<view class="bg fixedBox">
			<view class="flex align-center flex-wrap padding-lr">
				<up-checkbox label="阅读并同意" name="agree" usedAlone shape="circle" size="14" labelSize="13"
					v-model:checked="aloneChecked" activeColor="#E3193F">
				</up-checkbox>
				<view class="f24" @click="routerGo('/package/setting/allNeedShowYx?type=biz_prepay_text')">《U礼卡预付章程》</view>
				<view class="f24" @click="routerGo('/package/setting/allNeedShowYx?type=biz_use_rule')">《U礼卡购买与使用规则》</view>
			</view>
			<view class="yuyueBtn" @click="showPayWay">立即支付</view>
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
				<view style="display: flex;height: 100rpx;align-items: center;" class="justify-between"
					v-if="walletInfo.money > 0">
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
	const tabList = reactive([{
			name: '购买U礼卡'
		},
		{
			name: '我的U礼卡'
		}
	]);
	const aloneChecked = ref(false);
	const payShow = ref(false);


	const allCardPrice = computed(() => { //计算支付总金额
		return (cardNum.value * payCardMzInfo.price).toFixed(2)
	});

	const showPayWay = () => {
		if (aloneChecked.value == false) {
			uni.showToast({
				title: "请阅读并同意《U礼卡预付章程》和《U礼卡购买与使用规则》",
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
			businessType: 3, //业务类型 1：预约服务 2：开通vip 3: 购买u礼卡
			redirectUri: '/my/uGiftCard/uCard',
			clientId: 'sys_h5_domain', //新项目如果只有一个端 就是这个,多个就不是，每个端不一样
			amount: allCardPrice.value,
			extensions: {
				cardValueId: payCardMzInfo.id,
				cardId: cardId.value,
				num: cardNum.value,
				payableAmount: allCardPrice.value
			}
		}
		// console.log(payCardMzInfo, "payCardMzInfo")
		// return
		// 余额支付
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
		console.log(data, "aaaaaaaaa")
		// return
		if (payWay.value == 5) { //余额支付
			proxy.$http.postJson('/app/base/local/pay', data).then(res => {
				uni.hideLoading()
				if (res.code == 0) {
					uni.showToast({
						title: "购买成功",
						icon: 'none',
						duration: 2000
					})
					payShow.value = false
					uni.navigateBack()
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
			// #ifdef H5
			proxy.$http.postJson('/app/base/wxpay/pay', data).then(red => {
				callPay(red);
			});
			// #endif
			// #ifdef APP-PLUS
			proxy.$http.postJson('/app/base/wxpay/pay', data).then(red => {
				setPayment('wxpay', red.data);
			});
			// #endif
			// #ifdef MP-WEIXIN
			proxy.$http.postJson('/app/base/wxpay/pay', data).then(red => {
				uni.hideLoading()
				uni.requestPayment({
					provider: 'wxpay',
					timeStamp: red.timestamp,
					nonceStr: red.noncestr,
					package: red.package,
					signType: red.signType,
					paySign: red.sign,
					success: function(ress) {
						uni.showToast({
							title: "购买成功",
							icon: 'none',
							duration: 2000
						})
						payShow.value = false
						uni.navigateBack()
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
					title: "购买成功",
					icon: 'none',
					duration: 2000
				})
				payShow.value = false
				uni.navigateBack()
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
						title: "购买成功",
						icon: 'none',
						duration: 2000
					})
					payShow.value = false
					uni.navigateBack()
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};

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
	const cardInfo = reactive({});
	// 获取卡片详情
	const getCardInfo = () => {
		let data = {
			id: cardId.value
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/card/info', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				Object.assign(cardInfo, res.data)
				Object.assign(payCardMzInfo, res.data.cardValueList[0])
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};



	const cardNum = ref(1); //面值绑定数量
	const valChange = (e) => { //面值数量选择
		cardNum.value = e.value
	};


	const moneyIndex = ref(0);
	const payCardMzInfo = reactive({}); //当前u礼卡所选的支付面值信息
	const selectMoney = (item, index) => {
		moneyIndex.value = index
		Object.assign(payCardMzInfo, item)
		cardNum.value = 1
	}

	const walletInfo = reactive({});
	// 获取钱包详情
	const getWalletInfo = () => {
		proxy.$http.get('/app/wallet/info').then(res => {
			if (res.code == 0) {
				Object.assign(walletInfo, res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	const cardId = ref('');
	onLoad(option => {
		console.log(option, "option")
		cardId.value = option.id
		if (cardId.value) {
			getCardInfo()
		}
		getWalletInfo()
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
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	}
</script>

<style lang="scss">
	page {
		background-color: #FFFFFF;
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

	:deep(.u-number-box) {
		justify-content: center;
	}

	:deep() .u-checkbox__label-wrap {
		margin-bottom: 8rpx;
	}

	.yuyueBtn {
		background-color: #0B0301;
		color: #FFFFFF;
		height: 80rpx;
		line-height: 80rpx;
		border-radius: 40rpx;
		margin-top: 20rpx;
		width: calc(100% - 60rpx);
		margin: auto;
		text-align: center;
		margin-bottom: 50rpx;
	}

	.fixedBox {
		position: fixed;
		bottom: 0;
		width: 100%;
		border-top: solid 1rpx #efefef;
	}

	:deep() .u-number-box__plus,
	:deep() .u-number-box__minus {
		width: max-content;
	}

	:deep() .u-number-box {
		width: 180rpx;
	}

	:deep() .u-number-box__minus--disabled {
		background-color: transparent !important;
	}

	.wdq_itemview {
		border-radius: 16rpx;
		margin-right: 20rpx;
	}

	.scroll-view_H {
		white-space: nowrap;
		width: 100%;
		margin: auto;
		display: flex;
	}

	.list_image {
		width: 100%;
		height: 230rpx;

		image {
			width: 100%;
			height: 100%;
		}
	}

	.swiperBox {
		width: 100%;
		height: 34vh;
		background-color: #F7F7F7;
		padding-top: 20rpx;
	}

	.ticketList {
		background-color: #FFFFFF;
		width: calc((100%/2) - 15rpx);
		border-radius: 16rpx;
		margin-bottom: 30rpx;
		overflow: hidden;
	}

	.ticketList:nth-last-child(-n+2) {
		margin-bottom: 0 !important;
	}

	.useBtn {
		color: #FF130A;
		border: solid #FF130A 1rpx;
		border-radius: 24rpx;
		font-size: 24rpx;
		width: 128rpx;
		height: 48rpx;
		text-align: center;
		line-height: 48rpx;
	}

	.tabList {
		position: fixed;
		top: 0;
		width: 100%;
		background-color: #FFFFFF;
		z-index: 99;
	}
</style>