import { computed, ref } from 'vue';

// 假设这些是已定义的响应式变量
// const isVip = ref(0); 
// const serviceInfo = reactive({ price: 100, vipPrice: 80 });
// const cardInfo = reactive({ balance: 50 }); // 或 {}
// const discountAmount = ref(10);
const userCardAmount = ref(0); // 本次抵扣金额

// 核心计算属性
const payMoney = computed(() => {
	// 1. 获取基础价格
	let price = isVip.value == 1 ? serviceInfo.vipPrice : serviceInfo.price;
	
	// 2. 处理 U 礼卡抵扣逻辑 (完全保留你原本的逻辑)
	if (Object.keys(cardInfo).length > 0 && cardInfo.balance > 0) {
		if (cardInfo.balance >= price) { 
			// 【情况 A】礼卡金额足够抵消全部
			userCardAmount.value = price; // 本次抵扣 = 原价
			price = 0; // 剩余需支付 = 0
		} else { 
			// 【情况 B】礼卡金额不足，只能抵扣部分
			userCardAmount.value = cardInfo.balance; // 本次抵扣 = 卡余额
			price = price - cardInfo.balance; // 剩余需支付 = 原价 - 卡余额
		}
	} else {
		// 没有卡或卡余额为 0
		userCardAmount.value = 0;
	}

	// 3. 【新增】处理额外优惠金额 (discountAmount)
	// 注意：这里是在卡抵扣之后的剩余金额 (price) 基础上再减
	if (discountAmount.value > 0) {
		// 确保结果不为负数
		price = Math.max(0, price - discountAmount.value);
	}

	return price;
});