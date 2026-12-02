<template>
	<view class="">
		<view class="fixedBox">
			<scroll-view scroll-x="true" class="scroll-view_H">
				<view class="flex align-center justify-between ">
					<view class="" :class="tabIndex == index?'tab_item_back':(item.hasAppointment == true?'tab_aic':'tab_item_')"
						@click="changeTabIndex(index)" v-for="item,index in dateList" :key="index">
						<view class="">{{item.weekday}}</view>
						<view class="">{{item.displayDate}}</view>
					</view>
				</view>
			</scroll-view>
		</view>

		<view class="container_list">
			<view class="list_cont flex align-center flex-wrap">
				<view class="list_cont_item" v-for="item,index in timePeriod" :key="index"
					:class="item.busy == true?'list_cont_item_aic':'list_cont_item'" @click="changeTimeIndex(index)">
					<view class="margin-top-sm">{{item.startTime.slice(0,5)}}</view>
					<view class="">|</view>
					<view class="margin-bottom-sm">{{item.endTime.slice(0,5)}}</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance,
		computed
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
	import config from '@/common/config.js';

	const timePeriod = reactive([]);
	const getTimeList = () => {
		uni.showLoading({
			title: "加载中..."
		})
		proxy.$http.postJson('/app/hairdresser/busyHour', {
			hairdresserId: hairdresserId.value,
		}).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				timePeriod.splice(0, timePeriod.length, ...res.data.dayBusyInfos[0].timeSlots)
				dateList.splice(0, dateList.length, ...res.data.dayBusyInfos.map(item => {
					const dateStr = item.date;
					const date = new Date(dateStr);

					// 获取月和日（不补零）
					const month = date.getMonth() + 1; // getMonth() 返回 0-11
					const day = date.getDate();
					const formattedDate = `${month}月${day}日`;

					// 获取星期几
					const weekday = weekDays[date.getDay()];

					return {
						...item,
						displayDate: formattedDate, // 如：2月3日
						weekday: weekday // 如：星期二
					};
				}))
				console.log(dateList, "dateListdateList")
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	const tabIndex = ref(0);
	const changeTabIndex = (index) => {
		tabIndex.value = index
	};

	const timeIndex = ref(0);
	const changeTimeIndex = (index) => {
		timeIndex.value = index
	};


	// 星期映射（getDay() 返回 0 表示周日）
	const weekDays = ['周日', '周一', '周二', '周三', '周四', '周五', '周六']
	// 7天
	const dateList = reactive([])





	// const generateNext7Days = () => {
	// 	const today = new Date()
	// 	const list = []

	// 	for (let i = 0; i < 7; i++) {
	// 		// 创建新日期：今天 + i 天
	// 		const date = new Date(today)
	// 		date.setDate(today.getDate() + i)

	// 		// 获取年月日
	// 		const year = date.getFullYear()
	// 		const month = date.getMonth() + 1 // 月份从0开始
	// 		const day = date.getDate()

	// 		// 星期几
	// 		const weekIndex = date.getDay()
	// 		const week = weekDays[weekIndex]

	// 		// 格式化
	// 		const fullDate = ` ${year}-${month}-${day}`
	// 		const monthDay = ` ${month}月${day}日`

	// 		list.push({
	// 			week,
	// 			monthDay,
	// 			fullDate,
	// 			dateObj: date, // 可选：保留原始 Date 对象
	// 			status: Math.floor(Math.random() * 2)
	// 		})
	// 	}
	// 	dateList.splice(0, dateList.length, ...list);
	// 	console.log(dateList, "dateListdateList")
	// };

	const routerGo = (url) => {
		uni.navigateTo({
			url
		})
	};

	const hairdresserId = ref('');
	onLoad((option) => {
		hairdresserId.value = option.hairdresserId
		// generateNext7Days()
		getTimeList()
	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #F2F2F2;
	}

	.list_cont_item {
		text-align: center;
		width: 121rpx;
		border-radius: 15rpx;
		background-color: #F7F7F7;
		margin-right: 15rpx;
		margin-bottom: 15rpx;
		font-size: 22rpx;
		border: solid 1rpx #F7F7F7;
	}

	.list_cont_item_aic {
		text-align: center;
		width: 121rpx;
		border-radius: 15rpx;
		background-color: #FFEFF2;
		margin-right: 15rpx;
		margin-bottom: 15rpx;
		font-size: 22rpx;
		color: #FF224C;
		border: solid 1rpx #FF224C;
	}

	.list_cont_item:nth-child(5n) {
		margin-right: 0 !important;
	}

	.scroll-view_H {
		white-space: nowrap;
		width: calc(100% - 60rpx);
		margin: auto;
	}

	.list_cont {
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		padding: 20rpx 30rpx;
		margin-bottom: 20rpx;

		image {
			display: block;
		}
	}

	.tab_item_ {
		font-size: 28rpx;
		color: #333333;
		width: max-content;
		padding: 15rpx 25rpx;
		border-radius: 15rpx;
		font-size: 24rpx;
		text-align: center;
		margin-right: 15rpx;
	}

	.tab_item {
		background-color: #F2F2F2;
		font-size: 28rpx;
		color: #333333;
		width: max-content;
		padding: 15rpx 25rpx;
		border-radius: 15rpx;
		font-size: 24rpx;
		text-align: center;
		margin-right: 15rpx;
	}

	.tab_aic {
		background-color: #FFEFF2;
		color: #FF224C;
		border: solid 1rpx #FF224C;
		font-size: 28rpx;
		width: max-content;
		padding: 15rpx 25rpx;
		border-radius: 15rpx;
		font-size: 24rpx;
		text-align: center;
		margin-right: 15rpx;
	}

	.tab_item_back {
		background-color: #FF224C;
		color: #FFFFFF;
		font-size: 28rpx;
		width: max-content;
		padding: 15rpx 25rpx;
		border-radius: 15rpx;
		font-size: 24rpx;
		text-align: center;
		margin-right: 15rpx;
	}

	.fixedBox {
		background-color: #FFFFFF;
		position: fixed;
		top: 0;
		width: 100%;
		padding: 30rpx 0;
		z-index: 99;
	}

	.container_list {
		margin-top: 24%;
	}
</style>