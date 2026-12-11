# PropertyVerify 占位符与标签任务
在 `D:/repository/苏州市区租赁一件事H5` 处理产权信息表单占位符与证书类型联动。

## 需求与实现
- 2026-12-10 用户要求所有输入框必须有占位符并参照参考代码；目标 `src/pages/leaseContract/propertyVerify.vue`：证书编号标签/占位符随证书类型（不动产权证/房产证）联动并补齐占位符
- `propertyVerify.vue:9` `const certTypes = ['不动产权证','房产证']`；标签 `certNoLabel` 第85行；产权人本人/授权委托书提示第56-57行
- 2026-12-10 已实现：`certNoLabel`/`certNoPlaceholder` 为第11-12行计算属性，`form.certType==='房产证'`→`房产证号`/`请输入房产证号`，否则`产权证书编号`/`请输入产权证书编号`，绑定第85-86行；构建通过，移动端截图默认不动产权证
- 2026-12-10 用户反馈"placeholder全部没有展示"；对比 stepLeaser.vue/stepHouseInfo.vue/addPersonInfo.vue 后，可用的 stepHouseInfo 共有人输入框用内联样式 `user-select: text; -webkit-user-select: text; caret-color: #3F51B5;`，propertyVerify.vue 依赖 Tailwind `placeholder:text-light-outline`
- 2026-12-11 propertyVerify.vue 第88/92/96行输入框用 `:placeholder-style="placeholderStyle"`（`'color:#5B606E'`）；certNo/ownerName 用 `font-body text-body-md`，ownerIdNo 用 `font-mono text-mono-md`；仍计划对齐可用输入样式，完成未确认

## 样式与搜索
- 2026-12-11 propertyVerify.vue 局部 CSS 与 App.vue 全局 CSS 强制占位符 `#5b606e`、opacity 1、`.uni-input-input` 透明背景；未见显式占位符字号/字体规则
- stepHouseInfo.vue：`请输入共有人姓名`、`请输入18位身份证号`，类含 `placeholder:text-light-outline`，身份证输入另用 `placeholder:font-body`；stepLeaser.vue：`请输入月租金`、`请输入出租面积`、`请输入备注（最多200字）`；addPersonInfo.vue：`请输入承租方姓名`；大多用 `placeholder:text-light-outline`
- `tailwind.config.js`：`light-outline=#5B606E`、`field-label=#999999`；body/label 为 system-ui 栈、mono 为 ui-monospace 栈；可见片段未含 `text-body-md`/`text-mono-md` 字号定义

## 计划与复核
- 计划文件 `D:/plan/苏州市区租赁一件事H5/session-f75327cf-76d5-4f96-a27e-d4e0ed6411ab.md`；2026-12-10 评审 PASS、76/100、0 P0
- P1：两种证书类型及空/默认状态的标签/占位符映射未定义；校验/错误文案中硬编码 `产权证书编号` 未检查；验证缺单元测试

<!-- MEMORY_FIELDS
{
  "category": "任务记录",
  "name": "propertyverify_placeholder_task",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "version": 8,
  "memory_type": "entities"
}
-->