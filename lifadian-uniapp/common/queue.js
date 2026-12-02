export const getWxAppid = () => {
	// 填写你自己的微信 AppId（公众号/H5 分享等）
	return 'your_wechat_appid';
};
export const getInvitation = () => {
	return uni.getStorageSync('publicRelation');
};
export const getAppDownUrl = () => {
	return uni.getStorageSync('appurl');
};
export const publicYuMing = () => {
	// H5 推广域名，按你自己的部署修改
	return 'http://127.0.0.1';
};
