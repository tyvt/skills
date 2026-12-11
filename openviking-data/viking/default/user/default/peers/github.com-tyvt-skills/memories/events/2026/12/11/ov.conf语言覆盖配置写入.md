# Summary
2026-12-11 在 C:\Users\Administrator\.openviking\ov.conf 加入顶层 "output_language_override": "zh"；确认该字段是 OpenVikingConfig 的顶层字段（open_viking_config.py 约 425-433 行），非空时强制记忆抽取与语义摘要/概览使用指定语言，旧 language_fallback 已废弃不再生效。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: <path>C:\Program Files\Python310\Lib\site-packages\openviking_cli\utils\config\open_viking_config.py</path>
<type>file</type>
<content>
400:     )
401:
402:     auto_generate_l0: bool = Field(
403:         default=True, description="Automatically generate L0 (abstract) if not provided"
404:     )
405:
406:     auto_generate_l1: bool = Field(
407:         default=True, description="Automatically generate L1 (overview) if not provided"
408:     )
409:
410:     default_search_mode: str = Field(
411:         default="thinking",
412:         description="Default search mode: 'fast' (vector only) or 'thinking' (vector + LLM rerank)",
413:     )
414:
415:     default_search_limit: int = Field(default=3, description="Default number of results to return")
416:
417:     language_fallback: str = Field(
418:         default="en",
419:         description=(
420:             "Deprecated. No longer used — detection falls back to 'en' when no language can be "
421:             "inferred. Set output_language_override instead to pin an explicit language."
422:         ),
423:     )
424:
425:     output_language_override: str = Field(
426:         default="",
427:         description=(
428:             "When non-empty, bypasses content-based language detection for memory extraction "
429:             "and semantic summaries/overviews and forces this language instead. Use when your "
430:             "corpus is mixed-language but you want summaries pinned to a single language "
431:             "(e.g., 'en', 'zh-CN', 'ja'). Leave empty (default) to auto-detect per content."
432:         ),
433:     )
434:
435:     @model_validator(mode="after")
436:     def _warn_on_deprecated_language_fallback(self) -> "OpenVikingConfig":
437:         if self.language_fallback and self.language_fallback != "en":
438:             _get_config_logger().warning(
439:                 "Config field 'language_fallback=%s' is deprecated and has no effect; "
440:                 "remove it, or set 'output_language_override' to pin an explicit language.",
441:                 self.language_fallback,
442:             )
443:         return self
444:
445:     @model_validator(mode="after")
446:     def _validate_service_name(self) -> "OpenVikingConfig":
447:         """Validate and normalize the top-level service name."""
448:         self.service_name = normalize_service_name(self.service_name)
449:         return self

(Showing lines 400-449 of 1011. Use offset=450 to continue.)
</content>
...
**assistant [peer=github.com-tyvt-skills]**: **结论：配置已写入、服务已恢复、磁盘修补完成；末次复扫 CAND=0、SIDECAR_FOREIGN=0。**

| 项 | 结果 |
|----|------|
| **配置** | `C:\Users\Administrator\.openviking\ov.conf` 已加顶层 `"output_language_override": "zh"`（与 `OpenVikingConfig` 同级字段一致） |
| **服务** | `openviking-server.exe --config …\ov.conf`；`/health` **ok / 0.5.5** |
| **批量磁盘修补** | `ov_apply_cands_disk.py`：**18/18**（14 条 CAND + 4 个 resources 根 sidecar）；后又修 2 个英文 Session `.overview` + `ov_sidecar_all_apply` 2 个 **Entities Overview** 模板 |
| **复扫** | **CANDIDATES=0，SIDECAR_FOREIGN=0** |...

<!-- MEMORY_FIELDS
{
  "event_name": "ov.conf语言覆盖配置写入",
  "goal": "修正语言配置层级",
  "summary": "2026-12-11 在 C:\\Users\\Administrator\\.openviking\\ov.conf 加入顶层 \"output_language_override\": \"zh\"；确认该字段是 OpenVikingConfig 的顶层字段（open_viking_config.py 约 425-433 行），非空时强制记忆抽取与语义摘要/概览使用指定语言，旧 language_fallback 已废弃不再生效。",
  "ranges": "21-40,103-106",
  "source_extraction_id": "2f128f7f92ea440f9e2ef5d37148e4f0",
  "version": 1,
  "memory_type": "events"
}
-->