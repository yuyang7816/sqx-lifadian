<template>
	<view>
		<view class="container_detail flex align-center">
			<image src="/static/image/icon/shizhong.png" mode="" style="width: 86rpx;height: 86rpx;display: block;"></image>
			<view class="">
				<view class="f34 mainColor">{{orderStatusText(orderInfo.status)}}</view>
				<!-- <view class="c51 f24">订单已提交</view> -->
			</view>
		</view>
		<view class="container_detail">
			<view class="f32">{{orderInfo.shopName || ''}}</view>
			<view class="c99 f26 flex align-center" style="margin: 26rpx 0;" @click="copyData(orderInfo.orderNo)">
				订单编号：{{orderInfo.orderNo||''}}<up-icon name="file-text" size="20"></up-icon></view>
			<view class="c99 f26">创建时间：{{orderInfo.createTime||''}}</view>
		</view>
		<view class="container_detail" v-if="orderInfo.status == 1">
			<view style="margin: auto;width: 300rpx;height: 300rpx;">
				<!-- #ifdef APP -->
				<up-qrcode :size="150" :val="orderInfo.orderNo"></up-qrcode>
				<!-- #endif -->
				<!-- #ifndef APP -->
				<up-qrcode :size="150" :val="orderInfo.orderNo" icon="/static/logo.png"></up-qrcode>
				<!-- #endif -->
			</view>
			<view class="f26 text-center margin-top" @click="copyData(orderInfo.orderNo)">
				{{orderInfo.orderNo||''}}
			</view>
		</view>





		<view class="container_detail">
			<view class="f32">预约详情</view>
			<view class="c99 f26 " style="margin: 26rpx 0;">预定人：<text class="c33">{{orderInfo.appointmentName || ''}}</text>
			</view>
			<view class="c99 f26 " style="margin: 26rpx 0;">预定手机号：<text
					class="c33">{{orderInfo.appointmentPhone || ''}}</text></view>
			<view class="c99 f26 " style="margin: 26rpx 0;">预定服务：<text class="c33">{{orderInfo.itemName || ''}}</text></view>
			<view class="c99 f26 " style="margin: 26rpx 0;">预定时间：<text
					class="c33">{{orderInfo.appointmentDate?orderInfo.appointmentDate:''}}
					{{orderInfo.startTime?orderInfo.startTime.slice(0,5):''}} ~
					{{orderInfo.endTime?orderInfo.endTime.slice(0,5):''}}</text>
			</view>
			<view class="c99 f26">预定发型师：<text class="c33">{{orderInfo.hairdresserName || ''}}</text></view>
			<view class=" flex justify-between align-center" style="margin-top: 26rpx ;" v-if="payMoney > 0">
				<view class="f26">小计：</view>
				<view class="f30">￥{{payMoney||'0'}}</view>
			</view>
		</view>
		<view class="container_detail" style="padding-bottom: 10rpx;">
			<view class="f32">订单详情</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.status == 0">
				<view class="c99">应付金额：</view>
				<view class="f30">￥{{payMoney||'0'}}</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-else>
				<view class="c99">实付金额：</view>
				<view class="f30">￥{{payMoney||'0'}}</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.couponAmount > 0">
				<view class="c99">优惠券抵扣：</view>
				<view class="f30">￥{{orderInfo.couponAmount||'0'}}</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.cardAmount > 0">
				<view class="c99">U礼卡抵扣：</view>
				<view class="f30">￥{{orderInfo.cardAmount||'0'}}</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.updateTime">
				<view class="c99">付款时间：</view>
				<view class="f30">{{orderInfo.updateTime || ''}}</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;"
				v-if="orderInfo.platform&&orderInfo.status != 0">
				<view class="c99">支付方式：</view>
				<view class="f30" v-if="orderInfo.platform == 5">零钱</view>
				<view class="f30" v-if="orderInfo.platform == 2">支付宝</view>
				<view class="f30" v-if="orderInfo.platform == 1">微信</view>
			</view>
			<view class=" f26  flex justify-between align-center" style="margin: 26rpx 0;" v-if="orderInfo.verifyTime">
				<view class="c99">核销时间：</view>
				<view class="f30">{{orderInfo.verifyTime||''}}</view>
			</view>
		</view>
		<!-- <view class="container_detail" v-if="orderInfo.status == 0">
			<view class="f26 flex justify-between align-center"
				@click="routerGo('/my/uGiftCard/uCard?choose=choose&index=1')">
				<view class="f26  c99">U礼卡：</view>
				<view class=" flex align-center">
					<view class="f26" v-if="Object.keys(cardInfo).length > 0">{{cardInfo.name}}</view>
					<view class="f26" v-else>选择U礼卡支付</view>
					<u-icon name="arrow-right" color="#000000" size="15" style="margin-left: 15rpx;"></u-icon>
				</view>
			</view>
			<view class=" f26  flex justify-between align-center margin-top" v-if="Object.keys(cardInfo).length > 0">
				<view class="c99">抵扣金额：</view>
				<view class="f30">￥{{userCardAmount||'0'}}</view>
			</view>
		</view> -->
		<view style="height: 180rpx;"></view>
		<view class="bg fixedBox" v-if="orderInfo.status == 0||orderInfo.status == 1||orderInfo.status == 2">
			<!-- 待支付 -->
			<view class="flex align-center justify-end margin-lr" v-if="orderInfo.status == 0">
				<view class="btnGray" @click="cancelOrder(orderInfo)">取消订单</view>
				<view class="btnblack" @click="openPayWay">立即支付</view>
			</view>
			<!-- 待使用 -->
			<view class="flex align-center justify-end margin-lr" v-if="orderInfo.status == 1">
				<view class="btnblack" @click="orderRefund(orderInfo)">申请退款</view>
				<!-- <view class="btnblack" @click="useOrder(orderInfo)">立即使用</view> -->
			</view>
			<!-- 已完成 -->
			<view class="flex align-center justify-end margin-lr" v-if="orderInfo.status == 2&&orderInfo.isComment == false">
				<view class="btnblack" @click="routerGo('/subpackage/orderList/evaluate?orderId='+orderId)">去评价</view>
			</view>
		</view>

		<!-- 支付弹框 -->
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
				<view class="payBtn" @click="saveOrder">立即支付</view>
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
	// 复制内容
	const copyData = (data) => {
		uni.setClipboardData({
			data: data,
			success: r => {
				uni.showToast({
					title: '复制成功'
				})
			}
		});
	};
	const userCardAmount = ref(''); //本次抵扣金额
	// 计算最终支付金额与本次抵扣金额(userCardAmount)
	const payMoney = computed(() => {
		// debugger
		let price = orderInfo.amount; // 判断是否是会员,取对应价格
		// 若用户选择U礼卡支付则直接抵消
		if (Object.keys(cardInfo).length > 0 && cardInfo.balance > price) { //礼卡金额足够抵消
			price = 0
			userCardAmount.value = orderInfo.amount
		} else if (Object.keys(cardInfo).length > 0 && cardInfo.balance < price) { //礼卡金额不足抵消,需在支付
			price = price - cardInfo.balance
			userCardAmount.value = cardInfo.balance
		}
		return price;
	});


	const openPayWay = () => {
		if (payMoney.value > 0) {
			payShow.value = true
		} else { //抵扣完了直接余额支付
			let data = {
				userId: uni.getStorageSync('userId'),
				platform: 5, //支付平台 1微信 2支付宝 3paypal 4stripe 5余额
				businessType: 1, //业务类型 1：预约服务 2：开通vip 3: 购买u礼卡
				redirectUri: '/subpackage/orderList/orderDetail?orderId=' + orderId.value,
				clientId: 'sys_h5_domain', //新项目如果只有一个端 就是这个,多个就不是，每个端不一样
				amount: payMoney.value,
				orderNo: orderInfo.orderNo,
				extensions: {
					shopId: orderInfo.shopId, //店铺id
					hairdresserId: orderInfo.hairdresserId, //发型师id
					itemId: orderInfo.itemId, //服务ida
					appointmentDate: orderInfo.appointmentDate, //所选预约日期
					timePeriodId: orderInfo.timePeriodId, //所选预约时间段
					userCouponId: orderInfo.couponId, //优惠券id
					userCardId: cardInfo.id, //礼券id
					userCardAmount: userCardAmount.value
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
			//余额支付
			proxy.$http.postJson('/app/base/local/pay', data).then(res => {
				uni.hideLoading()
				if (res.code == 0) {
					uni.showToast({
						title: "支付成功",
						icon: 'none',
						duration: 2000
					})
					setTimeout(() => {
						getOrderDetail()
					}, 2500)
					payShow.value = false
				} else {
					uni.showToast({
						title: res.msg,
						icon: 'none',
						duration: 2000
					})
				}
			})

		}
	};

	const payShow = ref(false);
	const saveOrder = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			platform: payWay.value, //支付平台 1微信 2支付宝 3paypal 4stripe 5余额
			businessType: 1, //业务类型 1：预约服务 2：开通vip 3: 购买u礼卡
			redirectUri: '/subpackage/orderList/orderDetail?orderId=' + orderId.value,
			clientId: 'sys_h5_domain', //新项目如果只有一个端 就是这个,多个就不是，每个端不一样
			amount: payMoney.value,
			orderNo: orderInfo.orderNo,
			extensions: {
				shopId: orderInfo.shopId, //店铺id
				hairdresserId: orderInfo.hairdresserId, //发型师id
				itemId: orderInfo.itemId, //服务id
				appointmentDate: orderInfo.appointmentDate, //所选预约日期
				timePeriodId: orderInfo.timePeriodId, //所选预约时间段
				couponId: orderInfo.couponId, //优惠券id
				appointmentName: orderInfo.appointmentName,
				appointmentPhone: orderInfo.appointmentPhone,
				payableAmount: orderInfo.payableAmount
			}
		}
		if (userCardAmount.value > 0) { //礼券未抵扣完所有金额
			data.extensions.userCardAmount = userCardAmount.value //本次抵扣金额
			data.extensions.userCardId = cardInfo.id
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
						title: "支付成功",
						icon: 'none',
						duration: 2000
					})
					setTimeout(() => {
						getOrderDetail()
					}, 1500)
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
							title: "支付成功",
							icon: 'none',
							duration: 2000
						})
						setTimeout(() => {
							getOrderDetail()
						}, 1500)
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
					title: "支付成功",
					icon: 'none',
					duration: 2000
				})
				setTimeout(() => {
					getOrderDetail()
				}, 1500)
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
						title: "支付成功",
						icon: 'none',
						duration: 2000
					})
					setTimeout(() => {
						getOrderDetail()
					}, 1500)
					payShow.value = false
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};


	// 取消订单
	const cancelOrder = (item) => {
		uni.showModal({
			title: "提示",
			content: "确认取消当前订单吗?",
			success: function(res) {
				if (res.confirm) {
					let data = {
						orderId: item.id
					}
					proxy.$http.get('/app/order/cancel', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: "取消成功",
								icon: "none"
							})
							setTimeout(() => {
								getOrderDetail()
							}, 1000)
						} else {
							uni.showToast({
								title: res.msg,
								icon: "none",
								duration: 2000
							})
						}
					})
				}
			}
		})
	};

	// 申请退款
	const orderRefund = (item) => {
		uni.showModal({
			title: "提示",
			content: "确认申请退款吗?",
			success: function(res) {
				if (res.confirm) {
					let data = {
						orderId: item.id
					}
					proxy.$http.postJson('/app/order/refund', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: "申请成功",
								icon: "none"
							})
							setTimeout(() => {
								getOrderDetail()
							}, 1000)
						} else {
							uni.showToast({
								title: res.msg,
								icon: "none",
								duration: 2000
							})
						}
					})
				}
			}
		})
	};

	// 立即使用预约订单
	const useOrder = (item) => {
		uni.showModal({
			title: "提示",
			content: "确认使用当前预约订单吗?",
			success: function(res) {
				if (res.confirm) {
					let data = {
						id: item.id
					}
					proxy.$http.postJson('/app/order/verify', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: "使用成功",
								icon: "none"
							})
							setTimeout(() => {
								getOrderDetail()
							}, 1000)
						} else {
							uni.showToast({
								title: res.msg,
								icon: "none",
								duration: 2000
							})
						}
					})
				}
			}
		})
	};

	const orderInfo = reactive({});
	// 获取订单详情
	const getOrderDetail = () => {
		let data = {
			id: orderId.value,
			userId: uni.getStorageSync('userId')
		}
		uni.showLoading({
			title: "加载中..."
		})
		proxy.$http.postJson('/app/order/info', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				Object.assign(orderInfo, res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const orderStatusText = (val) => {
		switch (val) {
			case 0:
				return '待支付';
			case 1:
				return '待使用';
			case 2:
				return '已完成';
			case 3:
				return '已取消';
			case 4:
				return '退款中';
			case 5:
				return '已退款';
		}
	};

	const platformTypeText = (val) => { //支付平台 1微信 2支付宝 3paypal 4stripe 5余额
		switch (val) {
			case 1:
				return '微信';
			case 2:
				return '支付宝';
			case 5:
				return '余额'
		}
	};

	const payWay = ref('');
	const isBalance = ref(false);
	const payList = reactive([])
	const isCard = ref(false);
	const selectWay = (id) => {
		payWay.value = id;
		if (id == 5) {
			isBalance.value = true
		} else {
			isBalance.value = false
		}
		console.log(payWay.value, 'payWay.value ')
	};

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

	const ucardList = reactive([]);
	// 获取可购买的U礼卡列表和已购买的列表
	const getUcardList = () => {
		let data = {
			page: 1,
			limit: 999,
		}
		proxy.$http.postJson('/app/userCard/page', data).then(res => {
			if (res.code == 0) {
				ucardList.splice(0, ucardList.length, ...res.data.records);
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const orderId = ref('');
	onLoad(option => {
		if (option.orderId) {
			orderId.value = option.orderId
			getOrderDetail()
			getUcardList()
			getWalletInfo()
		}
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

	const cardInfo = reactive({});
	onShow(() => {
		uni.$once('getCardInfo', data => {
			Object.assign(cardInfo, data)
		})
		console.log(cardInfo, "cardInfo")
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
		background-color: #F5F5F5;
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

	.fixedBox {
		position: fixed;
		bottom: 0;
		width: 100%;
		background-color: #FFFFFF;
		padding: 30rpx 0;
	}

	.c51 {
		color: #515151;
	}

	.container_detail {
		width: calc(100% - 100rpx);
		margin: auto;
		border-radius: 24rpx;
		background-color: #FFFFFF;
		padding: 30rpx 20rpx;
		margin-top: 20rpx;
	}

	.btnGray {
		background-color: #F5F5F5;
		color: #999999;
		font-size: 24rpx;
		border-radius: 8rpx;
		width: 200rpx;
		height: 80rpx;
		text-align: center;
		line-height: 80rpx;
		margin-left: 20rpx;
	}

	.btnblack {
		background-color: #000000;
		color: #FFFFFF;
		font-size: 24rpx;
		border-radius: 8rpx;
		width: 200rpx;
		height: 80rpx;
		text-align: center;
		line-height: 80rpx;
		margin-left: 20rpx;
	}
</style>