<template>
	<view class="">
		<view class="container_box">
			<view class=" flex align-center padding-bottom padding-top-sm">
				<view class="f28 text-heavy input_text">姓 名</view>
				<input type="text" placeholder="请输入理发师的姓名" v-model="name"
					style="color: #333333;font-size: 26rpx;text-align: left;" placeholder-style="color:#999999;" />
			</view>
			<!-- <view class="padding-tb flex align-center">
				<view class="f28 text-heavy input_text">年 龄</view>
				<input type="text" placeholder="请输入理发师的年龄" style="color: #333333;font-size: 26rpx;text-align: left;"
					placeholder-style="color:#999999;" />
			</view> -->
			<view class="padding-tb flex align-center padding-top-sm">
				<view class="f28 text-heavy input_text">手 机</view>
				<input type="text" placeholder="请输入理发师的手机号" v-model="phone"
					style="color: #333333;font-size: 26rpx;text-align: left;" placeholder-style="color:#999999;" />
			</view>
			<view class="padding-tb flex align-center padding-top-sm" v-if="!id">
				<view class="f28 text-heavy input_text">验证码</view>
				<view class="flex align-center justify-between flex-sub">
					<input v-model="code" maxlength="20" border="none" type="number" placeholder="请输入验证码"
						style="color: #333333;font-size: 26rpx;text-align: left;width: 55%;" placeholder-style="color:#999999;"
						@blur="confirmCode"></input>
					<!-- @confirm="confirmCode" -->
					<view @click="getCode()" :class="timer?'activeCode':''" class="send-msg">
						{{text}}
					</view>
				</view>
			</view>
			<!-- <view class="padding-top flex align-center padding-bottom-sm">
				<view class="f28 text-heavy input_text">经 验</view>
				<input type="text" placeholder="请输入几年经验" style="color: #333333;font-size: 26rpx;text-align: left;"
					placeholder-style="color:#999999;" />
			</view> -->
			<!-- 	<view class="padding-top flex align-center padding-bottom-sm">
				<view class="f28 text-heavy input_text">性 别</view>
				<view class="flex align-center justify-start">
					<view class="tab_item margin-right" :class="tabIndex == 0?'tab_aic':'tab_item'" @click="changeTabIndex(0)">女生
					</view>
					<view class="tab_item" :class="tabIndex == 1?'tab_aic':'tab_item'" @click="changeTabIndex(1)">男生</view>
				</view>
			</view>
			<view class="padding-top flex align-center padding-bottom-sm">
				<view class="f28 text-heavy input_text">头 像</view>
				<view class="addPhone_" style="position: relative;width: 157rpx;height: 157rpx;" v-if="avatar">
					<image :src="avatar" mode="aspectFill" style="width: 157rpx;height: 157rpx;"></image>
					<up-icon name="close-circle-fill" size="22" color="#FF224C"
						style="position: absolute;top: -10rpx;right: -10rpx;" @click="delImg('轮播',index)"></up-icon>
				</view>
				<view class="addPhone" style="width: 157rpx;height: 157rpx;" @click="upImg('轮播')" v-if="!avatar">
					<up-icon name="camera" size="35" color="#999999"></up-icon>
				</view>
			</view> -->



			<view class="  flex align-center " :class="index != tags.length - 1?'padding-bottom-xl':'padding-bottom-sm'"
				v-for="(item,index) in tags" :key="index">
				<view class="f28 text-heavy input_text">{{index+1}}.标签</view>
				<view class="flex justify-between align-center" style="width: 80%;">
					<input type="text" placeholder="请输入标签内容" v-model="item.value"
						style="color: #333333;font-size: 26rpx;text-align: left;" placeholder-style="color:#999999;" />
					<view style="color: #FF224C;font-size: 26rpx;font-weight: 500;" @click="addTag" v-if="index == 0">添加</view>
					<view style="color: #FF224C;font-size: 26rpx;font-weight: 500;" @click="delTag(index)" v-if="index != 0">删除
					</view>
				</view>
			</view>
		</view>
		<view class="container_box">
			<view class="f28 margin-bottom-sm">个人简介</view>
			<textarea placeholder="请填写个人简介" v-model="description"
				style="font-size: 26rpx;padding: 20rpx;background-color: #F5F5F5;width: calc(100% - 40rpx);border-radius: 24rpx;"></textarea>
		</view>
		<view class="container_box">
			<view class="f28 text-heavy padding-bottom-sm">作品展示</view>
			<view class="margin-top-sm" v-for="item,index in productionItems" :key="index">
				<view class="flex align-center justify-between margin-bottom-sm">
					<input type="text" placeholder="请输入作品名称" v-model="item.title"
						style="color: #333333;font-size: 26rpx;text-align: left;background-color: #F5F5F5;height: 60rpx;padding-left: 15rpx;"
						placeholder-style="color:#999999;" />
					<view style="color: #FF224C;font-size: 26rpx;font-weight: 500;" @click="addProductionItems" v-if="index == 0">
						添加</view>
					<view style="color: #FF224C;font-size: 26rpx;font-weight: 500;" @click="delProductionItems(index)"
						v-if="index != 0">删除
					</view>
				</view>
				<view class="flex align-center flex-wrap">
					<view class="addPhone_" style="position: relative;" v-if="item.img.length > 0"
						v-for="imgs,indexImg in item.img" :key="indexImg">
						<image :src="imgs" mode="aspectFill" class="addPhone"></image>
						<up-icon name="close-circle-fill" size="22" color="#FF224C"
							style="position: absolute;top: -10rpx;right: -10rpx;" @click="delImg('作品',indexImg)"></up-icon>
					</view>
					<view class="addPhone" @click="upImg('作品',item.img)" v-if="item.img.length <= 8">
						<up-icon name="camera" size="35" color="#999999"></up-icon>
					</view>
				</view>
			</view>

		</view>
		<view class="container_box">
			<view class=" flex align-center justify-between"
				@click="routerGoServiceList('/shopViews/service/serviceList?choose=choose')">
				<view class="f28 text-heavy ">添加服务</view>
				<image src="/shopViews/static/addtj.png" mode="" style="width: 40rpx;height: 40rpx;"></image>
			</view>
			<view class="flex align-center justify-between padding-top-sm" v-if="serviceInfoLIst.length > 0"
				v-for="item,index in serviceInfoLIst" :key="index">
				<image :src="item.img?item.img:'/static/logo.png'" mode="aspectFill"
					style="width: 162rpx;height: 162rpx;border-radius: 24rpx;">
				</image>
				<view class="" style="width: calc(100% - 178rpx);">
					<view class="flex align-center justify-between" style="width: 100%;">
						<view style="width: 100%;">
							<view class="flex align-center justify-between">
								<view class="text-cut" style="width: 100%;">{{item.name||''}}</view>
								<up-icon name="trash" size="25" color="#999999" @click="delServiceInfoObj(index)"></up-icon>
							</view>
							<view class="f24" style="margin-top: 4rpx;">服务时长:{{item.itemDuration}}/分钟</view>
						</view>
					</view>
					<view class="c99 f22 text-cut" style="width: 95%;margin-top: 4rpx;">{{ item.description||''}}</view>
					<view class="flex align-center">
						<view class="text-bold mainColor">￥{{ item.price||'0'}}</view>
						<view class="vipbox">
							<view class="cFF padding-lr-xs"
								style="background: linear-gradient(122deg, #1F1F1F 0%, #6B696C 46%, #0C0304 100%);border-radius: 4rpx;">
								VIP
							</view>
							<view class=" text-bold" style="padding: 0 8rpx;">￥{{ item.vipPrice||'0'}}</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view style="height: 150rpx;"></view>
		<view class="submit_btn" @click="saveHairdresser">保存</view>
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



	const confirmCode = () => {
		proxy.$http.postJson(`/app/base/verifyCode/verify`, {
			phone: phone.value,
			code: code.value
		}).then(res => {
			if (res.code == 0) {
				if (res.data == false) {
					uni.showToast({
						title: "请先用手机号注册账号再来绑定",
						icon: 'none'
					})
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	}

	const delServiceInfoObj = (index) => {
		serviceInfoLIst.splice(index, 1)
	}

	const code = ref("");
	const description = ref('');

	const productionItems = reactive([{
		title: "",
		img: [],
	}])

	const addProductionItems = () => {
		productionItems.push({
			title: "",
			img: [],
		})
	};
	const delProductionItems = (index) => {
		productionItems.splice(index, 1)
	};

	const tags = reactive([{
		value: ''
	}]); //标签

	// 添加标签
	const addTag = () => {
		tags.push({
			value: ''
		})
	};
	// 删除标签
	const delTag = (index) => {
		tags.splice(index, 1)
	};
	const phone = ref('');
	const name = ref('');
	const saveHairdresser = () => {
		console.log(serviceInfoLIst.map(item => item.id), "serviceInfoLIst.map(item => item.id)")
		if (!name.value) {
			uni.showToast({
				title: "请输入理发师姓名",
				icon: 'none'
			})
			return
		}
		if (!phone.value) {
			uni.showToast({
				title: "请输入理发师手机号",
				icon: 'none'
			})
			return
		}
		if (!code.value && !id.value) {
			uni.showToast({
				title: "请输入验证码",
				icon: 'none'
			})
			return
		}

		if (tags.length == 0) {
			uni.showToast({
				title: "请输入理发师标签",
				icon: 'none'
			})
			return
		}
		if (!description.value) {
			uni.showToast({
				title: "请输入理发师简介",
				icon: 'none'
			})
			return
		}

		const hasEmpty = productionItems.some(item =>
			!item.title || !item.img.length
		);

		if (hasEmpty) {
			uni.showToast({
				title: "请上传作品展示",
				icon: 'none'
			})
			return
		}

		// if (productionItems.length == 0) {
		// 	uni.showToast({
		// 		title: "请上传作品展示",
		// 		icon: 'none'
		// 	})
		// 	return
		// }
		if (serviceInfoLIst.length == 0) {
			uni.showToast({
				title: "请添加绑定服务",
				icon: 'none'
			})
			return
		}
		let newArray = productionItems.map(item => ({
			...item, // 浅拷贝对象
			img: item.img.toString() // 覆盖 img 字段为字符串
		}));

		let data = {
			shopId: uni.getStorageSync('shopId'),
			name: name.value,
			description: description.value,
			phone: phone.value,
			tag: tags.map(item => item.value).join(','),
			itemIds: serviceInfoLIst.map(item => item.id),
			productionItems: newArray
		}
		uni.showLoading({
			title: "加载中..."
		})
		let url = '';
		if (id.value) {
			url = '/app/hairdresser/update'
			data.id = id.value
		} else {
			url = '/app/hairdresser/save'
		}
		proxy.$http.postJson(url, data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				uni.showToast({
					title: "添加成功"
				})
				setTimeout(() => {
					uni.navigateBack()
					uni.removeStorageSync('serviceLIst')
				}, 300)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};

	const itemIds = ref('');
	const getHairdresserInfo = () => {
		let data = {
			id: id.value
		}
		uni.showLoading({
			title: "加载中..."
		})
		proxy.$http.postJson('/app/hairdresser/info', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				name.value = res.data.name
				description.value = res.data.description
				phone.value = res.data.phone
				let tagList = res.data.tag.split(',');
				tags.splice(0, tags.length, ...tagList.map(item => ({
					value: item
				})));
				itemIds.value = res.data.itemIds
				productionItems.splice(0, productionItems.length,
					...res.data.productionList.map(item => ({
						img: item.img.split(','),
						title: item.title
					}))
				);
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}

	const hairdresserItemList = () => {
		proxy.$http.get('/app/hairdresserItem/hairdresserItemList', {
			hairdresserId: id.value
		}).then(res => {
			if (res.code == 0) {
				serviceInfoLIst.splice(0, serviceInfoLIst.length, ...res.data)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				})
			}
		})
	}

	const tabIndex = ref(0);
	const changeTabIndex = (index) => {
		tabIndex.value = index
	}

	const album = reactive([]);
	const cover = ref('');

	const delImg = (type, index) => {
		if (type == '封面') {
			cover.value = ''
		} else if (type == '轮播') {
			album.splice(index, 1)
		}
	};

	const upImg = (type, img) => {
		console.log(img, "imgimg")
		uni.chooseImage({
			count: 9,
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
								img.push(url.data.path);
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

	//倒计时
	const countDown = ref(60);
	//倒计时定时器
	const timer = ref(null);
	const text = ref('获取验证码')
	//手机号效验
	const validatePhone = (phone) => {
		// 中国手机号码正则表达式
		const regex = /^1[3-9]\d{9}$/;
		return regex.test(phone);
	};
	//获取验证码
	const getCode = () => {
		if (timer.value) {
			return
		}
		if (phone.value == '') {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		if (!validatePhone(phone.value)) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			});
			return
		};
		let data = {
			phone: phone.value,
			bizCode: 'common'
		}
		proxy.$http.postJson(`/app/base/verifyCode/sendPhoneCode`, data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '验证码发送成功请注意查收',
					icon: 'none'
				})
				timer.value = setInterval(() => {
					countDown.value--;
					if (countDown.value == 0) {
						clearInterval(timer.value)
						timer.value = null;
						countDown.value = 60;
						text.value = '获取验证码'
					} else {
						text.value = countDown.value + 's后重新获取'
					}
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})

	};

	const routerGoServiceList = (url) => {
		let selServiceListId = serviceInfoLIst.length > 0 ? serviceInfoLIst.map(item => item.id) : [];
		if (selServiceListId.length > 0) {
			uni.setStorageSync('selServiceListId', selServiceListId)
		}
		uni.navigateTo({
			url
		})
	}

	const routerGo = (url) => {
		uni.navigateTo({
			url
		})
	}

	const id = ref('');
	onLoad(option => {
		if (option.id) {
			id.value = option.id
			getHairdresserInfo()
			hairdresserItemList()
		}
	});

	const serviceInfoLIst = reactive([]);
	onShow(() => {
		if (uni.getStorageSync('serviceLIst')) {
			serviceInfoLIst.splice(0, serviceInfoLIst.length, ...uni.getStorageSync('serviceLIst'))
			uni.removeStorageSync('serviceLIst')
		}
	});
</script>

<style lang="scss" scoped>
	page {
		background-color: #F4F4F4;
	}

	.title {
		padding-right: 15px;
		font-size: 28rpx;
		font-family: Source Han Sans CN;
		font-weight: 400;

	}

	.send-msg {
		padding: 0 20rpx;
		border-radius: 30px;
		background: #E3193F;
		color: #fff;
		height: 30px;
		font-size: 13px;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.vipbox {
		width: max-content;
		background-color: #F1E0CE;
		display: flex;
		align-items: center;
		border-radius: 4rpx;
		height: 28rpx;
		font-size: 20rpx;
		margin-top: 4rpx;
		margin-left: 10rpx;
	}

	.yuyBtn {
		color: #FFFFFF;
		background-color: #E3193F;
		width: 110rpx;
		height: 48rpx;
		text-align: center;
		line-height: 48rpx;
		font-size: 24rpx;
		border-radius: 48rpx;
	}

	.list_cont {
		background-color: #F6F6F6;
		border-radius: 24rpx;
		width: calc(100% - 40rpx);
		margin: auto;
		padding: 20rpx;
		margin-bottom: 20rpx;

		image {
			display: block;
		}
	}

	uni-textarea {
		min-height: 150rpx !important;
		height: auto !important;
	}

	.input_text {
		width: 20%;
		text-align: justify;
		height: 49rpx;
		margin-right: 40rpx;
	}

	.input_text::after {
		content: "";
		display: inline-block;
		width: 100%;
	}

	.tab_item {
		background-color: #F5F5F5;
		font-size: 28rpx;
		color: #333333;
		width: 120rpx;
		text-align: center;
		height: 50rpx;
		line-height: 50rpx;
		border-radius: 50rpx;
		font-size: 24rpx;
	}

	.tab_aic {
		background-color: #FFE5E6;
		border: solid 1rpx #D2001E;
		line-height: 52rpx;
	}

	.submit_btn {
		background-color: #FF224C;
		width: calc(100% - 60rpx);
		margin: auto;
		color: #FFFFFF;
		text-align: center;
		padding: 20rpx 0;
		border-radius: 24rpx;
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
		margin-right: 15rpx;
		margin-bottom: 15rpx;
	}

	.addPhone_ {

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
		width: calc(100% - 100rpx);
		margin: auto;
		margin-top: 20rpx;
		padding: 20rpx;
	}
</style>