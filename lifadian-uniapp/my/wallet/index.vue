<template>
	<view>
		<view class="backBox">
			<view class="backBox_" @click="routerGo('/my/wallet/wallet')">
				<view class="padding-top-xl">总资产(元)</view>
				<view class="padding-tb-sm"><text class="f60">{{walletInfo.money}}</text> 元</view>
				<view class="f28 padding-bottom-xl">累计充值:{{walletInfo.totalRecharge}}元</view>
			</view>
			<view class="flex justify-between align-center margin-top-lg">
				<view class="padding-left">
					<view class="c33 f28">总资产(元)</view>
					<view class="f48 text-bold">{{walletInfo.money}}</view>
				</view>
				<view class="chongzhiBtn" @click="routerGo('/my/wallet/recharge')">充值</view>
				<!-- <view class="chongzhiBtn" @click="routerGo('/my/wallet/wallet')">提现</view> -->
			</view>
		</view>
		<view style="background-color: #F5F5F5;height: 15rpx;"></view>
		<view class="padding-top">
			<view class="zhangdTitle margin-left margin-bottom">账单明细</view>
			<view style="border-top: 1rpx solid #E6E6E6;"></view>
			<view class="padding">
				<view class="flex align-start justify-between margin-bottom-xl" v-for="item in fundDetailList">
					<view class="" style="width: 80%;">
						<view class="f28 padding-bottom-xs">{{item.content}}</view>
						<view class="f24 c99">{{item.createTime.replace(/T/g," ")}}</view>
					</view>
					<view class="f38 text-bold">{{item.type==1?'+':'-'}}{{item.money}}</view>
				</view>
				<up-loadmore :status="status" v-if="fundDetailList.length>0" />
				<empty v-if="fundDetailList.length==0"></empty>
			</view>

		</view>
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
	const fundDetailList = reactive([]);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 获取资金明细
	const getFundDetail = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.get('/app/wallet/fundDetail', data).then(res => {
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					fundDetailList.splice(0, fundDetailList.length, ...res.data.records);
				} else {
					fundDetailList.push(...res.data.records);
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





	onLoad(option => {});
	onShow(() => {
		getWalletInfo()
		getFundDetail()
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getFundDetail();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getFundDetail();
		}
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

	.zhangdTitle {
		padding-left: 10rpx;
		font-size: 28rpx;
		border-left: #E3193F 8rpx solid;
	}

	.chongzhiBtn {
		background-color: #E3193F;
		width: 160rpx;
		height: 70rpx;
		border-radius: 8rpx;
		color: #FFFFFF;
		text-align: center;
		line-height: 70rpx;
		margin-right: 30rpx;
	}

	.backBox {
		padding: 50rpx 0 30rpx 0;
	}

	.backBox_ {
		background: linear-gradient(90deg, #FF98AB 0%, #E3193F 100%);
		width: calc(100% - 60rpx);
		margin: auto;
		border-radius: 16rpx;
		color: #FFFFFF;
		text-align: center;
	}
</style>