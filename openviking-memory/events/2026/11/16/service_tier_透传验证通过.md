# 摘要
2026-11-16 完成 service_tier 透传验证：py_compile 通过，load_config 断言符合预期（mini=None、grok 两处为 priority），mock create 断言带 tier 时含键、不带时无键，并走 router.py:227 真实路径做 _call_once 端到端真实调用，结果 OK。
# 2026-11-16 (Monday) ChatLog:
**user**: ...src 内 completions.create 仅 router.py:162 一处无旁路。③验证——py_compile、load_config 断言（mini=None，grok=priority×2）、mock create 断言（带 tier 含键、不带无键，走 router....

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->