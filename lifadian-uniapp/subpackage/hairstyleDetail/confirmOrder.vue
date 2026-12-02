<template>
	<view class="">
		<view class="container_serve padding-bottom-sm">
			<view class="f28 padding-top-sm padding-left-sm padding-bottom-sm text-bold">服务项目</view>
			<view class="list_cont flex align-center justify-between">
				<image :src="serviceInfo.img?serviceInfo.img:'/static/logo.png'" mode="aspectFill"
					style="width: 160rpx;height: 160rpx;border-radius: 24rpx;"></image>
				<view class="" style="width: calc(100% - 178rpx);">
					<view class="flex align-center justify-between" style="width: 100%;">
						<view style="width: 80%;">
							<view class="text-cut" style="width: 100%;font-weight: 500;">{{serviceInfo.name || ''}}</view>
							<view class="f24 " style="margin: 8rpx 0;">服务时长{{serviceInfo.itemDuration || ''}}min</view>
						</view>
					</view>
					<view class="c99 f22 text-cut" style="width: 95%;">{{serviceInfo.description || ''}}</view>
					<view class="flex align-center justify-between" style="margin-top: 8rpx ;">
						<view class="text-bold	f32 mainColor">￥{{isVip == 1?serviceInfo.vipPrice:serviceInfo.price || ''}}</view>
						<view class="c99 f22">x 1</view>
					</view>
				</view>
			</view>
		</view>
		<view class="container_serve padding-tb-sm" @click="hairdresserShowList">
			<!-- <view class="f28 padding-top-sm padding-left-sm padding-bottom-sm text-bold">发型师</view> -->
			<view class="list_cont flex align-center justify-between" style="margin-bottom: 0;">
				<view style="width: 100%;" class="flex align-center">
					<image :src="hairdresserInfo.avatar?hairdresserInfo.avatar:'/static/logo.png'" mode="aspectFill"
						style="width: 80rpx;height: 80rpx;border-radius: 50%;"></image>
					<view class="text-cut margin-left-sm" style="width: 70%;font-weight: 500;">
						{{hairdresserInfo.name || '请选择发型师'}}
					</view>
				</view>
				<u-icon name="arrow-right" color="#000000" size="15"></u-icon>
			</view>
		</view>

		<view class="container_serve" style="padding: 20rpx 0;">
			<view class=" flex align-center justify-between " style="padding: 25rpx 0;" @click="showYyDate">
				<view class="f28 margin-left text-bold">预约日期</view>
				<view class=" flex align-center">
					<view class="f26" v-if="appointmentDate">{{appointmentDate}}
					</view>
					<view class="f26" v-else>请选择预约日期</view>
					<u-icon name="arrow-right" color="#000000" size="15" style="margin-right: 30rpx;margin-left: 15rpx;"></u-icon>
				</view>
			</view>
			<view class="flex align-center justify-between " style="padding: 25rpx 0;" @click="showYyTime">
				<view class="f28 margin-left text-bold">预约时间</view>
				<view class=" flex align-center">
					<view class="f26" v-if="Object.keys(timeInfo).length > 0">{{timeInfo.startTime.slice(0,5)}} ~
						{{timeInfo.endTime.slice(0,5)}}
					</view>
					<view class="f26" v-else>请选择预约时间</view>
					<u-icon name="arrow-right" color="#000000" size="15" style="margin-right: 30rpx;margin-left: 15rpx;"></u-icon>
				</view>
			</view>
			<view class=" flex align-center justify-between " style="padding: 25rpx 0;">
				<view class="f28 margin-left text-bold">预约人</view>
				<view style="width: 60%;margin-right: 30rpx;">
					<input type="text" v-model="appointmentName" placeholder="请填写预约人姓名"
						style="text-align: right;width: 100%;font-size: 26rpx;" placeholder-style="color:#101010;" />
				</view>
			</view>
			<view class=" flex align-center justify-between " style="padding: 25rpx 0;">
				<view class="f28 margin-left text-bold">预约手机号</view>
				<view style="width: 60%;margin-right: 30rpx;">
					<input type="number" placeholder="请填写预约手机号" maxlength="11" v-model="appointmentPhone"
						style="text-align: right;font-size: 26rpx;width: 100%;" placeholder-style="color:#101010;" />
				</view>
			</view>
			<view class=" flex align-center justify-between " style="padding: 25rpx 0;">
				<view class="f28 margin-left text-bold">优惠券</view>
				<view class="flex align-center"
					@click="routerGo(`/my/ticket/myTicket?price=`+(isVip == 1?serviceInfo.vipPrice:serviceInfo.price) +'&couponId='+discountId)">
					<view class="f26 c99" v-if="CouponNumber == 0">暂无优惠券可用</view>
					<view class="f26 CF33" v-if="CouponNumber > 0&&discountAmount==0">你有{{CouponNumber}}张优惠券</view>
					<view class="f26 CF33" v-else-if="discountAmount>0">-{{discountAmount}}元</view>
					<u-icon name="arrow-right" color="#000000" size="15" style="margin-right: 30rpx;margin-left: 15rpx;"></u-icon>
				</view>
			</view>
			<view class=" flex align-center justify-between " style="padding: 25rpx 0;" v-if="ucardList.length > 0"
				@click="routerGo('/my/uGiftCard/uCard?choose=choose&index=1&cardId='+cardInfo.id)">
				<view class="f28 margin-left text-bold">U礼卡</view>
				<view class=" flex align-center">
					<view class="f26" v-if="Object.keys(cardInfo).length > 0">{{cardInfo.name}}</view>
					<view class="f26" v-else>选择U礼卡支付</view>
					<u-icon name="arrow-right" color="#000000" size="15" style="margin-right: 30rpx;margin-left: 15rpx;"></u-icon>
				</view>
			</view>
			<view class=" flex align-center justify-between " style="padding: 25rpx 0;"
				v-if="Object.keys(cardInfo).length > 0" @click="routerGo('/my/uGiftCard/uCard?choose=choose&index=1')">
				<view class="f28 margin-left text-bold">余额</view>
				<view class=" flex align-center margin-right">
					<view class="f26">￥{{cardInfo.balance}}</view>
				</view>
			</view>
		</view>

		<view style="height: 150rpx;"></view>
		<view class="bg fixedBox">
			<view class="f26 margin-left">合计：<text class="f26 text-bold mainColor">￥</text><text
					class="f40 text-bold mainColor">{{payMoney || '0'}}</text></view>
			<view class="yuyueBtn" @click="openPayWay">确认预约</view>
		</view>

		<!-- 预约时间组件 -->
		<up-popup :show="timeListShow" @close="timeListShow = false" :closeable="true" round="12">
			<view>
				<view class="text-center text-bold padding-top-xl padding-bottom-sm">请选择预约时间</view>
				<view class="flex align-center flex-wrap padding">
					<view class="time_box" v-for="item,index in timePeriodList" :key="index"
						:class="item.isSelTime == false?'time_':'time_aic'" @click="chooseItemTime(item)">
						<view class="">{{item.startTime.slice(0,5)}}</view>
						<view class="">|</view>
						<view class="">{{item.endTime.slice(0,5)}}</view>
					</view>
				</view>
			</view>
		</up-popup>
		<!-- 预约日期组件 -->
		<up-calendar :show="dateShow" @confirm="confirmDate" @close="dateShow = false"></up-calendar>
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
		<!-- 获取当前服务的所有理发师列表 -->
		<up-popup :show="hairdresserShow" @close="hairdresserShow = false" :closeOnClickOverlay="true" round="12"
			:closeable="true">
			<view class="activity_bm  padding">
				<view class="f30 text-bold margin-bottom-lg">选择理发师</view>
				<up-search placeholder="输入发型师名称搜索" v-model="hairdresserName" @search="hairdresserSearch"
					@change="hairdresserChange" :clearabled="false" :showAction="false"></up-search>
				<scroll-view scroll-y="true" class="scroll-Y" @scrolltolower="scrolltolowerPage" v-if="hairList.length > 0">
					<view class="list_cont flex align-center justify-between" style="padding: 15rpx 0;"
						v-for="item,index in hairList" :key="index"
						@click="routerGoRe('/subpackage/hairstyleDetail/index?id='+item.id)">
						<view style="width: 100%;" class="flex align-center">
							<image :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"
								style="width: 80rpx;height: 80rpx;border-radius: 50%;"></image>
							<view class="text-cut margin-left-sm" style="width: 70%;font-weight: 500;">{{item.name}}</view>
						</view>
						<view class="">
							<image src="/my/static/weixuanzhongyuanquan (2).png" mode="" @click.stop="changeHairInfo(item)"
								style="width: 38rpx;height: 38rpx;border-radius: 50%;" v-if="item.isSel == false"></image>
							<image src="/my/static/choose (1).png" mode="" v-else @click.stop="changeHairInfo(item)"
								style="width: 38rpx;height: 38rpx;border-radius: 50%;"></image>
						</view>
					</view>
				</scroll-view>
				<up-loadmore :status="status" v-if="hairList.length>0" />
				<empty v-if="hairList.length==0" contont="暂无更多理发师"></empty>
				<view class="payBtn" @click="hairdresserClose">确认</view>
			</view>
		</up-popup>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance,
		computed,
		watchEffect
	} from 'vue';
	import {
		onReady,
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import index from '../../uni_modules/uview-plus';
	const {
		proxy
	} = getCurrentInstance();

	const appointmentName = ref(''); // 预约姓名
	const appointmentPhone = ref(''); // 预约手机号


	const userCardAmount = ref(''); //本次抵扣金额
	const payMoney = computed(() => {
		// 1. 基础价格
		const basePrice = isVip.value == 1 ? serviceInfo.vipPrice : serviceInfo.price;
		// 2. 确定优惠券实际抵扣金额
		// 优惠券不能超过商品价格
		const actualDiscount = Math.min(basePrice, discountAmount.value > 0 ? discountAmount.value : 0);

		// 3. 计算扣除优惠券后，剩余需要支付（或由卡抵扣）的金额
		let remainingPrice = basePrice - actualDiscount;

		// 4. 确定礼卡实际抵扣金额
		let actualCardDeduction = 0;
		if (Object.keys(cardInfo).length > 0 && cardInfo.balance > 0) {
			// 礼卡抵扣金额 = min(卡余额, 剩余需支付金额)
			// 确保：卡 + 券 <= 原价
			actualCardDeduction = Math.min(cardInfo.balance, remainingPrice);
		}

		// 5. 本次卡用了多少
		userCardAmount.value = actualCardDeduction;

		// 6. 最终支付金额
		// 最终支付 = 剩余需支付 - 卡实际抵扣
		const finalPrice = remainingPrice - actualCardDeduction;

		return Math.max(0, finalPrice);
	});

	// 计算最终支付金额与本次抵扣金额(userCardAmount)
	// const payMoney = computed(() => {
	// 	let price = isVip.value == 1 ? serviceInfo.vipPrice : serviceInfo.price; // 判断是否是会员,取对应价格
	// 	// 若用户选择U礼卡支付则直接抵消
	// 	if (Object.keys(cardInfo).length > 0 && cardInfo.balance > price) { //礼卡金额足够抵消
	// 		price = 0
	// 		userCardAmount.value = isVip.value == 1 ? serviceInfo.vipPrice : serviceInfo.price
	// 	} else if (Object.keys(cardInfo).length > 0 && cardInfo.balance < price) { //礼卡金额不足抵消,需在支付
	// 		price = price - cardInfo.balance
	// 		userCardAmount.value = cardInfo.balance
	// 	}
	// 	return price;
	// });

	const timeListShow = ref(false);

	const openPayWay = () => {
		if (!appointmentDate.value) {
			uni.showToast({
				title: '请选择预约日期',
				icon: 'none'
			})
			return
		}
		if (Object.keys(timeInfo).length == 0 && !timeInfo.id) {
			uni.showToast({
				title: '请选择预约时间',
				icon: 'none'
			})
			return
		}
		if (!appointmentName.value) {
			uni.showToast({
				title: '请填写预约人姓名',
				icon: 'none'
			})
			return
		}
		if (!appointmentPhone.value) {
			uni.showToast({
				title: '请填写预约手机号',
				icon: 'none'
			})
			return
		}
		if (payMoney.value > 0) {
			payShow.value = true
		} else { //抵扣完了直接余额支付
			let data = {
				userId: uni.getStorageSync('userId'),
				platform: 5, //支付平台 1微信 2支付宝 3paypal 4stripe 5余额
				businessType: 1, //业务类型 1：预约服务 2：开通vip 3: 购买u礼卡
				redirectUri: '/subpackage/orderList/orderList',
				clientId: 'sys_h5_domain', //新项目如果只有一个端 就是这个,多个就不是，每个端不一样
				amount: payMoney.value,
				extensions: {
					shopId: shopId.value, //店铺id
					hairdresserId: hairdresserInfo.id, //发型师id
					itemId: serviceId.value, //服务id
					appointmentDate: appointmentDate.value, //所选预约日期
					timePeriodId: timeInfo.id, //所选预约时间段
					userCouponId: discountId.value, //优惠券id
					userCardId: cardInfo.id, //礼券id
					userCardAmount: userCardAmount.value,
					appointmentName: appointmentName.value,
					appointmentPhone: appointmentPhone.value,
					payableAmount: isVip.value == 1 ? serviceInfo.vipPrice : serviceInfo.price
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
			console.log(data, "dddddddddd")
			proxy.$http.postJson('/app/base/local/pay', data).then(res => {
				uni.hideLoading()
				if (res.code == 0) {
					uni.showToast({
						title: "预约成功",
						icon: 'none',
						duration: 2000
					})
					setTimeout(() => {
						uni.redirectTo({
							url: '/subpackage/orderList/orderList'
						})
					}, 1000)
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
			redirectUri: '/subpackage/orderList/orderList',
			clientId: 'sys_h5_domain', //新项目如果只有一个端 就是这个,多个就不是，每个端不一样
			amount: payMoney.value,
			extensions: {
				shopId: shopId.value, //店铺id
				hairdresserId: hairdresserInfo.id, //发型师id
				itemId: serviceId.value, //服务id
				appointmentDate: appointmentDate.value, //所选预约日期
				timePeriodId: timeInfo.id, //所选预约时间段
				userCouponId: discountId.value, //优惠券id
				appointmentName: appointmentName.value,
				appointmentPhone: appointmentPhone.value,
				payableAmount: isVip.value == 1 ? serviceInfo.vipPrice : serviceInfo.price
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
						title: "预约成功",
						icon: 'none',
						duration: 2000
					})
					setTimeout(() => {
						uni.redirectTo({
							url: '/subpackage/orderList/orderList'
						})
					}, 1000)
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
							title: "预约成功",
							icon: 'none',
							duration: 2000
						})
						setTimeout(() => {
							uni.redirectTo({
								url: '/subpackage/orderList/orderList'
							})
						}, 1000)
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
				console.log(red, data, "redred")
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
					title: "预约成功",
					icon: 'none',
					duration: 2000
				})
				setTimeout(() => {
					uni.redirectTo({
						url: '/subpackage/orderList/orderList'
					})
				}, 1000)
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
						title: "预约成功",
						icon: 'none',
						duration: 2000
					})
					setTimeout(() => {
						uni.redirectTo({
							url: '/subpackage/orderList/orderList'
						})
					}, 1000)
					payShow.value = false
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

	// 优惠券数量
	const CouponNumber = ref(0);
	// 优惠券ID
	const discountId = ref('');
	// 优惠券金额
	const discountAmount = ref(0);
	// 获取用户优惠券列表
	const getCouponList = () => {
		let data = {
			page: 1,
			limit: 999,
			status: 0,
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.postJson('/app/userCoupon/page', data).then(res => {
			if (res.code == 0) {
				CouponNumber.value = res.data.total
				console.log(CouponNumber.value, res.data.total, "	CouponNumber.value ")
			} else {
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};

	const timeInfo = reactive({});
	// 选择预约时间
	const chooseItemTime = (item) => {
		if (item.isSelTime == false) {
			uni.showToast({
				title: '该时间段已过期,请重新选择',
				icon: 'none'
			})
		} else {
			Object.assign(timeInfo, item)
			timeListShow.value = false
		}
	};

	const serviceInfo = reactive({});
	// 获取服务项目详情
	const getServiceInfo = () => {
		let data = {
			id: serviceId.value
		}
		proxy.$http.postJson('/app/serviceItem/info', data).then(res => {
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

	const hairdresserInfo = reactive({}); //发型师详细信息
	// 获取发型师详细信息
	const getHairInfo = (hairdresserId) => {
		let data = {
			id: hairdresserId
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/hairdresser/info', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				Object.assign(hairdresserInfo, res.data)
				getStoreInfo()
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const timePeriodList = reactive([]); //当前发型师所有预约时间区间
	// 获取当前时间
	const now = new Date();
	const currentHour = now.getHours();
	const currentMinute = now.getMinutes();
	// 获取发型师预约时间
	const getTime = (appointmentDate) => {
		proxy.$http.postJson('/app/appointment/timePeriod', {
			hairdresserId: hairdresserInfo.id,
			appointmentDate: appointmentDate
		}).then(res => {
			if (res.code == 0) {
				let currentDate = formatDate(new Date());
				let isSelTime = false;

				// 判断已预约数组不可选择
				timePeriodList.splice(0, timePeriodList.length, ...res.data.timePeriodList)
				// 遍历时间段数组，判断当前时间之后的时间是可以预约的
				// 获取当前时间（时、分）
				const now = new Date();
				const currentHour = now.getHours();
				const currentMinute = now.getMinutes();
				const currentTotalMinutes = currentHour * 60 + currentMinute;
				// 遍历并判断是否可预约
				let timePeriodIdList = new Set(res.data.appointmentList.map(item => item.timePeriodId));
				timePeriodList.forEach(period => {
					const [startHour, startMinute] = period.startTime.split(':').map(Number);
					const startTotalMinutes = startHour * 60 + startMinute;
					let isFutureTime = null;
					let isNotBooked = null;
					if (currentDate == appointmentDate) {
						// 判断：开始时间是否在当前时间之后，且该时间段 ID 不在已预约列表中
						isFutureTime = startTotalMinutes > currentTotalMinutes;
						isNotBooked = !timePeriodIdList.has(period.id);
					}
					// 两个条件都满足才可预约
					period.isSelTime = isFutureTime && isNotBooked;
				});

				console.log(timePeriodList, "timePeriodList")

			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	// 格式化函数：将 Date 对象转为 YYYY-MM-DD
	const formatDate = (date) => {
		const year = date.getFullYear();
		// getMonth() 返回 0-11，所以需要 +1，并补零
		const month = String(date.getMonth() + 1).padStart(2, '0');
		// getDate() 返回日期，补零
		const day = String(date.getDate()).padStart(2, '0');

		return `${year}-${month}-${day}`;
	};

	const hairList = reactive([]);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const hairdresserName = ref(''); //搜索发型师名称
	// 获取当前服务类型的所有发型师
	const getHairList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			itemId: serviceId.value,
			name: hairdresserName.value
		}
		proxy.$http.postJson('/app/hairdresser/pageByItem', data).then(res => {
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					hairList.splice(0, hairList.length, ...res.data.records);
				} else {
					hairList.push(...res.data.records);
				}
				let isSel = false;
				hairList.map(item => {
					if (item.id == hairdresserId.value) {
						item.isSel = true
					} else {
						item.isSel = false
					}
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	const hairdresserSearch = (e) => {
		hairdresserName.value = e
		page.value = 1
		getHairList()
	};

	const hairdresserChange = (e) => {
		if (e.length == 0) {
			hairdresserName.value = ''
			page.value = 1
			getHairList()
		}
	};

	const hairdresserClear = (e) => {
		hairdresserName.value = ''
		page.value = 1
		getHairList()
	};

	// 发型师弹框触底加载数据
	const scrolltolowerPage = () => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getHairList()
		}
	};

	const hairdresserClose = () => {
		hairdresserShow.value = false
	};

	const hairdresserShowList = () => {
		// routerGo('/pages/index/serviceHairList?serviceId=' + serviceId.value + '&shopId=' + shopId.value)
		hairdresserShow.value = true
		getHairList()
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

	const hairdresserShow = ref(false);
	const changeHairInfo = (item) => { //切换发型师
		Object.assign(hairdresserInfo, item)
		console.log(hairdresserInfo, "hairdresserInfohairdresserInfo")
		hairdresserId.value = item.id
		item.isSel = true
		getHairInfo(item.id)
	};


	const appointmentDate = ref('');
	const dateShow = ref(false);
	const confirmDate = (e) => {
		Object.keys(timeInfo).forEach(keys => {
			delete timeInfo[keys]
		})
		appointmentDate.value = e[0]
		dateShow.value = false
		getTime(appointmentDate.value)
		console.log(e, "eeeeeeeee")
	};

	const routerGo = (url) => {
		uni.navigateTo({
			url
		})
	};

	const routerGoRe = (url) => {
		uni.redirectTo({
			url
		})
	};
	const showYyDate = () => {
		if (Object.keys(hairdresserInfo).length == 0) {
			uni.showToast({
				title: '请先选择发型师',
				icon: 'none'
			})
			return
		}
		dateShow.value = true
	}
	const showYyTime = () => {
		if (!appointmentDate.value) {
			uni.showToast({
				title: '请先选择预约日期',
				icon: 'none'
			})
			return
		}
		timeListShow.value = true
	};

	const showDate = ref(false); //日期显示隐藏
	const valueDate = ref(''); //日期绑定值

	const serviceId = ref(''); //服务id
	const shopId = ref(''); //店铺id
	const hairdresserId = ref(''); //发型师id

	const isVip = ref('');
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
			getHairInfo(hairdresserId.value)
		}
		isVip.value = uni.getStorageSync('isVip'); //0不是 1是
		getCouponList()
		getWalletInfo()
		getUcardList()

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
		uni.$once('getDiscountId', data => {
			discountId.value = data.discountId
			discountAmount.value = data.price
		})
		uni.$once('getCardInfo', data => {
			if (data && data != null) {
				Object.assign(cardInfo, data)
			} else {
				Object.keys(cardInfo).forEach(keys => {
					delete cardInfo[keys]
				})
			}
		})
		console.log(cardInfo, "cardInfo")
	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>

<style lang="scss">
	page {
		background-color: #F7F7F7;
	}

	.scroll-Y {
		height: 500rpx;
		margin-top: 15rpx;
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

	.time_aic {
		width: calc((100% - 62rpx)/5);
		padding: 10rpx 0;
		// background-color: #ff3056;
		border: solid 1rpx #FF224C;
		border-radius: 24rpx;
		color: #FF224C;
		margin-right: 10rpx;
		margin-bottom: 15rpx;
		font-size: 26rpx;
		text-align: center;
	}

	.time_ {
		width: calc((100% - 54rpx)/5);
		padding: 10rpx 0;
		background-color: #F7F7F7;
		border-radius: 24rpx;
		color: #333333;
		margin-right: 10rpx;
		margin-bottom: 15rpx;
		font-size: 26rpx;
		text-align: center;
	}

	.time_box:nth-child(5n) {
		margin-right: 0 !important;
	}


	.yuyueBtn {
		background-color: #0B0301;
		padding: 0 50rpx;
		color: #FFFFFF;
		margin-right: 30rpx;
		height: 80rpx;
		line-height: 80rpx;
		border-radius: 16rpx;
		margin-top: 5rpx;
		font-size: 28rpx;
	}

	.fixedBox {
		position: fixed;
		bottom: 0;
		width: 100%;
		height: 120rpx;
		display: flex;
		justify-content: space-between;
		align-items: center;
		background-color: #FFFFFF;
	}

	.container_serve {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 60rpx);
		margin: auto;
		margin-top: 20rpx;
	}

	.list_cont {
		padding: 0 30rpx;
		margin-bottom: 20rpx;

		image {
			display: block;
		}
	}
</style>