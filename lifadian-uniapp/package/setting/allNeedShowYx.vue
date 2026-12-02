<template>
	<view style="padding: 32rpx;">
		<up-parse :content="contont"></up-parse>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const contont = ref('');
	const type = ref('');
	onLoad((option) => {
		type.value = option.type
		getContent()
		switch (type.value) {
			case 'biz_prepay_text':
				return uni.setNavigationBarTitle({
					title: 'U礼卡预付章程'
				});
			case 'biz_use_rule':
				return uni.setNavigationBarTitle({
					title: 'U礼卡购买与使用规则'
				});
			case 'biz_user_service_contract':
				return uni.setNavigationBarTitle({
					title: '用户协议'
				});
			case 'biz_user_privacy':
				return uni.setNavigationBarTitle({
					title: '隐私政策'
				});
			case 'biz_about_us':
				return uni.setNavigationBarTitle({
					title: '关于我们'
				});
			case 'biz_out_contract':
				return uni.setNavigationBarTitle({
					title: '用户注销协议'
				});
		}
	});
	const getContent = () => {
		proxy.$http.postJson('/app/config/info', {
			key: type.value
		}).then(res => {
			contont.value = res.data.value;
		})
	}
</script>

<style lang="scss">

</style>