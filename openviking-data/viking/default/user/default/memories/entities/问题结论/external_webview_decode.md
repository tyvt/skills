# 外跳 URL 解码核查
只读核查结论：外跳链路中的一次 decode 是正常的，二次 decode 只破坏 Base64，不足以解释没有离开原页面。

## 读取链路
- `webViewUrl.js:98-100` 的 `getWebViewSrcFromOptions` 对 query 里的 `url` 只做一次 `decodeURIComponent` 后进入 `resolveWebViewUrl`。
- 业主决策 H5 分支（`portal.js:419-421`）不经 `webView` 页 / `getWebViewSrcFromOptions`，直接 `location.replace`。
- `useUrlQueryParam.js:10` 对整段 `location.href` 做 `decodeURIComponent` 用于读取当前页 hash 参数，不属于业主决策外跳主链路。
- 非 H5 的 `webView?url=` 路径编码一次、解码一次，配对正常。

## 二次解码结论
- 历史记忆 `external_webview_double_decode` 的二次 decode（`%2B/%2F/%3D`→`+ / =`）只会破坏 Base64 导致落地页鉴权失败，不会阻止导航，不能解释「根本没 replace 离开」。


<!-- MEMORY_FIELDS
{
  "category": "问题结论",
  "name": "external_webview_decode",
  "source_extraction_id": "b1aa989a84394db082085a88a770881d",
  "version": 1,
  "memory_type": "entities"
}
-->