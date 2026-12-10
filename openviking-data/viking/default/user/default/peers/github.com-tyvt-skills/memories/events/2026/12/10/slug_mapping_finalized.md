# 摘要
After a cleanup pass on 2026-12-10, the Chinese slug mapping table `zh-slug-migrations.json` was ready with 234 entries; all target names contained Chinese (`pure_no_cjk=0`), no pure-English names remained, and technical slugs were retained for recognition.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 映射全部含中文，但正文抽取型命名带句首动词（如"是仓库中的一个文件…"）略别扭。做一次清洗改进，再看样本后进入试点。
**user [peer=github.com-tyvt-skills]**: total= 234 pure_no_cjk= 0
抽样:
   zentao_bug_6379.md => 禅道缺陷6379.md
   zentao_bug_6173.md => 禅道缺陷6173.md
   zentao_action_90036.md => 禅道操作90036.md
   zentao_6955.md => 禅道6955.md
   spec_1667.md => 规格记录_1667.md
   trade_signals_py.md => 可选的交易信号指标字段_trade_signals_py.md
   verification_receipt_table.md => 均在真实代码确认_verification_receipt_tab.md
   break_even_py.md => 盈亏平衡和最差成本计算_break_even_py.md
   price_gate_ablation.md => 价格闸门消融.md
   zentao_6968.md => 禅道6968.md
   zentao_7034.md => 禅道7034.md
   long_build_process.md => 长构建流程.md
   zentao_resolve_script.md => 生成写回命令的本地脚本_zentao_resolve_script.md
   layout_print_patterns.md => 布局与打印模式.md
   advice_engine_js.md => 分析实时行情并渲染建议卡片_advice_engine_js.md
   backtest_price_basis.md => 基金回测价格基准.md
   zentao_bug_6084.md => 禅道_Bug_6084.md
   openviking.md => 通过工具和访问的内容与记忆存储_openviking.md
**assistant [peer=github.com-tyvt-skills]**: 命名质量可接受（含中文、保留技术 slug 便于识别，全局无重名、纯英文 0）。映射表已就绪 `zh-slug-migrations.json`（234 条）。

先做小批量试点：选 3 篇（禅道类、代码类、中文标题类各一），执行 `ov mv` 并验证新 URI 可读、旧 URI 消失。


<!-- MEMORY_FIELDS
{
  "event_name": "slug_mapping_finalized",
  "goal": "Finalize Chinese slug mapping",
  "summary": "After a cleanup pass on 2026-12-10, the Chinese slug mapping table `zh-slug-migrations.json` was ready with 234 entries; all target names contained Chinese (`pure_no_cjk=0`), no pure-English names remained, and technical slugs were retained for recognition.",
  "ranges": "8-16",
  "source_extraction_id": "3e78768d58664eb18b45f9215bfd1eac",
  "version": 1,
  "memory_type": "events"
}
-->