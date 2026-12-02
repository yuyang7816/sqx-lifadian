<template>
	<view class="">
		<view class="applycont padding-lr-lg">
			<view class="flex justify-between align-center padding-top-lg">
				<view class="f28">姓名</view>
				<input type="text" placeholder="请输入姓名" class="input" v-model="name" />
			</view>
			<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
			<view class="flex justify-between align-center">
				<view class="f28">手机号</view>
				<input type="number" placeholder="请输入手机号" class="input" v-model="phone" />
			</view>
			<view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view>
			<view class="flex justify-between align-center padding-bottom-lg">
				<view class="f28">工作年限</view>
				<input type="text" placeholder="请输入工作年限" class="input" v-model="workTime" />
			</view>
			<!-- <view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view> -->
			<!-- <view class="flex justify-between align-center padding-bottom-lg">
				<view class="f28">服务项目</view>
				<view class="input" @click="typeShow = true">{{auctionIdText.length > 0?auctionIdText.join('/'):'请选择服务项目'}}
				</view>
			</view> -->
			<!-- <view style="border: 1px solid #f3f3f3;margin: 40rpx 0;"></view> -->
			<!-- <view class="flex justify-between align-center padding-bottom-lg">
				<view class="f28">客户满意度</view>
				<input type="text" placeholder="请选择客户满意度" class="input" />
			</view> -->
		</view>
		<view class="applycont padding-lr-lg padding-bottom">
			<view class="f28 padding-tb">个人简介</view>
			<up-textarea placeholder="擅长方向或工作年限等信息..." class="plInput" autoHeight :maxlength="-1" border="none"
				v-model="content"></up-textarea>
		</view>
		<view class="applycont padding-lr-lg padding-bottom">
			<view class="f28 padding-top padding-bottom-xs">上传作品展示</view>
			<view class="flex align-center flex-wrap">
				<template v-if="imgList.length >0">
					<image :src="img" mode="aspectFill" class="addimage" style="width: 185rpx;height: 185rpx;"
						v-for="img,index in imgList" :key="index" @click="upImg(index)">
					</image>
				</template>
				<view class="addimage" @click="upImg" v-if="imgList.length <= 11">
					<image src="/static/image/my/addimage.png" mode="" style="width: 54rpx;height: 47rpx;margin-top: 40rpx;">
					</image>
					<view class="f20">添加图片</view>
				</view>
			</view>
		</view>
		<view class="content">
			<view class="tjbtn" @click="comfirmSub">{{id?'确认修改':'确认提交'}}</view>
		</view>
		<!-- 服务项目弹框 -->
		<up-popup :show="typeShow" @close="typeShow = false" :round="10" :closeable="true">
			<view class="da-dropdown-picker">
				<scroll-view class="da-dropdown-picker-view" scroll-y>
					<view class="gradeBox">
						<view class="gradeitem" v-for="(item,index) in paimaiList"
							@click="changeIndex(index,item.labelId,item.label)"
							:class="auctionId.includes(item.labelId)?'gradeitem_':'gradeitem'">{{item.label}}</view>
					</view>
					<view class="gradebtn">
						<view class="btnborder" @click="delchoose">清除选项</view>
						<view class="btnbcak" @click="cancelbtn">确认</view>
					</view>
				</scroll-view>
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
		onReachBottom,
		onReady
	} from '@dcloudio/uni-app';
	import config from '@/common/config.js';
	const {
		proxy
	} = getCurrentInstance();


	const imgList = reactive([]);

	const phone = ref('');
	const name = ref('');
	const workTime = ref('');
	const content = ref('');
	const comfirmSub = () => {
		if (!name.value) {
			uni.showToast({
				title: '请输入姓名',
				icon: 'none'
			})
			return
		}
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		if (phone.value.length != 11) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		if (!workTime.value) {
			uni.showToast({
				title: '请输入工作年限',
				icon: 'none'
			})
			return
		}

		if (!content.value) {
			uni.showToast({
				title: '擅长方向或工作时长等信息...',
				icon: 'none'
			})
			return
		}
		if (imgList.length == 0) {
			uni.showToast({
				title: '请上传作品展示',
				icon: 'none'
			})
			return
		}
		uni.showLoading({
			title: id.value ? '修改中...' : '提交中...'
		})
		let data = {
			name: name.value,
			phone: phone.value,
			workYear: workTime.value,
			description: content.value,
			pic: imgList.toString()
		}
		let url = '';
		if (id.value) {
			url = '/app/hairdresserApply/update'
			data.id = id.value
		} else {
			url = '/app/hairdresserApply/save'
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


	const id = ref('');
	// 获取上次提交的内容
	const getApply = () => {
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.get('/app/hairdresserApply/my').then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				if (res.data) {
					name.value = res.data.name
					phone.value = res.data.phone
					workTime.value = res.data.workYear
					content.value = res.data.description
					imgList.splice(0, imgList.length, ...res.data.pic.split(','))
					id.value = res.data.id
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


	const paimaiList = reactive([{
		labelId: 1,
		label: '烫发'
	}, {
		labelId: 2,
		label: '染发'
	}, {
		labelId: 3,
		label: '男士剪发'
	}, {
		labelId: 34,
		label: '女士剪发'
	}])
	const typeShow = ref(false);
	const license = ref('');
	const auctionId = reactive([]);
	const auctionIdText = reactive([]);
	// 选择服务项目
	const changeIndex = (index, id, name) => {
		let islableId = auctionId.findIndex(item => item == id)
		console.log(islableId, "islableId")
		if (islableId == -1) {
			auctionId.push(id)
			auctionIdText.push(name)
		} else {
			auctionId.splice(islableId, 1)
			auctionIdText.splice(islableId, 1)
		}
	};

	const delchoose = () => {
		auctionId = new Array()
		auctionIdText = new Array()
	}
	const cancelbtn = () => {
		typeShow.value = false
	}

	// 获取企业所在地
	const getAddress = () => {
		console.log('99999999')
		uni.chooseLocation({
			success: function(res) {
				console.log('位置名称：' + res.name);
				console.log('详细地址：' + res.address);
				console.log('纬度：' + res.latitude);
				console.log('经度：' + res.longitude);
				location.value = res.address
			}
		})
	};
	const routeGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	// 上传营业执照
	const upImg = (type) => {
		uni.chooseImage({
			count: 12,
			sourceType: ['album', 'camera'],
			success: res => {
				console.log(res.tempFilePaths, "res.tempFilePaths")
				for (let i = 0; i < res.tempFilePaths.length; i++) {
					uni.showLoading({
						title: "上传中..."
					})
					uni.uploadFile({ // 上传接口
						url: config.UPLOADHOST + '/file/upload',
						filePath: res.tempFilePaths[i],
						name: 'file',
						success: (uploadFileRes) => {
							uni.hideLoading()
							let isImagegs = '';
							let url = JSON.parse(uploadFileRes.data);
							if (url.data.path) {
								isImagegs = isImage(url.data.path);
								if (isImagegs == false) {
									uni.showToast({
										title: '不支持上传当前图片格式',
										icon: 'none'
									})
								} else {
									imgList.push(url.data.path)
								}
							}
						}
					});
				}
			}
		})
	};
	const isImage = (url) => {
		return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') || url
			.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith('.GIF');
	};
	onReady(() => {});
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


<style lang="scss" scoped>
	page {
		background-color: #F3F4F9;
	}

	.da-dropdown-picker {
		display: flex;
		width: 100%;
		max-height: 50vh;
		overflow: hidden;
		line-height: 1;
		padding-bottom: 150rpx;
		padding-top: 50rpx;
	}

	.gradetitle {
		padding-left: 30rpx;
		padding-top: 30rpx;
	}

	.btnbcak {
		border: solid #E3193F 1rpx;
		line-height: 70rpx;
		text-align: center;
		border-radius: 70rpx;
		background-color: #E3193F;
		margin-right: 30rpx;
		color: #FFFFFF;
		font-size: 28rpx;
	}

	.btnborder {
		border: solid #c6c6c6 1rpx;
		line-height: 70rpx;
		text-align: center;
		border-radius: 70rpx;
		margin-left: 30rpx;
		font-size: 28rpx;
	}

	.gradebtn {
		display: flex;
		width: 100%;
		margin: auto;
		justify-content: space-between;
		position: fixed;
		bottom: 0rpx;
		left: 0;
		right: 0;
		background-color: #FFFFFF;
		height: 120rpx;

		view {
			width: calc((100%/2) - 40rpx);
			height: 70rpx;
			margin-top: 10rpx;
		}
	}

	.gradeBox {
		display: flex;
		width: calc(100% - 60rpx);
		margin: 30rpx auto;
		flex-wrap: wrap;
	}

	.gradeitem {
		width: calc((100%/4) - 15rpx);
		background-color: #f8f8f8;
		color: #333333;
		border-radius: 8rpx;
		text-align: center;
		line-height: 70rpx;
		margin-bottom: 18rpx;
		margin-right: 18rpx;
		font-size: 28rpx;
	}

	.gradeitem_ {
		width: calc((100%/4) - 15rpx);
		background-color: #E3193F;
		color: #FFFFFF;
		border-radius: 8rpx;
		text-align: center;
		line-height: 70rpx;
		margin-bottom: 18rpx;
		margin-right: 18rpx;
		font-size: 28rpx;
	}

	.gradeitem:nth-child(4n) {
		margin-right: 0rpx !important;
	}

	.plInput {
		background-color: #F5F5F5;
		padding: 20rpx;
		border-radius: 8rpx;
		width: calc(100% - 40rpx);
		margin: auto;
		font-size: 27rpx !important;
	}

	.addimage {
		border-radius: 12rpx;
		background-color: #F5F5F5;
		width: 185rpx;
		height: 185rpx;
		text-align: center;
		overflow: hidden;
		margin-right: 20rpx;
		margin-top: 20rpx;
	}

	.addimage:nth-child(3n) {
		margin-right: 0 !important;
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