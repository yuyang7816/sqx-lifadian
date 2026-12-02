<template>
	<view class="login flex align-center justify-center">

		<!-- #ifdef MP-WEIXIN -->
		<view class="wrapper" style="top: 15%;">
			<view class="logo flex align-center justify-center">
				<image src="/static/logo.png" mode=""></image>
			</view>
			<!-- <image style="width: 393rpx;height: 106rpx;margin-top: 280rpx;border-radius:20rpx"
				src="https://mydz.xianmxkj.com/travel/mylogin.png" mode="widthFix"></image> -->
			<view style="font-size: 28rpx;margin-top: 30rpx;" v-html="title"></view>
			<view style="width: calc(100% - 60rpx);margin:60rpx auto;">
				<button v-show="weixinPhone" style="background: #E3193F;color: #FFFFFF;" class="bottom"
					open-type="getPhoneNumber" @getphonenumber="getPhoneNumber">
					授权手机号
				</button>
				<button v-show="!weixinPhone" style="background: #E3193F;color: #FFFFFF;" class='bottom'
					bindtap="getUserProfile" @tap="wxGetUserInfo">
					授权登录
				</button>
			</view>
			<view class="content f28">
				<view>申请获取以下权限</view>
				<text>获得你的公开信息(昵称，头像、地区等)</text>
			</view>
			<!-- 协议 -->
			<view class="loginXy flex align-center justify-center">
				<view class="loginXy-box flex align-center justify-center">
					<up-checkbox activeColor="#E3193F" shape="circle" label="" name="agree" usedAlone v-model:checked="check">
					</up-checkbox>
					<view @click="check = !check" class="flex align-center">
						同意
						<text
							@click.stop.prevent="goNav('/package/setting/allNeedShowYx?type=biz_user_service_contract')">《用户协议》</text>
						及
						<text @click.stop.prevent="goNav('/package/setting/allNeedShowYx?type=biz_user_privacy')">《隐私政策》</text>
					</view>
				</view>
			</view>
		</view>
		<!-- #endif -->

		<!-- #ifndef MP-WEIXIN -->
		<view class="logo flex align-center justify-center">
			<image src="/static/logo.png" mode=""></image>
		</view>
		<view class="loginTitle flex align-center">
			<view @click="setTabs(0)" class="loginTitle-i" :class="current==0?'active':''">
				密码登录
			</view>
			<up-line direction="col" margin="0 20rpx" color="#D6D6D6" length="26rpx"></up-line>
			<view @click="setTabs(1)" class="loginTitle-i" :class="current==1?'active':''">
				验证码登录
			</view>
		</view>
		<view class="" v-if="current==1"
			style="text-align: left;width: calc(100% - 60rpx);margin:0 auto;font-size: 28rpx;color: #999999;margin-top: 20rpx;">
			未注册的手机号将自动创建账号
		</view>
		<view class="loginInp">
			<view class="cu-form-group">
				<view class="title ">手机号</view>
				<up-input v-model="phone" border="none" placeholder="请输入手机号" placeholder-class="input-placeholder"></up-input>
			</view>
		</view>
		<view v-if="current == 0" class="loginInp flex align-center justify-center">
			<view class="cu-form-group">
				<view class="title ">密码</view>
				<up-input v-model="password" border="none" type="password" placeholder="请输入账号密码"
					placeholder-class="input-placeholder"></up-input>
			</view>
		</view>
		<view v-if="current == 1" class="loginInp flex align-center justify-center">
			<view class="cu-form-group">
				<view class="title ">验证码</view>
				<view class="flex align-center justify-between flex-sub">
					<up-input v-model="code" maxlength="20" border="none" type="number" placeholder="请输入验证码"
						placeholder-class="input-placeholder"></up-input>
					<view @click="getCode()" :class="timer?'activeCode':''" class="send-msg">
						{{text}}
					</view>
				</view>
			</view>
		</view>

		<view class="loginNo flex align-center justify-center">
			<view @click="goNav('/pages/public/register')" class="loginNo-box margin-left">
				没有账号?<text style="color: #E3193F;">立即注册</text>
			</view>
			<view @click="goNav('/pages/public/resetPwd')" class="loginNo-box flex align-center justify-end margin-right">
				忘记密码?
			</view>
		</view>
		<view class="loginBtn flex align-center justify-center">
			<view @click="login()" class="loginBtn-box flex align-center justify-center">
				登录
			</view>
		</view>
		<!-- 协议 -->
		<view class="loginXy flex align-center justify-center">
			<view class="loginXy-box flex align-center justify-center">
				<up-checkbox activeColor="#E3193F" shape="circle" label="" name="agree" usedAlone v-model:checked="check">
				</up-checkbox>
				<view @click="check = !check" class="flex align-center">
					同意
					<text
						@click.stop.prevent="goNav('/package/setting/allNeedShowYx?type=biz_user_service_contract')">《用户协议》</text>
					及
					<text @click.stop.prevent="goNav('/package/setting/allNeedShowYx?type=biz_user_privacy')">《隐私政策》</text>
				</view>
			</view>
		</view>
		<!-- #endif -->

	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance,
		reactive
	} from 'vue';
	const {
		proxy
	} = getCurrentInstance();
	//登录类型
	const current = ref(0);
	//手机号
	const phone = ref('');
	//密码
	const password = ref('');
	//是否选择协议
	const check = ref(false);
	//验证码
	const code = ref('');
	//倒计时
	const countDown = ref(60);
	//倒计时定时器
	const timer = ref(null);
	const text = ref('获取验证码')
	//切换登录方式
	const setTabs = (index) => {
		current.value = index;
		//如果有定时器，清除定时器
		if (timer.value) {
			clearInterval(timer.value)
			timer.value = null;
			countDown.value = 60;
			text.value = '获取验证码'
		}
		password.value = ''
	}
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	}
	//获取验证码
	const getCode = () => {
		if (timer.value) {
			return
		}
		if (phone.value == '') {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		let data = {
			phone: phone.value,
			bizCode: 'common'
		}
		proxy.$http.postJson(`/app/base/verifyCode/sendPhoneCode`, data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '验证码已发送',
					icon: 'none'
				})
				timer.value = setInterval(() => {
					countDown.value--;
					if (countDown.value == 0) {
						clearInterval(timer.value)
						timer.value = null;
						countDown.value = 60;
						text.value = '获取验证码'
					} else {
						text.value = countDown.value + 's后重新获取'
					}
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})

	}
	//登录
	const validatePhone = (phone) => {
		// 中国手机号码正则表达式
		const regex = /^1[3-9]\d{9}$/;
		return regex.test(phone);
	};
	const login = () => {
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			});
			return
		};

		if (!validatePhone(phone.value)) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			});
			return
		};
		//密码登录
		if (current.value == 0) {
			if (!password.value) {
				uni.showToast({
					title: '请输入密码',
					icon: 'none'
				});
				return
			}
		}
		//验证码登录
		if (current.value == 1) {
			if (!code.value) {
				uni.showToast({
					title: '请输入验证码',
					icon: 'none'
				});
				return
			}
		}
		if (!check.value) {
			uni.showToast({
				title: '请阅读并同意《用户服务协议》与《隐私权政策》',
				icon: 'none'
			});
			return
		};
		if (current.value == 0) {
			passwordLogin();
		} else { //验证码登录
			codeLogin();
		}

	};
	//验证码登录
	const codeLogin = () => {
		let data = {
			phoneNo: phone.value,
			verifyCode: code.value,
			// openId: uni.getStorageSync('openId') ? uni.getStorageSync('openId') : '',
			// inviterCode: uni.getStorageSync('inviterCode') ? uni.getStorageSync('inviterCode') : ''
		}
		proxy.$http.postJson('/app/base/auth/phoneCodeLogin', data).then(res => {
			if (res.code == 0) {
				uni.setStorageSync('token', res.data.token);
				uni.setStorageSync('userId', res.data.user.userId);
				uni.setStorageSync('phone', res.data.user.phone);
				uni.setStorageSync('userName', res.data.user.userName);
				uni.setStorageSync('invitationCode', res.data.user.invitationCode);
				uni.setStorageSync('avatar', res.data.user.avatar);
				uni.showToast({
					title: '登录成功'
				})
				setTimeout(() => {
					uni.navigateBack()
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//密码登录
	const passwordLogin = () => {
		let data = {
			password: password.value,
			phoneNo: phone.value
			// openId: uni.getStorageSync('openId')
		}
		proxy.$http.postJson('/app/base/auth/phonePasswordLogin', data).then(res => {
			if (res.code == 0) {
				// return
				uni.setStorageSync('token', res.data.token);
				uni.setStorageSync('userId', res.data.user.userId);
				uni.setStorageSync('phone', res.data.user.phone);
				uni.setStorageSync('userName', res.data.user.userName);
				uni.setStorageSync('invitationCode', res.data.user.invitationCode);
				uni.setStorageSync('avatar', res.data.user.avatar);
				uni.showToast({
					title: '登录成功'
				})
				setTimeout(() => {
					uni.switchTab({
						url: '/pages/my/my'
					})
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		});
	}



	// 小程序登陆开始
	const weixinPhone = ref(false); //是否获取到微信绑定手机号
	const sessionkey = ref('');
	const sendDataList = reactive({});
	const phoneNum = ref(false);
	// const phone = ref('');
	const wxGetUserInfo = (e) => {
		if (!check.value) {
			uni.showToast({
				title: '请阅读并同意《用户服务协议》与《隐私政策》',
				icon: 'none'
			})
			return
		}
		wx.getUserProfile({
			desc: '业务需要',
			success: infoRes => {
				console.log("infoRes.encryptedData__________:" + JSON.stringify(infoRes.userInfo))
				let nickName = infoRes.userInfo.nickName; //昵称
				let avatarUrl = infoRes.userInfo.avatarUrl; //头像
				let sex = infoRes.userInfo.gender; //头像
				try {
					uni.showLoading({
						title: '正在登录中...'
					})
					loginWx(nickName, avatarUrl, sex);
				} catch (e) {}
			}
		})
	}
	//登录
	const flag = ref('');
	const loginWx = (nickName, avatarUrl, sex) => {
		// 1.wx获取登录用户code
		uni.login({
			provider: 'weixin',
			success: function(loginRes) {
				console.log(loginRes, '************')
				let data = {
					code: loginRes.code,
				}
				proxy.$http.get('/app/base/auth/wxLogin', data).then(res => {
					if (res.code == 0) {
						uni.hideLoading()
						uni.setStorageSync('openId', res.data.openid)
						uni.setStorageSync('unionId', res.data.unionid)
						sessionkey.value = res.data.sessionKey;

						let inviterCode = '';
						if (uni.getStorageSync('inviterCode')) {
							inviterCode = uni.getStorageSync('inviterCode')
						}
						let sendData = {
							openId: uni.getStorageSync('openId'),
							unionId: uni.getStorageSync('unionId'),
							userName: nickName,
							avatar: avatarUrl,
							sex: sex, //性别
							inviterCode: inviterCode, //别人登录进来携带你的邀请码
						};
						Object.assign(sendDataList, sendData);
						flag.value = res.data.bindPhone;
						// 第一次登录获取手机号
						console.log(phoneNum.value)
						if (flag.value == false) {
							weixinPhone.value = true;
						} else {
							phone.value = res.data.userEntity.phone
							getWeixinInfo(sendData);
						}
					} else {
						uni.showToast({
							icon: 'none',
							title: res.msg,
							duration: 2000
						});
						console.log(res, '失败')
					}
				})

			}
		});
	};
	//小程序微信登录后获取手机号
	const getPhoneNumber = (e) => {
		if (e.detail.errMsg == 'getPhoneNumber:fail user deny') {
			console.log('用户拒绝提供手机号');
		} else {
			console.log('用户同意提供手机号');
			console.log(e)
			setPhoneByInsert(e.detail.encryptedData, e.detail.code, e.detail.iv);
		}
	};
	//小程序微信登录后获取手机号
	const setPhoneByInsert = (encryptedData, code, iv) => {
		let data = {
			// decryptData: encryptedData,
			// key: sessionkey.value,
			// iv: iv
			code: code,
			openId: uni.getStorageSync('openId')
		};

		proxy.$http.getT('/app/base/auth/getWxUserPhoneNumber', data).then(res => {
			if (res.code == 0) {
				phone.value = res.data.phoneNumber;
				getWeixinInfo(sendDataList);
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				});
			}
		})
	};
	//获取个人信息
	const getWeixinInfo = (sendData) => {
		uni.showLoading({
			title: '登录中...'
		});
		let postData = {
			openId: sendData.openId, //小程序openId
			// unionId: sendData.unionId, //unionId
			userName: sendData.userName, //微信名称
			avatar: sendData.avatar, //头像
			phone: phone.value,
			platform: '小程序',
			superiorInvitationCode: sendData.inviterCode //邀请人邀请码
		};
		proxy.$http.postJson('/app/base/auth/wxJsRegister', postData).then(res => {
			uni.hideLoading();
			if (res.code == 0) {
				uni.setStorageSync('openId', res.data.user.openId)
				uni.setStorageSync('token', res.data.token);
				uni.setStorageSync('userId', res.data.user.userId);
				uni.setStorageSync('phone', res.data.user.phone);
				uni.setStorageSync('userName', res.data.user.userName);
				uni.setStorageSync('myInvitationCode', res.data.user.invitationCode);
				uni.setStorageSync('avatar', res.data.user.avatar ? res.data.user.avatar : '/static/logo.png');
				uni.showToast({
					title: '登录成功'
				})
				setTimeout(() => {
					uni.switchTab({
						url: '/pages/my/my'
					})
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	// 小程序登录结束
</script>

<style lang="scss">
	page {
		background-color: #ffffff;

	}

	.wrapper {
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		z-index: 9;
		padding-bottom: 20px;
		text-align: center;
	}

	.cu-form-group {
		background: #FFFFFF;
		padding: 0px 30rpx;
		height: 90rpx;
		display: flex;
		align-items: center;
		margin-bottom: 20px;
		// border-radius: 30px;
		border-bottom: 0.5px solid #dadbde;
		width: calc(100% - 120rpx);
		margin: auto;

		.title {
			padding-right: 15px;
			font-size: 28rpx;
			font-family: Source Han Sans CN;
			font-weight: 400;

		}

		.send-msg {
			padding: 0 20rpx;
			border-radius: 30px;
			background: #E3193F;
			color: #fff;
			height: 30px;
			font-size: 14px;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}

	.logo {
		width: 100%;
		margin: 100rpx 0;

		image {
			width: 150rpx;
			height: 150rpx;
			border-radius: 50%;
		}
	}

	.activeCode {
		background-color: #999999 !important;
	}

	.login {
		width: 100%;
		height: 100vh;
		flex-direction: column;
	}

	.loginTitle {
		width: calc(100% - 60rpx);
		padding: 0 30rpx;

		.loginTitle-i {
			color: #999999;
			font-size: 32rpx;
		}
	}

	.active {
		color: #333333 !important;
		font-weight: bold;
	}

	.loginInp {
		width: 100%;
		height: auto;
		margin-top: 70rpx;

		.loginInp-box {
			width: 686rpx;
		}

		.loginInpCode {
			background-color: #E3193F;
			color: #ffffff;
			padding: 8rpx 20rpx;
			border-radius: 24rpx;
			font-size: 24rpx;

		}
	}

	.loginNo {
		width: 100%;
		height: auto;
		margin-top: 26rpx;

		.loginNo-box {
			width: 686rpx;
			color: #999999;
			font-size: 26rpx;
		}
	}

	.loginBtn {
		width: 100%;
		height: auto;
		margin-top: 200rpx;

		.loginBtn-box {
			width: 646rpx;
			height: 92rpx;
			background-color: #E3193F;
			border-radius: 46rpx;
			color: #FFFFFF;
			font-size: 30rpx;
			font-weight: bold;
		}
	}

	.loginXy {
		width: 100%;
		margin-top: 26rpx;

		.loginXy-box {
			width: 646rpx;
			font-size: 24rpx;
			color: #999999;

			text {
				color: #E3193F;
			}
		}
	}
</style>