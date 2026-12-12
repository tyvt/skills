# 苏州市区租赁一件事H5
苏州市区租赁一件事H5（suzhou-lease-one-thing-h5）是 Story1546 苏服办个人住房租赁备案的 C 端前端项目。

## 技术栈
- 仓库路径 `D:\repository\苏州市区租赁一件事H5`，package.json 版本 1.0.0
- 基于 uni-app（@dcloudio/uni-app 3.0.0-5030920261208002）、Vue 3.4.21、Pinia 2.0.36、z-paging ^2.8.8、@dcloudio/uni-ui 1.5.12
- 构建脚本 dev:h5/build:h5 用 `uni -p h5`，要求 node>=22.12.0
- 使用 Tailwind CSS 3.4.17 及 @tailwindcss/forms、@tailwindcss/container-queries 插件

## 表单草稿与验证
- src/stores/draft.js 定义 5 步表单草稿与 BIZ_STATE 暂存态（Story1546）；state 含 leaseContractId、bizState='0'、currentStep=1、houseInfo、leaseInfo、partiesInfo、attachmentIds
- actions 含 setContractId(id)、patch(data)、reset()；src/main.js 用 createSSRApp+createPinia，引入 styles/tailwind.css 与 App.vue
- src/utils/leaseContractForm.js 的 hasMinVerificationInput 要求 form.region、trim 后的 form.certNo 与 form.ownerIdNo 同时存在
- DICT_TO_REGION_LABEL 由 REGION_LABEL_TO_DICT 过滤掉 key 以“苏州”开头的项生成

## 前端验证（agent-browser 登录）
- 本地登录页 http://localhost:8202/#/ 含账号/密码/验证码三个输入框（账号=e2、密码=e3、验证码=e4、登录按钮=e1）；账号密码来自 deploy-env 面板 ov_privacy 占位符 credential/suzhou-lease-h5-local-cend-login 的 username/password，password_resolved=false 时需到隐私库解析
- 验证码为图片，点击可刷新，需截图 OCR 识别后填入；captcha() 返回 `{clientId, imgBase64}`（data:image/png;base64）
- 提取验证码时若对 base64 二次编码会存成 text/plain（读图失败），应直接取原始 base64 载荷存为 PNG；识别结果为 4 位验证码；solve-captcha 脚本在 Windows 因 `import.meta.url` 与 `file://` 路径判定不符而成 no-op（退出 0、无输出），改用视觉工具直接读图（有噪声）
- agent-browser 用独立会话 leasefix-1febfccb2285（--session）避免占用默认共享浏览器；前端站点探测 status=200；用 `network har <start|stop> [path]` 抓包，HAR 存于 `C:\Users\Administrator\.agent-browser\tmp\har\har-1797059227343.har`
- uni-app 的 v-model 不会被 agent-browser 的 fill 触发，需用原生 setter + input 事件赋值；三个输入框均为 HTMLInputElement、无自有 value descriptor（hasOwn=false，protoDesc=true），需从 HTMLInputElement.prototype 取 value descriptor；直接取 descriptor 曾报 "Cannot read properties of undefined (reading 'set')"

## 产权信息表单（propertyVerify）
- 备案申请选「我是出租人房东或产权人」后进入产权信息第一步，路由 http://localhost:8202/#/pages/leaseContract/propertyVerify，含「暂存」与「下一步：房源信息」按钮
- 该页含 2 个 picker：行政区域（张家港市/常熟市/太仓市/昆山市/吴江区/吴中区/相城区/姑苏区/苏州工业园区/苏州高新区）与产权证类型（房产证/不动产权证）；3 个输入框：产权证书编号、产权人姓名、18 位身份证号
- Vue 组件链中 propertyVerify 位于 i=3，setup/proxy 未直接暴露 form（hasForm=false、setupKeys 为空、rawKeys=null），全局遍历未找到含 form.certNo 的实例


<!-- MEMORY_FIELDS
{
  "category": "租赁备案C端技术",
  "name": "suzhou_lease_h5",
  "source_extraction_id": "2b78cc7418c948d1b2f8e4350ac197e6",
  "version": 6,
  "memory_type": "entities"
}
-->