<template>
	<view class="page" style="background-color: #ffffff;">
		<view class="feedback-title">
			<text>问题和意见</text>
			<text @tap="chooseMsg">快速键入</text>
		</view>
		<view class="feedback-body">
			<textarea placeholder="请详细描述你的问题和意见..." v-model="sendDate.content" class="feedback-textare" />
		</view>
		<view class="feedback-title"><text>联系方式</text></view>
		<view class="feedback-body"><input class="feedback-input" v-model="sendDate.contact" placeholder="方便我们联系你 " />
		</view>

		<button style="" class="feedback-submit" @tap="send">提交</button>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const msgContents = reactive(['界面显示错乱', '启动缓慢，卡出翔了', 'UI无法直视，丑哭了', '偶发性崩溃']);
	const sendDate = reactive({
		score: 5,
		content: '',
		contact: ''
	});
	onLoad(option => {
		//#ifdef APP
		let deviceInfo = {
			appid: plus.runtime.appid,
			imei: plus.device.imei, //设备标识
			p: plus.os.name === 'Android' ? 'a' : 'i', //平台类型，i表示iOS平台，a表示Android平台。
			md: plus.device.model, //设备型号
			app_version: plus.runtime.version,
			plus_version: plus.runtime.innerVersion, //基座版本号
			os: plus.os.version,
			net: '' + plus.networkinfo.getCurrentType()
		};
		Object.assign(sendDate, deviceInfo);
		//#endif

	});
	const chooseMsg = () => {
		//快速输入
		uni.showActionSheet({
			itemList: msgContents,
			success: res => {
				sendDate.content = msgContents[res.tapIndex];
			}
		});
	};
	const send = () => {
		//发送反馈
		console.log(JSON.stringify(sendDate));

		if (!sendDate.content) {
			uni.showToast({
				icon: 'none',
				title: '请输入反馈内容'
			});
			return;
		}
		if (!sendDate.contact) {
			uni.showToast({
				icon: 'none',
				title: '请输入联系方式'
			});
			return;
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/feedback/save', {
			opinion: sendDate.contact,
			contact: JSON.stringify(sendDate),
		}).then(res => {
			if (res.code === 0) {
				uni.showToast({
					title: '提交成功'
				});
				setTimeout(function() {
					uni.navigateBack();
				}, 1000);
			} else {
				uni.hideLoading();
				uni.showModal({
					showCancel: false,
					title: '提交失败',
					content: res.msg
				});
			}
		});
	};
</script>

<style>
	page {
		background-color: #F5F5F5;
	}

	view {
		font-size: 28rpx;
	}


	/*问题反馈*/
	.feedback-title {
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		align-items: center;
		padding: 20rpx;
		color: #8f8f94;
		font-size: 28rpx;
	}

	.feedback-star-view.feedback-title {
		justify-content: flex-start;
		margin: 0;
	}

	.feedback-body {
		font-size: 32rpx;
		/* padding: 16rpx; */
		/* margin: 16rpx; */
		border-radius: 16rpx;
		background: #FFFFFF;
		/* color: #FFF; */
	}

	.feedback-textare {
		height: 200rpx;
		font-size: 34rpx;
		line-height: 50rpx;
		width: 100%;
		box-sizing: border-box;
		padding: 20rpx 20rpx;

	}

	.feedback-input {
		font-size: 32rpx;
		height: 60rpx;
		padding: 15rpx 20rpx;
		line-height: 60rpx;
	}


	.feedback-submit {
		background: #E3193F;
		color: #ffffff;
		margin: 20rpx;
		margin-top: 32rpx;
	}
</style>