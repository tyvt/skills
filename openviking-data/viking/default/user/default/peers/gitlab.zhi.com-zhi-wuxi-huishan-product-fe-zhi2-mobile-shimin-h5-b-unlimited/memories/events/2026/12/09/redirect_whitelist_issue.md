# Summary
On 2026-12-09, the review identified a P1 risk that portal return URL validation only described a suffix whitelist and did not define exact hostname or subdomain boundaries; an endsWith check could accept `evil-zhishusz.com`, and the suggestion was to allow only http(s), exact hosts or clear subdomains, and reject malformed URLs.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...## 计划审核结果：✅ PASS（审核通过）
- 评分：86/100
- 审核模型：auto/hy4flash-free

- P0 阻断项：0 个

### 问题（issues）
1. [P1] 门户回跳仅写“后缀白名单”，未明确 hostname 精确/子域边界；若按 endsWith 实现，可能误判 evil-zhishusz.com 等域。
2. [P1] 回跳地址一次性消费后，多导航验证需每次退出后重建状态；计划未说明，可能导致后续导航落到本地登录页。...
...
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...1. 细化回跳校验：限制 http(s)、精确 host 或明确子域边界，拒绝异常 URL。
2. e2e 每次退出后重新建立回跳标记，分别验证首页、工作台、统计概览、组织架构。
3. 补充 unit 覆盖白名单拒绝、一次性消费、signOut 失败清态和 onShow 竞态。...

<!-- MEMORY_FIELDS
{
  "event_name": "redirect_whitelist_issue",
  "goal": "Record redirect validation gap",
  "summary": "On 2026-12-09, the review identified a P1 risk that portal return URL validation only described a suffix whitelist and did not define exact hostname or subdomain boundaries; an endsWith check could accept `evil-zhishusz.com`, and the suggestion was to allow only http(s), exact hosts or clear subdomains, and reject malformed URLs.",
  "ranges": "6-7,9",
  "source_extraction_id": "4e92a0369db24619b658fb07201039ce",
  "version": 1,
  "memory_type": "events"
}
-->