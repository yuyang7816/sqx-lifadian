<template>
	<view class="">
		<view class="applycont padding-lr-lg">
			<view class="flex justify-between align-center padding-top-lg">
				<view class="f28">店铺名称</view>
				<input type="text" placeholder="请输入店铺名称" class="input" v-model="shopName" />
			</view>
			<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
			<view class="flex justify-between align-center">
				<view class="f28">联系方式</view>
				<input type="number" placeholder="请输入联系方式" class="input" maxlength="11" v-model="frPhone" />
			</view>
			<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
			<view class="flex justify-between align-center" @click="getAddress">
				<view class="f28">店铺位置</view>
				<view class=" f24" style="color: gray;width: 70%;text-align: right;">
					{{shopAddress?shopAddress:'请选择店铺位置'}}
				</view>
			</view>
			<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
			<view class="flex justify-between  padding-bottom" style="align-items: center;">
				<view class="f28">营业时间</view>
				<view class="flex f26" style="color: gray;">
					<view @click="openYyTime('开始')">{{startTime?startTime:'开始时间'}}</view>
					<view class="">&nbsp;-&nbsp;</view>
					<view @click="openYyTime('结束')">{{endTime?endTime:'结束时间'}}</view>
				</view>
			</view>
		</view>
		<view class="applycont padding-lr-lg padding-bottom">
			<view class="f28 padding-tb">店铺介绍</view>
			<up-textarea placeholder="请填写店铺介绍..." class="plInput" autoHeight :maxlength="-1" border="none"
				v-model="description"></up-textarea>
		</view>
		<view class="applycont padding-lr-lg padding-bottom">
			<view class="f28 padding-top padding-bottom-xs">店铺图片</view>
			<view class="flex align-center flex-wrap">
				<template v-if="license">
					<image :src="license" mode="aspectFill" class="addimage" style="width: 185rpx;height: 185rpx;"
						@click="upImg('首页')">
					</image>
				</template>
				<view class="addimage" @click="upImg('首页')" v-if="!license">
					<image src="/static/image/my/addimage.png" mode="" style="width: 54rpx;height: 47rpx;margin-top: 40rpx;">
					</image>
					<view class="f20">添加图片</view>
				</view>
			</view>
		</view>
		<view class="applycont padding-lr-lg padding-bottom">
			<view class="f28 padding-top padding-bottom-xs">店铺轮播图</view>
			<view class="flex align-center flex-wrap">
				<view class="flex align-center flex-wrap">
					<view class="addimage" style="position: relative;background-color: transparent;" v-if="sliderImg.length > 0"
						v-for="imgs,indexImg in sliderImg" :key="indexImg">
						<image :src="imgs" mode="aspectFill" style="border-radius: 12rpx;width: 185rpx;height: 185rpx;"></image>
						<up-icon name="close-circle-fill" size="22" color="#FF224C"
							style="position: absolute;top: -10rpx;right: -10rpx;z-index: 99;"
							@click="delImg('轮播',indexImg)"></up-icon>
					</view>
					<view class="addimage" @click="upImg('轮播')" v-if="sliderImg.length <= 8">
						<image src="/static/image/my/addimage.png" mode="" style="width: 54rpx;height: 47rpx;margin-top: 40rpx;">
						</image>
						<view class="f20">添加图片</view>
					</view>
				</view>

			</view>
			<view style="color: red;font-size: 28rpx;margin-top: 20rpx;" v-if="status == 3&&reason">拒绝原因：{{reason}} </view>
		</view>






		<view class="content">

			<view class="tjbtn" @click="comfirmSub">提交</view>
		</view>
		<!-- 营业时间选择 -->
		<up-datetime-picker :show="showYyTime" v-model="value1" mode="time" @confirm="confirmYyTime" ref="datetimePickerRef"
			@cancel="closeYyTime" :title="yyTitle"></up-datetime-picker>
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
		onReachBottom,
		onReady
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js';
	const {
		proxy
	} = getCurrentInstance();
	const delImg = (type, index) => {
		if (type == '封面') {
			license.value = ''
		} else if (type == '轮播') {
			sliderImg.splice(index, 1)
		}
	};
	const sliderImg = reactive([]);
	const license = ref('');
	const description = ref('');
	const frPhone = ref('');
	const shopName = ref('');
	const shopAddress = ref('');
	const frName = ref('');
	const comfirmSub = () => {
		if (!shopName.value) {
			uni.showToast({
				title: '请输入店铺名称',
				icon: 'none'
			})
			return
		}
		if (!frPhone.value) {
			uni.showToast({
				title: '请输入联系方式',
				icon: 'none'
			})
			return
		}
		if (!shopAddress.value) {
			uni.showToast({
				title: '请选择店铺位置',
				icon: 'none'
			})
			return
		}
		if (!description.value) {
			uni.showToast({
				title: '请输入店铺介绍',
				icon: 'none'
			})
			return
		}
		if (!startTime.value || !endTime.value) {
			uni.showToast({
				title: '请选择营业时间',
				icon: 'none'
			})
			return
		}
		if (!license.value) {
			uni.showToast({
				title: '请上传店铺图片',
				icon: 'none'
			})
			return
		}
		let data = {
			name: shopName.value,
			img: license.value,
			businessHours: startTime.value + '-' + endTime.value,
			contact: frPhone.value,
			description: description.value,
			lat: latitude.value,
			lng: longitude.value,
			province: locationInfo.province,
			city: locationInfo.city,
			district: locationInfo.district,
			address: address.value,
			sliderImg: sliderImg.toString()
		}
		uni.showLoading({
			title: id.value ? '修改中...' : '提交中...'
		})
		let url = '';
		if (id.value) {
			url = '/app/shopInfo/update';
			data.shopId = id.value
		} else {
			url = '/app/shopInfo/apply';
		}
		proxy.$http.postJson(url, data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				uni.showToast({
					title: id.value ? '修改成功' : '提交成功',
					icon: 'none'
				})
				uni.navigateBack()
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const status = ref('');
	const reason = ref('');
	const id = ref('');
	// 获取上次提交的内容
	const getApply = () => {
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/shopInfo/myShop').then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				if (res.data) {
					shopName.value = res.data.name
					license.value = res.data.img
					startTime.value = res.data.businessHours.split('-')[0]
					endTime.value = res.data.businessHours.split('-')[1]
					frPhone.value = res.data.contact
					description.value = res.data.description
					latitude.value = res.data.lat
					longitude.value = res.data.lng
					locationInfo.province = res.data.province
					locationInfo.city = res.data.city
					locationInfo.district = res.data.district
					locationInfo.address = res.data.address
					id.value = res.data.shopId
					status.value = res.data.status
					reason.value = res.data.reason
					shopAddress.value = locationInfo.province + locationInfo.city + locationInfo.district + locationInfo
						.address
					sliderImg.splice(0, sliderImg.length, ...res.data.sliderImg.split(','))
					console.log(locationInfo, 'locationInfo')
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
	const address = ref('');
	const locationInfo = reactive({});
	const latitude = ref('');
	const longitude = ref('');
	// 获取店铺位置
	const getAddress = () => {
		console.log('99999999')
		uni.chooseLocation({
			success: function(res) {
				console.log('位置名称：' + res.name);
				console.log('详细地址：' + res.address);
				console.log('纬度：' + res.latitude);
				console.log('经度：' + res.longitude);
				latitude.value = res.latitude
				longitude.value = res.longitude
				address.value = res.name
				reverseGeocode(res.latitude, res.longitude)
			}
		})
	};

	const reverseGeocode = (latitude, longitude) => {
		uni.showLoading({
			title: '加载中...'
		})
		let data = {
			lat: latitude,
			lng: longitude
		}
		proxy.$http.get('/app/map/reverseGeocode', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				Object.assign(locationInfo, res.data)
				shopAddress.value = locationInfo.province + locationInfo.city + locationInfo.district + address.value
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};


	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};

	const value1 = ref(Date.now());
	const showYyTime = ref(false)
	const yyTitle = ref('开始时间')
	// 开始时间
	const startTime = ref('');
	// 结束时间
	const endTime = ref('');
	// 营业时间选择
	const confirmYyTime = (e) => {
		if (yyTitle.value == '开始时间') {
			startTime.value = e.value
		} else {
			endTime.value = e.value
		}
		if (startTime.value == endTime.value) {
			uni.showToast({
				title: '开始营业时间和结束营业时间相同,请重新选择',
				icon: 'none',
				duration: 3000
			})
			return
		}
		showYyTime.value = false
		console.log(e, '营业时间选择');
	};

	const closeYyTime = () => {
		showYyTime.value = false
	};

	// 选择营业时间
	const openYyTime = (text) => {
		if (text == '开始') {
			yyTitle.value = '开始时间'
		} else {
			yyTitle.value = '结束时间'
		}
		showYyTime.value = true
	};

	// 上传营业执照
	const upImg = (type, img) => {
		console.log(img, "imgimg")
		uni.chooseImage({
			count: 9,
			success(res) {
				uni.showLoading({
					title: '上传中...'
				});
				for (let i = 0; i < res.tempFilePaths.length; i++) {
					uni.uploadFile({ // 上传接口
						url: config.UPLOADHOST + '/file/upload',
						filePath: res.tempFilePaths[i],
						name: 'file',
						success: (uploadFileRes) => {
							let url = JSON.parse(uploadFileRes.data);
							console.log(url)
							if (url.code == 0) {
								if (type == '轮播') {
									sliderImg.push(url.data.path);
								} else {
									license.value = url.data.path
								}
							} else {
								uni.showToast({
									title: url.msg,
									icon: 'none'
								})
							}
							uni.hideLoading();
						}
					});
				}
			},
			fail() {
				uni.showToast({
					title: '上传失败，请重试',
					icon: 'none'
				})
			}
		})
	};
	onLoad(option => {
		if (uni.getStorageSync('token')) {
			getApply()
		}
	});
	onShow(() => {});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
</script>


<style lang="scss">
	page {
		background-color: #F3F4F9;
	}

	.addimage {
		border-radius: 12rpx;
		background-color: #F5F5F5;
		width: 185rpx;
		height: 185rpx;
		text-align: center;
		margin-right: 20rpx;
		margin-top: 20rpx;
	}

	.addimage:nth-child(3n) {
		margin-right: 0 !important;
	}

	.plInput {
		// background-color: #F5F5F5;
		// padding: 20rpx;
		border-radius: 8rpx;
		// width: calc(100% - 40rpx);
		margin: auto;
		margin-left: -15rpx;
		font-size: 27rpx !important;
	}

	.tjbtn {
		width: calc(100% - 60rpx);
		margin: auto;
		background-color: #E3193F;
		height: 88rpx;
		border-radius: 44rpx;
		text-align: center;
		line-height: 88rpx;
		color: #FFFFFF;
	}

	.content {
		width: 100%;
		padding-top: 20rpx;
		padding-bottom: 50rpx;
	}

	.applycont_ {
		width: calc(100% - 140rpx);
		margin: auto;
		margin-bottom: 50rpx;
		background-color: #FFFFFF;
		border-radius: 32rpx;
		padding: 40rpx 40rpx;
	}

	.applycont {
		width: calc(100% - 140rpx);
		margin: auto;
		background-color: #FFFFFF;
		border-radius: 32rpx;
		margin-top: 30rpx;
	}

	.input {
		color: #999999;
		font-size: 24rpx;
		text-align: right;
	}

	.backImage {
		width: 100%;
	}

	.gzBtn_ {
		width: 144rpx;
		height: 60rpx;
		color: #FFFFFF;
		border-radius: 30rpx;
		text-align: center;
		line-height: 65rpx;
		background-color: #E3193F;
	}

	.gzBtn {
		width: 144rpx;
		height: 60rpx;
		color: #CCCCCC;
		border-radius: 30rpx;
		border: solid #CCCCCC 1rpx;
		text-align: center;
		line-height: 65rpx;
	}

	.container {
		background-color: #FFFFFF;
		// background-color: #8eabbe;
	}
</style>