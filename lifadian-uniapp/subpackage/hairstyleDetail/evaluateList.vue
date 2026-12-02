<template>
	<view class="">
		<view class="container_list" v-if="evaluateList.length>0">
			<view class="commitList margin-bottom-sm" v-for="item,index in evaluateList" :key="index">
				<view class="flex align-center justify-between">
					<view class="flex align-center" style="width: 100%;">
						<image :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"
							style="width: 50rpx;height: 50rpx;border-radius: 50%;"></image>
						<view class="flex align-center justify-between" style="width: 100%;">
							<view class="f28 margin-left-xs">{{item.userName || '匿名'}}</view>
							<view class="">
								<image src="/static/image/index/startl.png" mode=""
									style="width: 18rpx;height: 16rpx;margin-right: 5rpx;" v-for="item in item.rate"></image>
								<image src="/static/image/index/starth.png" mode="" style="width: 18rpx;height: 16rpx;"
									v-for="item in (5 - item.rate)">
								</image>
							</view>
						</view>
					</view>
				</view>
				<view class="margin-top-sm f28">{{item.content||''}}</view>
				<view class="margin-top-sm" v-if="item.img">
					<image :src="img" mode="aspectFill"
						style="width: calc((100%/3) - 10rpx);height: 220rpx;border-radius: 16rpx;margin-right: 10rpx;"
						v-for="img,imgIndex in item.img.split(',')" @click="previewImage(item.img,imgIndex)"></image>
				</view>
			</view>
		</view>
		<up-loadmore :status="status" v-if="evaluateList.length>0" />
		<empty v-if="evaluateList.length==0"></empty>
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
	import index from '../../uni_modules/uview-plus';
	const {
		proxy
	} = getCurrentInstance();
	const previewImage = (url, index) => {
		let imgArr = url.split(',');
		uni.previewImage({
			urls: imgArr,
			current: imgArr[index]
		});
	};

	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');

	const evaluateList = reactive([]);
	// 获取理发师评价列表
	const getEvaluateList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			hairdresserId: hairdresserId.value
		}
		uni.showLoading({
			title: "加载中..."
		})
		proxy.$http.postJson('/app/evaluate/page', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					evaluateList.splice(0, evaluateList.length, ...res.data.records);
				} else {
					evaluateList.push(...res.data.records);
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
	const routerGo = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const hairdresserId = ref(''); //发型师id
	onLoad(option => {
		if (option.hairdresserId) {
			hairdresserId.value = option.hairdresserId
			getEvaluateList()
		}
	});
	onShow(() => {

	});
	onPullDownRefresh(() => {
		page.value = 1;
		getEvaluateList()
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getEvaluateList()
		}
	});
</script>

<style lang="scss">
	page {
		background-color: #F5F5F5;
	}

	.commitList {
		width: 100%;
		background-color: #FFFFFF;
		border-radius: 16rpx;
		padding: 20rpx;
	}

	.yuyBtn {
		color: #FFFFFF;
		background-color: #E3193F;
		width: 114rpx;
		height: 48rpx;
		text-align: center;
		line-height: 48rpx;
		font-size: 26rpx;
		border-radius: 48rpx;
		margin-bottom: 10rpx;
	}

	.list_cont {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 60rpx);
		margin: auto;
		padding: 30rpx 30rpx;
		margin-bottom: 20rpx;

		image {
			display: block;
		}
	}

	.list_item {
		width: calc((100%/2) - 10rpx);
		border-radius: 24rpx;
		overflow: hidden;
		background-color: #FFFFFF;
		margin-bottom: 20rpx;
	}

	.container_list {
		width: calc(100% - 60rpx);
		margin: auto;
		margin-top: 20rpx;
		display: flex;
		justify-content: space-between;
		flex-wrap: wrap;
		padding-bottom: 150rpx;
	}

	.tabList {
		margin-left: -40rpx;
		margin-right: -30rpx;
		background-color: #F4F4F4;
	}

	.tag {
		width: max-content;
		background-color: #E6E6E6;
		color: #666666;
		font-size: 24rpx;
		border-radius: 6rpx;
		padding: 4rpx 10rpx;
		margin-right: 20rpx;
	}

	.yuyueBtn {
		background-color: #0B0301;
		padding: 0 240rpx;
		color: #FFFFFF;
		margin-right: 30rpx;
		height: 80rpx;
		line-height: 80rpx;
		border-radius: 40rpx;
		margin-top: 20rpx;
	}
</style>