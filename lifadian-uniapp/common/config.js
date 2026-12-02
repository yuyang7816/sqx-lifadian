// 本地联调示例（推荐开源默认指向本机，避免误连别人的演示服）
const ROOTPATH = "http://127.0.0.1:9292/sqx_fast";
const ROOTPATH3 = "ws://127.0.0.1:9292/sqx_fast/"; // 聊天
const ROOTPATHUPLOAD = "http://127.0.0.1:9292/sqx_fast"; // 图片上传

// 线上部署时再改成你自己的域名，例如：
// const ROOTPATH = "https://你的域名/sqx_fast";
// const ROOTPATH3 = "wss://你的域名/sqx_fast/";
// const ROOTPATHUPLOAD = "https://你的域名/sqx_fast";

const config = {
	APIHOST: ROOTPATH,
	WSHOST1: ROOTPATH3,
	UPLOADHOST: ROOTPATHUPLOAD
};
export default config;
