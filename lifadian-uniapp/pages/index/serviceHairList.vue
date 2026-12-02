<template>
	<view>
		<view class="searchBox">
			<up-input placeholder="输入你想搜索的内容" prefixIcon="search" prefixIconStyle="font-size: 22px;color: #909399;"
				customStyle="background-color:#FAFAFA;width:calc(100% - 60rpx);margin:auto;color:#ACACAC;height:70rpx;padding-left:30rpx;"
				shape="circle" border="none" v-model="hairdresserName" @confirm="confirmSearch" @change="change"></up-input>
		</view>
		<view class="container_box">
			<view class="list_cont flex align-center justify-between" v-for="item,index in hairList" :key="index">
				<view class="flex align-center">
					<image :src="item.img?item.img:'/static/logo.png'" mode="aspectFill"
						style="width: 120rpx;height: 120rpx;border-radius: 50%;margin-right: 10rpx;"></image>
					<view class="">
						<view class="text-cut" style="width: 100%;">{{item.name}}</view>
						<view class="f24 mainColor" style="font-weight: 500;" v-if="item.appointmentTime">
							最早可约{{item.appointmentTime||''}}</view>
						<view class="c99 f24 text-cut">作品 <text
								style="color: #333333;font-weight: 500;">{{item.productionCount?item.productionCount:'0'}}</text>
						</view>
					</view>
				</view>
				<view class="">
					<view class="yuyBtn"
						@click="routerGo('/subpackage/fuwuDetail/index?serviceId='+serviceId+'&shopId='+item.shopId+'&hairdresserId='+item.id)">
						预约</view>
					<view class="f24 c99 text-center">{{item.appointmentCount || '0'}}人预约过</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="hairList.length>0" />
			<empty v-if="hairList.length==0"></empty>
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


	const confirmSearch = (e) => {
		if (e.length > 0) {
			hairdresserName.value = e
			getHairList()
		}
	};

	const change = (e) => {
		if (e.length == 0) {
			hairdresserName.value = ''
			getHairList()
		}
	};

	const hairList = reactive([]);
	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const hairdresserName = ref(''); //搜索发型师名称
	// 获取当前服务类型的所有发型师
	const getHairList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			itemId: serviceId.value
		}
		proxy.$http.postJson('/app/hairdresser/pageByItem', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					hairList.splice(0, hairList.length, ...res.data.records);
				} else {
					hairList.push(...res.data.records);
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}



	const routerGo = (url) => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.navigateTo({
			url: url
		})
	};

	const serviceId = ref(''); //服务类型ID
	const shopId = ref(''); //店铺ID
	onLoad(option => {
		if (option.serviceId) {
			serviceId.value = option.serviceId
			getHairList()
		}
		if (option.shopId) {
			shopId.value = option.shopId
		}
	});
	onShow(() => {

	});
	onPullDownRefresh(() => {
		page.value = 1;
		getShopList();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getShopList();
		}
	});
</script>

<style lang="scss" scoped>
	.searchBox {
		background-color: #FFFFFF;
		width: 100%;
		padding-bottom: 25rpx;
		position: fixed;
		/* #ifndef MP-WEIXIN */
		top: 0rpx;
		/* #endif */
		padding-top: 20rpx;
		z-index: 99;
	}

	.yuyBtn {
		color: #FFFFFF;
		background-color: #E3193F;
		width: 148rpx;
		height: 68rpx;
		text-align: center;
		line-height: 68rpx;
		font-size: 26rpx;
		border-radius: 68rpx;
		margin-bottom: 10rpx;
	}

	.container_box {
		position: absolute;
		top: 8%;
		width: 100%;
		padding-bottom: 100rpx;
	}

	.list_cont {
		background-color: #FFFFFF;
		border-radius: 24rpx;
		width: calc(100% - 120rpx);
		margin: auto;
		padding: 30rpx 30rpx;
		margin-bottom: 20rpx;

		image {
			display: block;
		}

		// margin-top: 20rpx;
	}
</style>