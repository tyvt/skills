# agent-browser 注入长 token 用 base64 eval
在 CDP 9229 上用 agent-browser 给苏住房防汛C端H5注入登录态时，长 token 应 base64 编码后 eval，且需按实际存储位置注入。

## 问题与修复
- 早期失败形态：eval 内联长 JWT（约 270 字符）时引号/特殊字符解析出错，报 SyntaxError，页面停在未登录态。
- 修复：把 localStorage.setItem("flood-token-v1","<TOKEN>") 编码为 base64，改用 agent-browser eval -b <base64> 注入。
- 本例 base64 约 416 字符，注入后页面加载真实数据（真实计数 4912 + 内容摘要行）。
- 2026-12-05 更正：苏住房防汛C端H5 登录态在 sessionStorage（authStorage.ts:16-17），不是 localStorage；仅 set localStorage + reload 会停登录页，须注入 sessionStorage 再 reload；URL token 为同文档 hash 变化，不触发 onLaunch。

## 验证脚本
- 早期验证脚本用 timeout 包住，避免 agent-browser wrapper 未 kill 干净导致外层 wait 挂起。

## 归属
- 苏住房防汛C端移动查询H5（zhi2-mobile-query-h5-c-unlimited）；来源 2026-11-25 bug 6959 首页待办实机验证门。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "agent_browser_token_eval",
  "source_extraction_id": "89f3eedec5ed47c1a1896b089223549b",
  "version": 2,
  "memory_type": "entities"
}
-->