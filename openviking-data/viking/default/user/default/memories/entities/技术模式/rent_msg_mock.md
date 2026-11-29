---
audit_status: valid
last_checked: 2026-11-29T06:29:31+08:00
verdict_note: 实机核对77,794个真实源码文件：核心符号[messageContent,showLoading,showToast,textarea]命中4/5(80%)，涉及文件存在；MISS为会话ID/治理字段/工具名等非代码项。描述与代码现状一致。
---
# rent-pro页留言空值禁用且mock提交
在 @src/pages-rent/rent-pro 评价区块下新增留言区块，采用 textarea 绑定 messageContent 并限制 500 字。

## 实现做法
- 提交函数 submitMessage 触发 uni.showLoading 后延时 600ms 清空输入并 uni.showToast 提示。
- 提交按钮空内容时禁用，并应用主色 #4281EA 与 0.5 透明度样式。

## 涉及文件
- @src/pages-rent/rent-project-detail.vue
- 来源会话：0bc20f1f-ffa2-45b3-af16-c1871ca5ce82；代码基线：none。

## 验证与归属
- 所属项目：0
- 验证证据：extracted source=cursor project=0

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "rent_msg_mock",
  "source_extraction_id": "db1981a4ff084175a289148b91ebb620",
  "version": 1,
  "memory_type": "entities"
}
-->