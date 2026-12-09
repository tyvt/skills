# 登录验证码刷新需点击图片而非重取 src
在苏住房防汛 C 端部署测试环境（8166）的登录自动化中，单纯重取验证码图片的 src 不会刷新验证码，必须点击图片或提交失败才会换码。

## 适用场景
- 目标环境：部署测试环境 8166，账号凭据来自 credential deploy_env-suzhufang-g-test-biz 的 username
- 浏览器自动化使用 agent-browser，存在挂起坑，需后台方式运行并重定向输出
- 验证码图片引用为 img[3]，点击刷新目标为 @e6
- 关联任务链 task3014-visitlog，目标含 G 详情纯前端 UV=2（bizId 2104459757774024706）

## 关键发现
- 2026-12-02 实测：重取 img[3].src 得到的 dataURL 与之前完全相同（md5 a595a6b2…，4041 bytes），不会刷新验证码
- 必须点验证码图 @e6 或提交失败，才触发服务端换码；单纯重取会陷入无效循环
- 已写入交接文档，避免下一跳重复无效重取

## 识别可靠性
- 同一张验证码多证据冲突：vision 原图=`3j1`、二值图 vision=`uva`、灰度肉眼≈`312?`、OCR 5/5 全票=`3`
- 字符连写严重时 vision 与 OCR 均不可靠；连续误判应按交接策略换账号绕过
- dataURL 声明 `data:image/gif;base64,` 但实际解码为 JPEG（头 ffd8ffe0，3011 bytes）


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "captcha_refresh_click",
  "source_extraction_id": "e60681ec76c44d0e9ada3077d4f1e203",
  "version": 1,
  "memory_type": "entities"
}
-->