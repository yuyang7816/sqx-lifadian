<template>
	<view style="text-align: left;padding-bottom: 10rpx;">
		<view v-for="(item, index) in list" :key="index" class="item">
			<view>
				<view style="margin-bottom: 8rpx;display: flex;justify-content: space-between;">
					
					<text style="margin-bottom: 8rpx;color: #557EFD" v-if="item.state==1"> <text v-if="item.type == 2">微信</text>提现成功</text>
					<text style="margin-bottom: 8rpx;color: #557EFD" v-if="item.state==0"> <text v-if="item.type == 2">微信</text>提现中</text>
					<text style="margin-bottom: 8rpx;color: #e10a07" v-if="item.state==-1"> <text v-if="item.type == 2">微信</text>提现失败</text>
					<text style="color: #ecd4b4;font-size: 32rpx;font-weight: 600"> ￥{{item.amount || ''}}</text>
				</view>
				<view style="color: #999999;font-size: 28rpx;">
					<view style="margin-bottom: 8rpx" v-if="item.type == 1"> 支付宝账号：{{item.accountName || ''}}</view>
					<view style="margin-bottom: 8rpx" v-if="item.type == 1"> 支付宝姓名：{{item.accountNumber || ''}}</view>
					<view style="margin-bottom: 8rpx"> 提现时间：{{item.createTime || ''}}</view>
					<view style="margin-bottom: 8rpx" v-if="item.state==1">成功时间 {{item.outAt || ''}}</view>
					<view style="margin-bottom: 8rpx;color: #e10a07" v-if="item.state==-1">{{item.refund}}</view>
				</view>
			</view>
		</view>
		<empty v-if="list.length === 0" contont="暂无提现记录"></empty>
		<up-loadmore :status="status" v-if="list.length>0" />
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
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	const list = reactive([]);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	onLoad(option => {
		getList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getList();
		}
	});
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId')
		}
		uni.showLoading({
			title: '加载中'
		})
		proxy.$http.postJson('/app/withdrawal/page', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading();
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					list.splice(0, list.length, ...res.data.records);
				} else {
					list.push(...res.data.records);
				}
			}
		})
	};
</script>

<style lang='scss'>
	page {
		background: #F5F5F5;
	}

	.item {
		background: #FFFFFF;
		padding: 32rpx;
		margin: 32rpx;
		font-size: 28rpx;
		/* box-shadow: 7px 9px 34px rgba(0, 0, 0, 0.1); */
		border-radius: 16rpx;
	}
</style>