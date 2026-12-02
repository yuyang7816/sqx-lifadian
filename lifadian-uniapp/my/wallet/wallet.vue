<template>
	<view>
		<view class="padding">
			<view class="bg radius text-white padding">
				<view class="text-lg">可提金额</view>
				<view class="flex margin-top-sm">
					<view class="text-xxl">{{money || '0'}}元</view>
				</view>
			</view>
			<view class="bg radius text-white padding margin-top">
				<view class="text-lg margin-bottom">提现金额</view>
				<input type="number" placeholder="请输入提现金额" v-model="moneyNum">
			</view>
			<view class="bg radius text-white padding margin-top">
				<view class="text-lg margin-bottom">选择提现方式</view>
				<view class="flex" style="margin: auto;margin-top: 20rpx;" v-for="(item, index) in payList" :key="index">
					<view class="">
						<image :src="item.image" mode="" style="width: 60rpx;height: 60rpx;margin-right: 20rpx;border-radius: 50%;">
						</image>
					</view>
					<up-radio-group v-model="type" iconPlacement="right">
						<up-radio :customStyle="{marginBottom: '8px'}" :label="item.name" :name="item.id" activeColor="#E3193F"
							inactiveColor="#272833" @change="radioChange">
						</up-radio>
					</up-radio-group>
				</view>
			</view>
			<view class="text-center text-grey margin-top" style="font-size: 26rpx;color: grey;">{{placeholder}}</view>
			<view class="btn" @click="cashMoney">立即提现</view>
		</view>
		<view class="flex align-center justify-between padding-lr">
			<view @click="goNav('/my/wallet/zhifubao')">
				<view class="f28">提现账号</view>
			</view>
			<view @click="show = true" v-if="isWxOpen == '是'">
				<view class="f28">微信收款码</view>
			</view>
			<view @click="goNav('/my/wallet/mymoneydetail?shopView='+shopView)">
				<view class="f28">资金明细</view>
			</view>
			<view @click="goNav('/my/wallet/cashList')">
				<view class="f28">提现记录</view>
			</view>
		</view>
		<!-- 添加微信收款码 -->
		<up-modal :show="show" title="添加微信收款码" :showConfirmButton="false" :closeOnClickOverlay="true" @close="closeEwm">
			<view class="slot-content">
				<image :src="wxImg?wxImg:erweima" mode="" @click.stop="upImg"
					style="border: 4rpx solid #010101;border-radius: 16rpx;overflow: hidden;width: 500rpx;height: 500rpx;">
				</image>
			</view>
		</up-modal>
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
		onShow
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js'
	const {
		proxy
	} = getCurrentInstance();
	// 提现方式
	const type = ref(1);
	const payList = ref([{
		name: '微信',
		id: 2,
		image: '/my/static/icon_weixin.png'
	}, {
		name: '支付宝',
		id: 1,
		image: '/my/static/zhifubao.png'
	}]);
	//可提现金额
	const money = ref(0);
	//提现金额
	const moneyNum = ref('');
	//提现说明
	const placeholder = ref('');
	const tipText = ref('');
	const charge = ref('');
	const minMoney = ref(0);
	const maxMoney = ref(0);
	const ratio = ref(0);
	const zhiFuBao = ref('');
	const zhiFuBaoName = ref('');
	const isWxOpen = ref('是');
	// 用户收款码
	const wxImg = ref('');
	// 添加二维码弹框
	const show = ref(false);
	// 示例二维码
	const erweima = ref('https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/f537b096d4357ccb68437ee8b8b56cae.png');
	//提现提示
	const sp = ref('');
	const shopView = ref('false'); //从商家中心跳转值为true
	onLoad(option => {
		if (option.shopView) {
			shopView.value = option.shopView
		}
		getMoney();
		getCharge();
		getMinMoney();
		getMaxMoney();
		// getRatio();
	});
	onShow(() => {
		getUserInfo();
	});
	const radioChange = (n) => {
		console.log('radioChange', n);
		type.value = n
	};
	const getUserInfo = () => {
		proxy.$http.postJson("/app/withdrawalAccount/page", {
			userId: uni.getStorageSync('userId')
		}).then(res => {
			if (res.code == 0 && res.data.records.length > 0) {
				res.data.records.map(item => {
					if (item.type == 1) {
						if (item.accountNumber) {
							zhiFuBao.value = item.accountNumber;
						}
						if (item.accountName) {
							zhiFuBaoName.value = item.accountName;
						}
					}
					if (item.type == 2) {
						if (item.accountNumber) {
							wxImg.value = item.accountNumber;
						}
					}
				})
			}
		});
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//获取可提现余额
	const getMoney = () => {
		let userId = uni.getStorageSync('userId');
		proxy.$http.get('/app/shopInfo/myShop').then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				if (res.data) {
					money.value = res.data.amount
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
		// proxy.$http.get('/app/wallet/info', {
		// 	userId: userId
		// }).then(res => {
		// 	if (res.code == 0) {
		// 		money.value = res.data.money
		// 	} else {
		// 		uni.showToast({
		// 			title: res.msg,
		// 			icon: 'none'
		// 		})
		// 	}
		// })

	};
	// 提现手续费
	const getCharge = () => {
		proxy.$http.postJson("/app/config/info", {
			key: 'biz_withdraw_rate'
		}).then(res => {
			if (res.code == 0) {
				charge.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
			}
		});
	};
	// 最低提现额度
	const getMinMoney = () => {
		proxy.$http.postJson("/app/config/info", {
			key: 'biz_withdraw_min_amount'
		}).then(res => {
			if (res.code == 0) {
				minMoney.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
			}
		});
	};
	// 最高提现额度
	const getMaxMoney = () => {
		proxy.$http.postJson("/app/config/info", {
			key: 'biz_withdraw_max_amount'
		}).then(res => {
			if (res.code == 0) {
				maxMoney.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
				console.log(placeholder.value, "	placeholder.value")
			}
		});
	};
	//提现
	const cashMoney = () => {
		if (!moneyNum.value) {
			uni.showToast({
				icon: 'none',
				title: '请输入提现金额'
			})
			return
		}
		if (moneyNum.value > money.value * 1) {
			uni.showToast({
				icon: 'none',
				title: '您的余额不足'
			})
			return
		}
		if ((!zhiFuBao.value || !zhiFuBaoName.value) && type.value == 1) {
			uni.navigateTo({
				url: '/my/wallet/zhifubao'
			})
			return
		}
		if (type.value == 2 && !wxImg.value) {
			uni.showModal({
				title: '提示',
				content: '请上传微信收款码！',
				success: function(res) {
					if (res.confirm) {

					} else if (res.cancel) {}
				}
			});
			return
		}

		sp.value = (moneyNum.value * charge.value).toFixed(2)

		uni.showModal({
			title: '提示',
			content: '本次提现' + moneyNum.value + '元，服务费' + sp.value + '元，是否确认提现？',
			success: function(res) {
				if (res.confirm) {
					let data = {
						amount: moneyNum.value,
						type: type.value,
						shopId: uni.getStorageSync('shopId'),
						userType: uni.getStorageSync('shopId') ? 2 : 1 //1=用户 2=店铺
					}
					// if (type.value == 1) {
					// 	data.accountNumber = zhiFuBao.value
					// } else {
					// 	data.accountNumber = wxImg.value
					// }
					proxy.$http.postJson("/app/withdrawal/save", data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								icon: 'none',
								title: '提交成功'
							})
							moneyNum.value = ''
						} else {
							uni.showToast({
								icon: 'none',
								title: res.msg
							})
						}
						getMoney();
					});
				} else if (res.cancel) {
					console.log('用户点击取消');
				}
			}
		});
	};
	// 关闭二维码弹框
	const closeEwm = () => {
		show.value = false
	};
	// 上传收款码
	const upImg = (type, detailImg) => {
		let that = this;
		uni.chooseImage({
			count: 1,
			success(ret) {
				uni.showLoading({
					title: '上传中...'
				});
				uni.uploadFile({
					url: config.UPLOADHOST + '/file/upload',
					filePath: ret.tempFilePaths[0],
					header: {
						token: uni.getStorageSync('token')
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data);
						console.log(url)
						if (url.code == 0) {
							if (!wxImg.value) {
								let data = {
									accountNumber: url.data.path,
									accountName: '微信',
									type: 2
								}
								proxy.$http.postJson('/app/withdrawalAccount/save', data).then(res => {
									if (res.code === 0) {
										uni.hideLoading();
										uni.showToast({
											title: '添加成功',
											icon: 'none',
											duration: 2000
										})
										setTimeout(function() {
											show.value = false
											wxImg.value = url.data.path
											getUserInfo()
										}, 1000)
									} else {
										uni.hideLoading();
										uni.showToast({
											title: res.msg,
											icon: 'none',
											duration: 2000
										})
									}
								});
							} else {
								let data = {
									accountNumber: url.data.path,
									id: cashOutId.value
								}
								proxy.$http.postJson('/app/withdrawalAccount/update', data).then(res => {
									if (res.code === 0) {
										uni.hideLoading();
										uni.showToast({
											title: '修改成功',
											icon: 'none',
											duration: 2000
										})
										setTimeout(function() {
											show.value = false
											wxImg.value = url.data.path
											getUserInfo()
										}, 1000)
									} else {
										uni.hideLoading();
										uni.showToast({
											title: res.msg,
											icon: 'none',
											duration: 2000
										})
									}
								});
							}
						} else {
							uni.showToast({
								title: url.msg,
								icon: 'none'
							})
						}
						uni.hideLoading();
					},
					fail() {
						uni.hideLoading()
						uni.showToast({
							title: '上传失败，请重试',
							icon: 'none'
						})
					}
				});
			},
			fail() {
				uni.showToast({
					title: '上传失败，请重试',
					icon: 'none'
				})
			}
		})
	};
</script>

<style lang="scss" scoped>
	.bg {
		background-color: #FFFFFF;
	}

	:deep().u-navbar__content {
		background-color: transparent !important;
	}

	:deep().u-navbar__content__title {
		color: #FFFFFF !important;
	}

	:deep().u-radio {
		// justify-content: space-between;
		width: 100%;
	}

	:deep().u-radio__icon-wrap {
		// background-color: #272833 !important;
		border: solid #CCCCCC 1rpx !important;
		border-color: #CCCCCC !important;
	}

	.btn {
		width: calc(100% - 60rpx);
		margin: auto;
		height: 75rpx;
		background: #E3193F;
		border-radius: 44rpx;
		text-align: center;
		line-height: 75rpx;
		margin-top: 40rpx;
		font-size: 28rpx;
		color: #FFF;
		border: none;
	}
</style>