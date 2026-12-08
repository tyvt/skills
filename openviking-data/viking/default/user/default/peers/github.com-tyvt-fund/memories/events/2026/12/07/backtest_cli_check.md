# Summary
On 2026-12-07, the break-even and trade backtest CLI help checks loaded successfully and listed trade, break-even, and inception modes.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...OK valuation_trend_sell
OK sell_trailing
OK drop_to_buy
=== break-even CLI ===
usage: backtest.py [-h] [--mode {trade,break-even,inception}]

ͳһ�ز����

options:
  -h, --help            show this help message and exit
  --mode {trade,break-even,inception}, -m {trade,break-even,inception}
                        �ز�ģʽ��Ĭ�� trade��

  trade      ��ָ���������λز⣨trade_inception_present.md/html��
  inception  ��ָ�������ز⣨��ͬ python backtest.py --mode trade��
  break-even �ر�ʱ�伫�˲��ԣ�����Ͷ������׷�ٱ�������ֵ��

[exit code: 0]
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
=== trade CLI help ===
usage: backtest.py [-h] [--mode {trade,break-even,inception}]

ͳһ�ز����

options:
  -h, --help            show this help message and exit...

<!-- MEMORY_FIELDS
{
  "event_name": "backtest_cli_check",
  "goal": "Verify backtest CLI",
  "summary": "On 2026-12-07, the break-even and trade backtest CLI help checks loaded successfully and listed trade, break-even, and inception modes.",
  "ranges": "25-28,51-52",
  "source_extraction_id": "188d84ffbd5a4e54ab4b19ac6841841a",
  "version": 1,
  "memory_type": "events"
}
-->