<script setup>
	import {
		getCurrentInstance
	} from 'vue';
	const {
		proxy
	} = getCurrentInstance();
	import {
		onLaunch,
		onShow,
		onHide
	} from '@dcloudio/uni-app';

	onLaunch(() => {
		//企业微信客服链接
		proxy.$http.postJson('/app/config/info', {
			key: 'biz_customer_link'
		}).then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefu', res.data.value)
			}
		})
		//企业微信客服appid
		proxy.$http.postJson('/app/config/info', {
			key: 'biz_customer_appid'
		}).then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuAppId', res.data.value)
			}
		})
		//客服类型  
		proxy.$http.postJson('/app/config/info', {
			key: 'biz_customer_type'
		}).then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('SelKeFu', res.data.value)
			}
		})
		//客服电话  
		proxy.$http.postJson('/app/config/info', {
			key: 'biz_customer_phone'
		}).then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuPhone', res.data.value)
			}
		})
		//客服微信号
		proxy.$http.postJson('/app/config/info', {
			key: 'biz_customer_wx'
		}).then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuWx', res.data.value)
			}
		})
		//	客服二维码
		proxy.$http.postJson('/app/config/info', {
			key: 'biz_customer_qrcode'
		}).then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuQrcode', res.data.value)
			}
		})
	});
	onShow(() => {
		console.log('onShow')
	});
	onHide(() => {
		console.log('onHide')
	});
</script>

<style lang="scss">
	/*每个页面公共css */
	//uview-plus公共样式
	@import "@/uni_modules/uview-plus/index.scss";
	//自定义公共样式
	@import "@/static/css/main.css";
	@import "@/style/main.scss";

	page {
		background-color: #F5F7FF;
	}
</style>