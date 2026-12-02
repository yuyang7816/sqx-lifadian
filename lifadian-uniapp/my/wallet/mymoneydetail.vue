<template>
	<view>
		<view style="text-align: left;padding-bottom: 10rpx;" v-if="list.length > 0">
			<view v-for="(item, index) in list" :key="index" class="item">
				<view v-if="shopView == 'true'">
					<view style="color: #999999;font-size: 28rpx;">
						<view class="flex align-center" style="margin-bottom: 8rpx">
							{{item.title || ''}}
						</view>
						<view class="flex align-center" style="margin-bottom: 8rpx">{{item.content || ''}}</view>
						<view style="margin-bottom: 8rpx"> 创建时间：{{item.createTime.replace(/T/g," ") || ''}}</view>
						<view style="margin-bottom: 8rpx;text-align: right;">
							<view class="f38 text-bold">{{item.direction==1?'+':'-'}}￥{{item.amount}}</view>
						</view>
					</view>
				</view>
				<view v-else>
					<view style="color: #999999;font-size: 28rpx;">
						<view class="flex align-center" style="margin-bottom: 8rpx">
							{{item.title || ''}}
						</view>
						<view class="flex align-center" style="margin-bottom: 8rpx">{{item.content || ''}}</view>
						<view style="margin-bottom: 8rpx"> 创建时间：{{item.createTime.replace(/T/g," ") || ''}}</view>
						<view style="margin-bottom: 8rpx;text-align: right;">
							<view class="f38 text-bold">{{item.type==1?'+':'-'}}￥{{item.money}}</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<empty v-if="list.length == 0" contont="暂无明细"></empty>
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
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const shopView = ref(false);
	onLoad(option => {
		if (option.shopView) {
			shopView.value = option.shopView
		}
		getList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			getList();
		}
	});
	const copyClick = (title) => {
		uni.setClipboardData({
			data: title,
			success: function(res) {
				uni.showToast({
					title: "复制成功",
					icon: 'none',
				});
			},
		});
	};
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			shopId: uni.getStorageSync('shopId'),
		}
		if (shopView.value == 'true') {
			proxy.$http.postJson('/app/shopWalletTransaction/page', data).then(res => {
				if (res.code === 0) {
					pages.value = res.data.totalPage
					if (page.value === 1) {
						list.splice(0, list.length, ...res.data.records);
						console.log(list.value)
					} else {
						list.push(...res.data.records)
					}
				}
				uni.stopPullDownRefresh();
				uni.hideLoading();
			});
		} else {
			proxy.$http.get('/app/wallet/fundDetail', data).then(res => {
				if (res.code === 0) {
					pages.value = res.data.totalPage
					if (page.value === 1) {
						list.splice(0, list.length, ...res.data.records);
						console.log(list.value)
					} else {
						list.push(...res.data.records)
					}
				}
				uni.stopPullDownRefresh();
				uni.hideLoading();
			});
		}
		proxy.$http.get(url, data).then(res => {
			if (res.code === 0) {
				res.data.records.map(item => {
					if ((item.title).indexOf('订单') != -1) {
						item.show = true
					} else {
						item.show = false
					}
				})
				pages.value = res.data.totalPage
				if (page.value === 1) {
					list.splice(0, list.length, ...res.data.records);
					console.log(list.value)
				} else {
					list.push(...res.data.records)
				}
			}
			uni.stopPullDownRefresh();
			uni.hideLoading();
		});
	};
</script>

<style lang="less">
	page {
		background: #FFFFFF;
	}

	.tui-tab-item-title {
		// color: #ffffff;
		font-size: 30rpx;
		height: 80rpx;
		line-height: 80rpx;
		flex-wrap: nowrap;
		white-space: nowrap;
	}

	.tui-tab-item-title-active {
		border-bottom: 1px solid #557EFD;
		color: #557EFD;
		font-size: 32rpx;
		font-weight: bold;
		border-bottom-width: 6rpx;
		text-align: center;
	}

	.item {
		background: #FFFFFF;
		padding: 32rpx;
		margin: 32rpx;
		font-size: 28rpx;
		box-shadow: 7px 9px 34px rgba(0, 0, 0, 0.1);
		border-radius: 16rpx;
	}
</style>