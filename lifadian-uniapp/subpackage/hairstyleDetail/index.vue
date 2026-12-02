<template>
	<view class="">
		<view class="swiperBox">
			<!-- <up-swiper :list="list1" height="240"></up-swiper> -->
			<image :src="hairdresserInfo.avatar?hairdresserInfo.avatar:'/static/logo.png'" mode="aspectFill"
				style="width: 100%;height: 500rpx;display: block;"></image>
		</view>
		<view class="bg padding ">
			<view class="text-bold f36">{{hairdresserInfo.name||'发型师'}}</view>
			<view class="flex flex-wrap align-center margin-top-xs" v-if="hairdresserInfo&&hairdresserInfo.tag">
				<template v-for="item in hairdresserInfo.tag.split(',')">
					<view class="tag">{{item}}</view>
				</template>
			</view>
			<view class="margin-top-xs">
				<text class="f26">简介：</text><text class="f26 c99">{{hairdresserInfo.description || '暂无'}}</text>
			</view>
			<view style="border-top: 1rpx solid #E6E6E6;margin: 20rpx 0;"></view>
			<view class="flex align-center justify-between" style="align-items: center;margin-top: 30rpx;" @click="bindGps()">
				<view class="flex" style="width: 100%;">
					<image src="/static/image/icon/dingwei.png" mode="" style="width: 32rpx;height: 32rpx;margin-right: 8rpx;">
					</image>
					<view class="f26 c99" style="width: 80%;">
						{{storeInfo.province||''}}{{storeInfo.city||''}}{{storeInfo.district||''}}{{storeInfo.address||''}}{{storeInfo.name||''}}
					</view>
				</view>
				<u-icon name="arrow-right" color="#000000" size="11"></u-icon>
			</view>
		</view>
		<view class="bg">
			<view class="bg tabList margin-top-sm padding-bottom-xs">
				<up-tabs :list="tabList" @click="clickTab" :scrollable="false" lineColor="#202020" :activeStyle="{
				    color: '#333333',
				    fontWeight: '500',
				}" :inactiveStyle="{
				    color: '#999999',
				    fontSize: '28rpx'
				}"></up-tabs>
			</view>

			<template v-if="tabIndex == 0">
				<view class="container_list">
					<view class="list_item" style="background-color: #f7f7f7;" v-for="(item,index) in productionList"
						:key="index">
						<template v-if="item.img">
							<image :src="item.img?item.img.split(',')[0]:'/static/logo.png'" mode="aspectFill"
								style="width: 333rpx;height: 333rpx;display: block;" @click="previewImage(item.img,0)">
							</image>
						</template>
						<view class="text-bold padding-sm">{{item.title}}</view>
					</view>
				</view>
				<up-loadmore :status="status" v-if="productionList.length>0" />
				<empty v-if="productionList.length==0"></empty>
			</template>
			<view class="container_list" style="display: block;" v-if="tabIndex == 1">
				<view class="list_cont flex align-center justify-between" style="background-color: #f7f7f7;"
					v-for="item,index in serviceList" :key="index">
					<image :src="item.img?item.img:'/static/logo.png'" mode="aspectFill"
						style="width: 160rpx;height: 160rpx;border-radius: 24rpx;"></image>
					<view class="" style="width: calc(100% - 178rpx);">
						<view class="flex align-center justify-between" style="width: 100%;">
							<view style="width: 80%;">
								<view class="text-cut" style="width: 100%;">{{item.name || '暂无'}}</view>
								<view class="f24 margin-top-xs" v-if="item.itemDuration">服务时长{{item.itemDuration}}min</view>
							</view>
							<view class="yuyBtn"
								@click="routerGoRe('/subpackage/fuwuDetail/index?serviceId='+item.id+'&shopId='+item.shopId+'&hairdresserId='+hairdresserInfo.id)">
								预约</view>
						</view>
						<view class="c99 f22 text-cut margin-top-xs" style="width: 95%;" v-if="item.description">
							{{item.description}}</view>
						<view class="flex align-center" style="align-items: baseline;">
							<view class="text-bold mainColor">￥{{item.price||'0'}}</view>
							<view class="vipbox">
								<view class="cFF padding-lr-xs"
									style="background: linear-gradient(122deg, #1F1F1F 0%, #6B696C 46%, #0C0304 100%);border-radius: 4rpx;">
									VIP
								</view>
								<view class=" text-bold" style="padding: 0 8rpx;">￥{{item.vipPrice||'0'}}</view>
							</view>
						</view>
					</view>
				</view>
				<up-loadmore :status="status" v-if="serviceList.length>0" />
				<empty v-if="serviceList.length==0"></empty>
			</view>

			<view class="flex align-center justify-between f26 text-heavy" style="margin: 20rpx 30rpx;"
				v-if="tabIndex == 2&&evaluateList.length > 0"
				@click="routerGo('/subpackage/hairstyleDetail/evaluateList?hairdresserId='+id)">
				<view class="">评价({{evaluateList.length}})</view>
				<view class="f26 c99 flex align-center ">
					<view class="margin-right-xs">查看全部</view>
					<u-icon name="arrow-right" color="#666666" size="11"></u-icon>
				</view>
			</view>
			<view class="container_list" v-if="tabIndex == 2&&evaluateList.length > 0">
				<view class="commitList margin-bottom-sm" style="background-color: #f7f7f7;" v-for="item,index in evaluateList"
					:key="index">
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
							v-for="img,imgIndex in item.img.split(',')" @click="previewImage(item.img,index)"></image>
					</view>
					<view class="f26 c99 margin-tb-xs">{{item.createTime||''}}</view>
				</view>
				<!-- <up-loadmore :status="status" v-if="evaluateList.length>0" /> -->
			</view>
			<empty v-if="tabIndex == 2&&evaluateList.length==0"></empty>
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
	import index from '../../uni_modules/uview-plus';
	const {
		proxy
	} = getCurrentInstance();
	const tabList = reactive([{
			name: '作品展示'
		},
		{
			name: '服务项目'
		},
		{
			name: '客户评价'
		}
	]);

	const hairdresserInfo = reactive({}); //发型师详细信息
	// 获取发型师详细信息
	const getHairInfo = () => {
		let data = {
			id: id.value
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson('/app/hairdresser/info', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				Object.assign(hairdresserInfo, res.data)
				getStoreInfo()
				getProductionList()
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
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
	const serviceList = reactive([]);
	// 获取发型师绑定的服务项目
	const getServiceList = () => {
		uni.showLoading({
			title: '加载中...'
		})
		let data = {
			page: page.value,
			limit: limit.value,
			hairdresserId: id.value
		}
		proxy.$http.postJson('/app/hairdresserItem/page', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					serviceList.splice(0, serviceList.length, ...res.data.records);
				} else {
					serviceList.push(...res.data.records);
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

	const productionList = reactive([]);
	// 发型师作品
	const getProductionList = () => {
		uni.showLoading({
			title: '加载中...'
		})
		let data = {
			page: page.value,
			limit: limit.value,
			hairdresserId: id.value
		}
		proxy.$http.postJson('/app/production/page', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					productionList.splice(0, productionList.length, ...res.data.records);
				} else {
					productionList.push(...res.data.records);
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

	const evaluateList = reactive([]);
	// 获取理发师评价列表
	const getEvaluateList = () => {
		uni.showLoading({
			title: '加载中...'
		})
		let data = {
			page: page.value,
			limit: 3,
			hairdresserId: id.value
		}
		proxy.$http.postJson('/app/evaluate/page', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				evaluateList.splice(0, evaluateList.length, ...res.data.records);
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const storeInfo = reactive({});
	// 获取店铺信息
	const getStoreInfo = () => {
		let data = {
			shopId: hairdresserInfo.shopId
		}
		proxy.$http.postJson('/app/shopInfo/info', data).then(res => {
			if (res.code == 0) {
				Object.assign(storeInfo, res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	// 导航
	const bindGps = () => {
		uni.openLocation({
			latitude: storeInfo.lat - 0, //要去的纬度-地址       
			longitude: storeInfo.lng - 0, //要去的经度-地址
			name: storeInfo.name, //地址名称
			address: storeInfo.name, //详细地址名称
			success: function() {
				console.log('导航成功');
			},
			fail: function(error) {
				console.log(error)
			}
		});
	};



	const tabIndex = ref(0);
	const clickTab = (item) => {
		tabIndex.value = item.index
		page.value = 1
		status.value = 'loadmore'
		if (tabIndex.value == 0) {
			getProductionList()
		} else if (tabIndex.value == 1) {
			getServiceList()
		} else {
			getEvaluateList()
		}
		console.log(tabIndex, "tabIndex")
	};
	const routerGo = (url) => {
		uni.navigateTo({
			url
		})
	};
	const routerGoRe = (url) => {
		uni.redirectTo({
			url
		})
	};

	const id = ref(''); //发型师id
	onLoad(option => {
		if (option.id) {
			id.value = option.id
			getHairInfo()
		}
	});
	onShow(() => {

	});
	onPullDownRefresh(() => {
		page.value = 1;
		if (tabIndex.value == 0) {
			getProductionList()
		} else if (tabIndex.value == 1) {
			getServiceList()
		}
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			if (tabIndex.value == 0) {
				getProductionList()
			} else if (tabIndex.value == 1) {
				getServiceList()
			} else {
				getEvaluateList()
			}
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
		background-color: #f3f3f3;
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

	.bg {
		background-color: #FFFFFF;
	}

	.swiperBox {
		width: 100%;
	}

	.vipbox {
		width: max-content;
		background-color: #F1E0CE;
		display: flex;
		align-items: center;
		border-radius: 4rpx;
		height: 28rpx;
		font-size: 20rpx;
		margin-left: 10rpx;
	}
</style>