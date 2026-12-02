<template>
	<view>
		<view class="tabList">
			<up-tabs :list="tabList" @click="click" :scrollable="false" lineColor="#333333" :activeStyle="{
		        color: '#333333',
		        fontWeight: '500',
						fontSize: '30rpx'
		    }" :inactiveStyle="{
		        color: '#999999',
		        fontSize: '30rpx'
		    }" :current="tabIndex"></up-tabs>

		</view>
		<view class="swiperBox">
			<!-- <up-swiper :list="list1" height="271"></up-swiper> -->
			<image src="/my/static/ulk.png" mode="" style="width: 100%;height: 300px;"></image>
		</view>
		<view class="flex flex-wrap justify-between align-center" v-if="ucardList.length > 0"
			style="width: calc(100% - 60rpx);margin: auto;">
			<view class="ticketList" v-for="item,index in ucardList" :key="index"
				@click="tabIndex == 0?routerGo('/my/uGiftCard/uCardDeatil?id='+item.id):selThisCard(item)">
				<view class="tag">{{cardStatusText(item.status)}}</view>
				<view class="">
					<view class="list_image">
						<image :src="item.img?item.img:'/static/logo.png'" mode=""></image>
					</view>
					<view class="f24 text-center padding-tb-sm">{{item.name}}</view>
				</view>
			</view>
		</view>
		<up-loadmore :status="status" v-if="ucardList.length>0" />
		<empty v-if="ucardList.length==0"></empty>

		<!-- 绑定或赠送弹框 -->
		<up-popup :show="show" @close="show = false" :closeable="true" round="12">
			<view>
				<view class="padding-tb text-center text-bold">赠送</view>
				<view class="">
					<input type="number" class="input-box" placeholder="请输入领取人的手机号" maxlength="11" v-model="targetId" />
				</view>
				<view class="zhuanzBtn" @click="zengsong">确认赠送</view>
			</view>
		</up-popup>
		<!-- U礼卡详情弹窗 -->
		<up-popup :show="detailShow" mode="center" @close="detailShow = false" round="12" :closeable="true">
			<view class="padding">
				<view class="padding-top-xl">
					<image :src="cardInfo.img?cardInfo.img:'/static/logo.png'" mode=""></image>
				</view>
				<view class="flex align-center justify-between f28 text-heavy">
					<view class="padding-tb-sm text-center">{{cardInfo.name}}</view>
					<view class="">余额：￥{{cardInfo.balance}}</view>
				</view>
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
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const tabList = reactive([{
			name: '购买U礼卡'
		},
		{
			name: '我的U礼卡'
		}
	]);

	const show = ref(false);

	// 总页数
	const totalPages = ref(1);
	// 页数
	const page = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	const ucardList = reactive([]);
	// 获取可购买的U礼卡列表和已购买的列表
	const getUcardList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
		}
		let url = '';
		if (tabIndex.value == 0) {
			url = '/app/card/page'
		} else {
			url = '/app/userCard/page'
			data.userId = uni.getStorageSync('userId')
		}
		uni.showLoading({
			title: '加载中...'
		})
		proxy.$http.postJson(url, data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				totalPages.value = res.data.pages;
				if (page.value < totalPages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					ucardList.splice(0, ucardList.length, ...res.data.records);
				} else {
					ucardList.push(...res.data.records);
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

	const cardStatusText = (val) => {
		switch (val) {
			case 1:
				return '未绑定';
			case 2:
				return '已绑定';
			case 3:
				return '已赠送';
			case 4:
				return '已赠送';
		}
	};

	const detailShow = ref(false);
	const targetId = ref('');
	const cardInfo = reactive({});
	// 选择卡片
	const selThisCard = (item) => {
		Object.assign(cardInfo, item)
		console.log(cardInfo, "cardInfocardInfo")
		if (choose.value == true) { //从支付页面跳转选择卡片支付选择已绑定的卡片
			if (item.status == 1) { //未绑定先绑定或赠送
				uni.showModal({
					title: '提示',
					content: '选择绑定当前账号或赠送他人',
					confirmText: "绑定",
					confirmColor: "#E3193F",
					cancelColor: "#333333",
					cancelText: "赠送",
					success: function(res) {
						if (res.confirm) {
							proxy.$http.postJson('/app/userCard/bind', {
								cardId: item.id
							}).then(res => {
								if (res.code == 0) {
									uni.showToast({
										title: '绑定成功',
										icon: 'none'
									})
									setTimeout(() => {
										getUcardList()
									}, 1000)
								} else {
									uni.showToast({
										title: res.msg,
										icon: 'none',
										duration: 2000
									})
								}
							})
						} else {
							show.value = true
						}
					}
				})
			} else if (item.status == 2) {
				const isSel = String(cardId.value) === String(item.id);
				console.log(isSel, "isSelisSel")
				if (isSel || item.balance > 0) {
					let cardInfo = isSel ? null : item;
					uni.$emit('getCardInfo', cardInfo);
					uni.navigateBack();
				} else {
					uni.showToast({
						title: '当前卡片余额不足,请重新选择',
						icon: 'none'
					})
				}
			} else {
				uni.showToast({
					title: '当前卡片不可用,请重新选择',
					icon: 'none'
				})
			}
		} else { //未绑定的卡-----选择绑定或赠送
			if (item.status == 1) {
				uni.showModal({
					title: '提示',
					content: '选择绑定当前账号或赠送他人',
					confirmText: "绑定",
					confirmColor: "#E3193F",
					cancelColor: "#333333",
					cancelText: "赠送",
					success: function(res) {
						if (res.confirm) {
							proxy.$http.postJson('/app/userCard/bind', {
								cardId: item.id
							}).then(res => {
								if (res.code == 0) {
									uni.showToast({
										title: '绑定成功',
										icon: 'none'
									})
									setTimeout(() => {
										getUcardList()
									}, 1000)
								} else {
									uni.showToast({
										title: res.msg,
										icon: 'none',
										duration: 2000
									})
								}
							})
						} else {
							show.value = true
						}
					}
				})
			} else if (item.status == 3) {
				uni.showToast({
					title: '当前卡片已赠送给他人,记得提醒他领取哦~',
					icon: 'none',
					duration: 2000
				})
			} else if (item.status == 2) {
				detailShow.value = true
			}
		}
	};

	// 赠送U礼卡
	const zengsong = () => {
		if (!targetId.value) {
			uni.showToast({
				title: '请输入领取人的手机号',
				icon: 'none'
			})
			return
		}
		if (targetId.value.length != 11) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			})
			return
		}
		let data = {
			id: cardInfo.id,
			targetId: targetId.value
		}
		proxy.$http.postJson('/app/userCard/give', data).then(res => {
			show.value = false
			if (res.code == 0) {
				uni.showToast({
					title: '赠送成功,记得提醒他领取哦~',
					icon: 'none'
				})
				setTimeout(() => {
					getUcardList()
					targetId.value = null
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};

	const tabIndex = ref(0);
	const click = (item) => { //顶部tab点击
		tabIndex.value = item.index
		page.value = 1
		ucardList.splice(0, ucardList.length, []);
		getUcardList()
	};
	const choose = ref(false);
	const cardId = ref(null);
	onLoad(option => {
		if (option.index) {
			tabIndex.value = option.index
		}
		if (option.choose) {
			choose.value = true
		}
		if (option.cardId) {
			cardId.value = option.cardId
		}
		getUcardList()
	});
	onShow(() => {

	});
	onPullDownRefresh(() => {
		page.value = 1;
		getUcardList();
	});
	onReachBottom(() => {
		if (page.value < totalPages.value) {
			page.value += 1
			status.value = 'loading';
			getUcardList();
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

	:deep(.u-popup__content__close) {
		// position: absolute;
		// left: 44% !important;
		// right: 50% !important;
		// margin: auto;
		// margin-top: 80px;
	}

	.zhuanzBtn {
		background-color: #E3193F;
		color: #FFFFFF;
		text-align: center;
		width: 92%;
		height: 70rpx;
		line-height: 70rpx;
		border-radius: 35rpx;
		margin: 50rpx auto;

	}

	.input-box {
		background-color: #EAF0F8;
		border-radius: 12rpx;
		width: 88%;
		height: 80rpx;
		margin: auto;
		padding-left: 30rpx;
	}

	.tag {
		background-color: rgba(225, 225, 225, 0.85);
		position: absolute;
		top: 0;
		right: 0;
		z-index: 11;
		color: #242323;
		font-weight: 500;
		padding: 4rpx 10rpx;
		font-size: 26rpx;
	}

	.list_image {
		width: 100%;
		height: 230rpx;

		image {
			width: 100%;
			height: 100%;
		}
	}

	.swiperBox {
		margin-top: 88rpx;
		padding-top: 8rpx;
	}

	.ticketList {
		background-color: #FFFFFF;
		width: calc((100%/2) - 15rpx);
		border-radius: 16rpx;
		margin-bottom: 30rpx;
		overflow: hidden;
		position: relative;
	}

	// .ticketList:nth-last-child(-n+2) {
	// 	margin-bottom: 0 !important;
	// }

	.useBtn {
		color: #FF130A;
		border: solid #FF130A 1rpx;
		border-radius: 24rpx;
		font-size: 24rpx;
		width: 128rpx;
		height: 48rpx;
		text-align: center;
		line-height: 48rpx;
	}

	.tabList {
		position: fixed;
		top: 0;
		width: 100%;
		background-color: #FFFFFF;
		z-index: 99;
	}
</style>