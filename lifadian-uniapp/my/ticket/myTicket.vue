<template>
	<view>
		<!-- <u-navbar back-text="优惠券"></u-navbar> -->
		<view class="flex align-center justify-between  bg padding">
			<view v-for="(item, index) in list" :key="index" :class="tabIndex == index ? 'active' : ''"
				@click="change(item,index)">
				{{ item.name }}
			</view>
		</view>
		<!-- <up-checkbox-group @change="checkboxGroupChange" v-if="tabIndex == 1000">
			<up-checkbox @change="checkboxChange" shape="circle" v-model="item.checkbox" v-for="(item, index) in ticketList"
				:key="index" :name="item.name" active-color="#FD3C44">
				<view class="flex align-start justify-between" style="width: 100%;">
					<view>
						<view style="color: #000000;font-size: 30rpx;">{{ item.couponName }}</view>
						<view style="color: #999999;font-size: 24rpx;margin-top: 10rpx;" v-if="item.expirationTime">
							有效期至{{ item.expirationTime }}</view>
						<view style="color: #999999;font-size: 24rpx;margin-top: 10rpx;" v-else>永久有效</view>
					</view>
					<view style="color: #FD3C44;font-size: 30rpx;">¥<text
							style="font-size: 48rpx;font-weight: bold;">{{item.amount}}</text></view>
				</view>
				<view style="width: 100%;border-top:1rpx dashed #E6E6E6;margin: 30rpx 0rpx;"></view>
				<view class="flex align-center justify-between">
					<view v-if="item.minAmount">满{{ item.minAmount }}元可用</view>
					<view v-else>无门槛使用</view>
				</view>
			</up-checkbox>
		</up-checkbox-group> -->
		<view v-if="ticketList&&ticketList.length > 0">
			<view class="listbox" v-for="(item, index) in ticketList" :key="index">
				<view class="flex align-start justify-between" style="width: 100%;">
					<view>
						<view style="color: #000000;font-size: 30rpx;">{{ item.couponName }}</view>
						<view style="color: #999999;font-size: 24rpx;margin-top: 10rpx;" v-if="item.expireTime">
							有效期至{{ item.expireTime }}</view>
						<view style="color: #999999;font-size: 24rpx;margin-top: 10rpx;" v-else>永久有效</view>
					</view>
					<view style="color: #FD3C44;font-size: 30rpx;">¥<text
							style="font-size: 48rpx;font-weight: bold;">{{ item.amount }}</text></view>
				</view>
				<view style="width: 100%;border-top:1rpx dashed #E6E6E6;margin: 30rpx 0rpx;"></view>
				<view class="flex align-center justify-between">
					<view v-if="item.minAmount">满{{ item.minAmount }}元可用</view>
					<view v-else>无门槛使用</view>
					<view class="btn" @click="noShiyong(item)" v-if="item.status == 0 && couponId == item.id">取消使用</view>
					<view class="btn" @click="shiyong(item)" v-if="item.status == 0 && couponId != item.id">立即使用</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="ticketList.length>0" />
		</view>

		<empty v-if="ticketList.length == 0"></empty>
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
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	const list = ref([{
		id: 0,
		name: '可使用'
	}, {
		id: 1,
		name: '已使用'
	}, {
		id: 2,
		name: '已失效'
	}]);
	const tabIndex = ref(0);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	// 商品金额
	const price = ref(0);
	// 已选优惠券id
	const couponId = ref('');
	const couponStatus = ref(0);


	onLoad(option => {
		if (option.price) {
			price.value = option.price
		}
		if (option.couponId) {
			couponId.value = option.couponId
		}
		getList()
	});
	const change = (item, index) => {
		tabIndex.value = index
		couponStatus.value = item.id
		ticketList.splice(0, ticketList.length, []);
		page.value = 1
		getList()
	};
	const shiyong = (item) => {
		if (price.value > 0) {
			if (price.value < item.minAmount) {
				uni.showToast({
					title: '未达到优惠券满减金额',
					icon: 'none'
				})
			} else {
				uni.$emit('getDiscountId', {
					discountId: item.id,
					price: item.amount
				})
				uni.navigateBack()
			}
		} else {
			uni.switchTab({
				url: '/pages/index/index'
			})
		}
	};
	const noShiyong = (item) => {
		uni.$emit('getDiscountId', {
			discountId: '',
			price: ''
		})
		uni.navigateBack()
	};


	const ticketList = reactive([]);
	// 获取优惠券列表
	const getList = async () => {
		const data = {
			page: page.value,
			limit: limit.value,
			status: couponStatus.value,
			userId:uni.getStorageSync('userId')
		};
		uni.showLoading({
			title: '加载中...'
		});
		try {
			const res = await proxy.$http.postJson('/app/userCoupon/page', data);
			uni.hideLoading();
			if (res.code === 0) {
				totalPages.value = res.data.pages;
				status.value = page.value < totalPages.value ? 'loadmore' : 'nomore';
				if (page.value == 1) {
					ticketList.splice(0, ticketList.length, ...res.data.records);
				} else {
					ticketList.push(...res.data.records);
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				});
			}
		} catch (error) {
			uni.hideLoading();
			uni.showToast({
				title: res.msg,
				icon: 'none',
				duration: 2000
			});
			console.error('请求出错:', error);
		}
	};




	// const getList = () => {
	// 	let data = {
	// 		page: page.value,
	// 		limit: limit.value,
	// 		status: couponStatus.value
	// 	}
	// 	uni.showLoading({
	// 		title: '加载中...'
	// 	})
	// 	proxy.$http.postJson('/app/userCoupon/page', data).then(res => {
	// 		uni.hideLoading()
	// 		if (res.code == 0) {
	// 			if (res.data.records) {
	// 				totalPages.value = res.data.pages;
	// 				if (page.value < totalPages.value) {
	// 					status.value = 'loadmore';
	// 				} else {
	// 					status.value = 'nomore';
	// 				}
	// 				if (page.value === 1) {
	// 					ticketList.splice(0, ticketList.length, ...res.data.records);
	// 				} else {
	// 					ticketList.push(...res.data.records);
	// 				}
	// 			}
	// 		} else {
	// 			uni.showToast({
	// 				title: res.msg,
	// 				icon: 'none',
	// 				duration: 2000
	// 			})
	// 		}
	// 	})
	// };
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
</script>
<style lang="scss">
	page {
		background: #F5F5F5;
	}

	.centre uni-image {
		height: 400rpx;
	}

	:deep(.u-checkbox-group) {
		width: 100%;
	}

	:deep(.u-checkbox) {
		background: #fff;
		width: calc(100% - 60rpx) !important;
		margin: 20rpx auto;
		border-radius: 20rpx;
	}

	:deep(.u-checkbox__label) {
		width: 100%;
		padding-bottom: 20rpx;
	}

	:deep(.u-checkbox__icon-wrap) {
		margin: 0 15rpx;
	}

	.bg {
		background: #ffffff;
	}

	.active {
		color: #E3193F;
		font-size: 32rpx;
		font-weight: bold;
	}

	.listbox {
		margin: 30rpx;
		background: #FFFFFF;
		border-radius: 8rpx;
		padding: 30rpx;
	}

	.btn {
		color: #FD3C44;
		border: 1rpx solid #FD3C44;
		border-radius: 55rpx;
		padding: 8rpx 25rpx;
		font-size: 28rpx;
	}
</style>