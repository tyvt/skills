# Summary
On 2026-12-07, the full 12-case dual-index ablation for 399006 and 000688 ran in about 3 minutes and wrote output\ablation\cyb_dual_index_ablation.md, covering 2015-01-01 to present with a 20-trading-day trigger-gap window; cases comprised baseline plus A buy-gate, B price-position, and C sell-side ablations.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 基线在 15 秒内跑完，并得到两个指数的有效数值。现在运行完整的 12 组测试。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-c247d6d92cf041cb ("Run full 12-case ablation suite")
**user [peer=github.com-tyvt-fund]**: preflight У��ͨ�� 17 ��
�������� case: baseline �� ȫĬ�ϲ���
�������� case: no_peg �� �رչ�ֵբ�ţ�399006 PEG ���޼��� / 000688 ��ծ�����λ 0��
�������� case: no_price �� �رռ۸�λ��բ�ţ���͵������輫��
�������� case: no_market �� �رմ��� PE ��λբ�ţ���ֵ 0 = ��բ��
�������� case: no_year_range �� �رս�1������բ�ţ����������輫��
�������� case: no_drawdown �� �رվ�ߵ�س�բ�ţ��� 000688 �и��399006 �� N/A��
�������� case: no_trend �� �ر� MA ����բ�ţ�б����ֵ�輫����
�������� case: no_mid_range �� �ر������жηſ����ж���ֵ�輫�� = ���������ſ���
�������� case: no_sell �� �ر�ȫ����������ֵ���� + �ƶ�ֹӯ��
�������� case: no_extreme_sell �� ���رչ�ֵ��ֵ���㣨�����ƶ�ֹӯ��
�������� case: loose_trailing �� �ſ��ƶ�ֹӯ���س� 15%��25%��
�������� case: strict_trailing �� �ս��ƶ�ֹӯ���س� 15%��10%��
��д�� output\ablation\cyb_dual_index_ablation.md
[stderr]

real	2m56.662s
user	0m0.703s
sys	0m0.219s
[status: completed, exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 12 组测试全部在约 3 分钟内跑完。现在读取结果。

<!-- MEMORY_FIELDS
{
  "event_name": "cyb_ablation_completed",
  "goal": "Complete 12-case dual-index ablation",
  "summary": "On 2026-12-07, the full 12-case dual-index ablation for 399006 and 000688 ran in about 3 minutes and wrote output\\ablation\\cyb_dual_index_ablation.md, covering 2015-01-01 to present with a 20-trading-day trigger-gap window; cases comprised baseline plus A buy-gate, B price-position, and C sell-side ablations.",
  "ranges": "27-37",
  "source_extraction_id": "968cb1fcf3504d3aa34abd669bbd3bae",
  "version": 1,
  "memory_type": "events"
}
-->