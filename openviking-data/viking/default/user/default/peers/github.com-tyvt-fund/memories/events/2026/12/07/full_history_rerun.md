# Summary
On 2026-12-07, the full ablation was re-run over all available history, where sells actually occur, and output\ablation\cyb_dual_index_ablation.md was rewritten, completing in about 3 minutes.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 根因已找到：2015 年以来的区间完全没有任何卖出，因此 C 组全部静默退化为与基线相同。我会改用全历史区间重新运行，卖出实际上都发生在这一区间。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\scripts\ablation_cyb_dual.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\scripts\ablation_cyb_dual.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-c613d21960604d63 ("Re-run full ablation over all history")
**user [peer=github.com-tyvt-fund]**: �������� case: no_mid_range �� �ر������жηſ����ж���ֵ�輫�� = ���������ſ���
�������� case: no_sell �� �ر�ȫ����������ֵ���� + �ƶ�ֹӯ��
�������� case: no_extreme_sell �� ���رչ�ֵ��ֵ���㣨�����ƶ�ֹӯ��
�������� case: loose_trailing �� �ſ��ƶ�ֹӯ���س� 15%��25%��
�������� case: strict_trailing �� �ս��ƶ�ֹӯ���س� 15%��10%��
��д�� output\ablation\cyb_dual_index_ablation.md
[stderr]

real	2m53.940s
user	0m0.531s
sys	0m0.281s
[status: completed, exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "full_history_rerun",
  "goal": "Rerun ablation on full history",
  "summary": "On 2026-12-07, the full ablation was re-run over all available history, where sells actually occur, and output\\ablation\\cyb_dual_index_ablation.md was rewritten, completing in about 3 minutes.",
  "ranges": "95-104",
  "source_extraction_id": "968cb1fcf3504d3aa34abd669bbd3bae",
  "version": 1,
  "memory_type": "events"
}
-->