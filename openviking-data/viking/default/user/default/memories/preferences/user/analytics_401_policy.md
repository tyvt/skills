---
audit_status: valid
last_checked: 2026-11-28T15:15:50+08:00
verdict_note: i淮安H5/i淮安公版 src/api/index.js 源码命中 eventData/add 与 noReject/skipAuth 通道，401不阻塞策略属实
---
- 埋点接口（如/appAnalytics/eventData/add）返回401时，不得阻塞页面跳转，也不得清除登录态或触发重新登录（干扰主流程）。
- 埋点接口返回404或发生异常时也不要向用户提示错误：埋点失败应静默处理，不干扰主流程或用户感知。
- redirect中转页应「先跳转、埋点后台发」：先lanch(path)再trackMenuEvent(url)，不对埋点做finally前置依赖。
- 失败也不该影响主流程的请求（埋点、日志、曝光统计）统一走noReject/skipAuth通道，不在调用点各自try/catch。

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "analytics_401_policy",
  "source_extraction_id": "0b668fc4308f4e7f92900a36ac3e193b",
  "version": 2,
  "memory_type": "preferences"
}
-->