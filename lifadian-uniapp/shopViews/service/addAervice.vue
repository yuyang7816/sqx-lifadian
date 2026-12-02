<template>
	<view class="">
		<view class="container_box">
			<view class=" flex align-center justify-between padding-bottom padding-top-sm"
				style="border-bottom: solid 1rpx #efefef;">
				<view class="f28 text-heavy">服务名称</view>
				<input type="text" placeholder="请填写服务名称" style="color: #333333;font-size: 26rpx;text-align: right;"
					v-model="name" placeholder-style="color:#999999;" />
			</view>
			<view class="padding-tb flex align-center justify-between" style="border-bottom: solid 1rpx #efefef; ">
				<view class="f28 text-heavy">服务价格</view>
				<input type="number" placeholder="请填写服务价格" style="color: #333333;font-size: 26rpx;text-align: right;"
					v-model="price" placeholder-style="color:#999999;" />
			</view>
			<view class=" padding-tb flex align-center justify-between " style="border-bottom: solid 1rpx #efefef; ">
				<view class="f28 text-heavy">服务会员价</view>
				<input type="number" placeholder="请填写服务会员价" style="color: #333333;font-size: 26rpx;text-align: right;"
					v-model="vipPrice" placeholder-style="color:#999999;" />
			</view>
			<view class="padding-tb flex align-center justify-between" style="border-bottom: solid 1rpx #efefef; ">
				<view class="f28 text-heavy">服务时长</view>
				<input type="number" placeholder="请填写服务时长(分钟)" style="color: #333333;font-size: 26rpx;text-align: right;"
					v-model="itemDuration" placeholder-style="color:#999999;" />
			</view>
			<view class="padding-top flex align-center justify-between padding-bottom-sm" @click="serviceTypeShow = true">
				<view class="f28 text-heavy">服务类型</view>
				<view style="color: #333333;font-size: 26rpx;text-align: right;"
					:style="{color:isSelServiceTypeList.length > 0?'#333333':'#999999'}">
					{{isSelServiceTypeList.length > 0?isSelServiceTypeList.map(item=>item.name).join("、"):'请选择服务类型'}}
				</view>
			</view>
		</view>
		<view class="container_box">
			<view class="f28">服务介绍</view>
			<textarea placeholder="请填写服务介绍" style="font-size: 26rpx;padding-top: 25rpx;" v-model="description"></textarea>
		</view>
		<view class="container_box">
			<view class="f28 text-heavy padding-bottom-sm">封面图</view>
			<view class="addPhone" @click="upImg('封面')" v-if="!cover">
				<up-icon name="camera" size="35" color="#333333"></up-icon>
				<view class="f20 c99">添加图片</view>
			</view>
			<view class="addPhone_" style="position: relative;" v-else>
				<image :src="cover" mode="aspectFill" class="addPhone"></image>
				<up-icon name="close-circle-fill" size="22" color="#FF224C"
					style="position: absolute;top: -10rpx;right: -10rpx;" @click="delImg('封面')"></up-icon>
			</view>
		</view>
		<view class="container_box">
			<view class="f28 text-heavy padding-bottom-sm">轮播图</view>
			<view class="flex align-center flex-wrap">
				<view class="addPhone_" style="position: relative;" v-if="album.length > 0" v-for="img,index in album"
					:key="index">
					<image :src="img" mode="aspectFill" class="addPhone"></image>
					<up-icon name="close-circle-fill" size="22" color="#FF224C"
						style="position: absolute;top: -10rpx;right: -10rpx;" @click="delImg('轮播',index)"></up-icon>
				</view>
				<view class="addPhone" @click="upImg('轮播')" v-if="album.length <= 8">
					<up-icon name="camera" size="35" color="#333333"></up-icon>
					<view class="f20 c99">添加图片</view>
				</view>
			</view>
		</view>
		<view style="height: 150rpx;"></view>
		<view class="submit_btn" @click="saveServiceItem">发布</view>

		<!-- 选择类型 -->
		<up-popup :show="serviceTypeShow" @close="serviceTypeShow = false" :round="10" :closeable="true">
			<view class="" style="height:50vh;padding-bottom: 0rpx;">
				<view class="text-center padding-tb text-bold">选择服务类型</view>
				<scroll-view class="da-dropdown-picker-view" scroll-y style="height: 100%;background-color: #FFFFFF;">
					<view class="list-cell_">
						<view class="flex align-center justify-between padding-tb-sm" v-for="(cell, index) in serviceTypeList"
							@click="selServiceType(cell,index)">
							<view class="flex align-center">{{cell.name}}</view>
							<view class="">
								<up-icon name="checkmark-circle-fill" color="#E3193F" size="20" v-if="cell.isSel == true"></up-icon>
								<image src="/my/static/weixuanzhongyuanquan (2).png" mode=""
									style="width: 40upx;height: 40upx;border-radius: 50%;" v-else></image>
							</view>
						</view>
					</view>
				</scroll-view>
			</view>
		</up-popup>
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
	const serviceTypeShow = ref(false);
	const serviceTypeList = reactive([]);
	const name = ref("");
	const price = ref(null);
	const itemDuration = ref(null);
	const vipPrice = ref(null);
	const description = ref("");
	const isSelServiceTypeList = reactive([]);


	const selServiceType = (item, index) => {
		// if (item.isSel == false) {
		// 	isSelServiceTypeList.push(item)
		// 	item.isSel = true
		// } else {
		// 	isSelServiceTypeList.splice(index, 1)
		// 	item.isSel = false
		// }
		isSelServiceTypeList.length = 0
		serviceTypeList.map(item => {
			item.isSel = false
		})
		isSelServiceTypeList.push(item)
		item.isSel = true
	};

	const saveServiceItem = () => {
		if (!name.value) {
			uni.showToast({
				title: "请填写服务名称",
				icon: 'none'
			})
			return
		}
		if (!price.value && price.value <= 0) {
			uni.showToast({
				title: "请填写服务价格",
				icon: 'none'
			})
			return
		}

		if (!vipPrice.value && vipPrice.value <= 0) {
			uni.showToast({
				title: "请填写服务会员价",
				icon: 'none'
			})
			return
		}
		if (!itemDuration.value) {
			uni.showToast({
				title: "请填写服务时长",
				icon: 'none'
			})
			return
		}
		if (isSelServiceTypeList.length == 0) {
			uni.showToast({
				title: "请选择服务类型",
				icon: 'none'
			})
			return
		}
		if (!description.value) {
			uni.showToast({
				title: "请填写服务介绍",
				icon: 'none'
			})
			return
		}
		if (!cover.value) {
			uni.showToast({
				title: "请上传封面图",
				icon: 'none'
			})
			return
		}
		if (album.length == 0) {
			uni.showToast({
				title: "请上传轮播图",
				icon: 'none'
			})
			return
		}
		let data = {
			shopId: uni.getStorageSync('shopId'),
			serviceTypeId: isSelServiceTypeList.map(item => item.id).join(","),
			name: name.value,
			itemDuration: itemDuration.value,
			description: description.value,
			img: cover.value,
			slideImg: album.toString(),
			price: price.value,
			vipPrice: vipPrice.value
		}
		let url = "";
		if (id.value) {
			url = '/app/serviceItem/update'
			data.id = id.value
		} else {
			url = '/app/serviceItem/save'
		}
		proxy.$http.postJson(url, data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: id.value ? "修改成功" : '发布成功',
					icon: 'none'
				})
				setTimeout(() => {
					uni.navigateBack()
				}, 500)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	};
	const serviceTypeIds = ref('');
	const getServiceItemInfo = () => {
		let data = {
			id: id.value
		}
		proxy.$http.postJson('/app/serviceItem/info', data).then(res => {
			if (res.code == 0) {
				vipPrice.value = res.data.vipPrice
				price.value = res.data.price
				cover.value = res.data.img
				description.value = res.data.description
				itemDuration.value = res.data.itemDuration
				name.value = res.data.name
				serviceTypeIds.value = res.data.serviceTypeId
				album.splice(0, album.length, ...res.data.slideImg.split(','))
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}


	const getServiceType = () => {
		let data = {
			page: 1,
			limit: 999,
		}
		proxy.$http.postJson('/app/serviceType/page', data).then(res => {
			if (res.code == 0) {
				res.data.records.map(item => {
					item.isSel = false
				})
				serviceTypeList.splice(0, serviceTypeList.length, ...res.data.records);
				console.log(serviceTypeIds.value, "serviceTypeIds.value")
				if (serviceTypeIds.value) {
					serviceTypeList.map(item => {
						if (item.id == serviceTypeIds.value) {
							item.isSel = true
							isSelServiceTypeList.push(item);
						}
					})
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

	const id = ref("");
	onLoad(option => {
		if (option.id) {
			id.value = option.id
			getServiceItemInfo()
		}
	});
	onShow(() => {
		getServiceType()
	});


	const album = reactive([]);
	const cover = ref(null);

	const delImg = (type, index) => {
		if (type == '封面') {
			cover.value = ''
		} else if (type == '轮播') {
			album.splice(index, 1)
		}
	};

	const upImg = (type) => {
		let countNum = 1;
		if (type == '轮播') {
			countNum = 9
		} else {
			countNum = 1
		}
		uni.chooseImage({
			count: countNum,
			success(res) {
				uni.showLoading({
					title: '上传中...'
				});
				for (let i = 0; i < res.tempFilePaths.length; i++) {
					uni.uploadFile({ // 上传接口
						url: config.UPLOADHOST + '/file/upload',
						filePath: res.tempFilePaths[i],
						name: 'file',
						success: (uploadFileRes) => {
							let url = JSON.parse(uploadFileRes.data);
							console.log(url)
							if (url.code == 0) {
								switch (type) {
									case '轮播':
										album.push(url.data.path);
										break;
									case '封面':
										cover.value = url.data.path;
										break;
								}
							} else {
								uni.showToast({
									title: url.msg,
									icon: 'none'
								})
							}
							uni.hideLoading();
						}
					});
				}
			},
			fail() {
				uni.showToast({
					title: '上传失败，请重试',
					icon: 'none'
				})
			}
		})
	};
</script>

<style lang="scss">
	page {
		background-color: #F4F4F4;
	}

	.list-cell_ {
		width: calc(100% - 60rpx);
		margin: auto;
		padding-top: 30rpx;
	}

	.submit_btn {
		background-color: #E3193F;
		width: calc(100% - 60rpx);
		margin: auto;
		color: #FFFFFF;
		text-align: center;
		padding: 20rpx 0;
		border-radius: 12rpx;
		position: fixed;
		bottom: 50rpx;
		left: 0;
		right: 0;
	}

	.addPhone {
		background-color: #f5f5f5;
		border-radius: 24rpx;
		width: 200rpx;
		height: 200rpx;
		display: flex;
		flex-direction: column;
		justify-content: center;
		align-items: center;
		margin-right: 10rpx;
		margin-bottom: 15rpx;
	}

	.addPhone_ {

		background-color: #f5f5f5;
		border-radius: 24rpx;
		width: 200rpx;
		height: 200rpx;
		display: flex;
		flex-direction: column;
		justify-content: center;
		align-items: center;
		margin-right: 15rpx;
		margin-bottom: 15rpx;
	}

	.addPhone_:nth-child(3n) {
		margin-right: 0 !important;
	}

	.container_box {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 120rpx);
		margin: auto;
		margin-top: 20rpx;
		padding: 30rpx;
	}
</style>