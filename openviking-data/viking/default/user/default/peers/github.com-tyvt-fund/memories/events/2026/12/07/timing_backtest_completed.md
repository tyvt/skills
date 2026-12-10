# 摘要
# Summary
On 2026-12-07, a temporary Python backtest script at C:\Users\Administrator\AppData\Local\Temp\ma10_backtest.py was created, run, and cleaned up. It tested month-end 10-month SMA versus 10-year SMA timing with next-day execution and cash interest at the government bond yield. Reported rows were: H30269 2009-09-30~2026-12-31 final value 17447, total return 74.5%, annualized return 3.3%, max drawdown -27.6%, in-market share 61%, buy-and-hold total return 199.9%, buy-and-hold annualized return 6.6%; 000922 2005-10-31~2026-12-31 final value 76658, total return 666.6%, annualized return 10.1%, max drawdown -33.4%, in-market share 56%, buy-and-hold total return 545.0%, buy-and-hold annualized return 9.2%; 930955 2006-09-30~2026-12-31 final value 69434, total return 594.3%, annualized return 10.0%, max drawdown -32.7%, in-market share 62%, buy-and-hold total return 688.5%, buy-and-hold annualized return 10.7%; 000688 2021-04-30~2026-12-31 final value 12332, total return 23.3%, annualized return 3.8%, max drawdown -30.7%, in-market share 47%, buy-and-hold total return 2.9%, buy-and-hold annualized return 0.5%; 000906 2007-10-31~2026-12-31 final value 16029, total return 60.3%, annualized return 2.5%, max drawdown -33.2%, in-market share 52%, buy-and-hold total return -18.1%, buy-and-hold annualized return -1.0%; 399006 2011-03-31~2026-12-31 final value 43200, total return 332.0%, annualized return 9.7%, max drawdown -62.1%, in-market share 49%, buy-and-hold total return 133.5%, buy-and-hold annualized return 5.5%. The equal-weight average annualized timing return was 6.6% versus 5.3% for buy-and-hold; the bond-yield range was 2002-01-31 to 2026-12-31 and the latest 10Y yield was 1.56%.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: <path>C:\Users\Administrator\AppData\Local\Temp\ma10_backtest.py</path>
<type>file</type>
<content>
Created file
</content>
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
================================================================================================================
����: ��ĩ���̼� > 10����SMA -> ����ָ��; < 10����SMA -> ���������ֽ�(��ծ�����ʴ���)
ÿָ����ʼ10000Ԫȫ��; ��ĩ���ź���������һ��; �ֽ�������=��ծ�������������¸���
================================================================================================================
ָ��          ����      ����                             ��ĩֵ      ������       �껯      ���س�     �ڳ�ռ��       �������������       ��������껯
----------------------------------------------------------------------------------------------------------------
��֤�����Ͳ���     H30269  2009-09-30~2026-12-31        17447    74.5%     3.3%    -27.6%      61%        199.9%         6.6%
��֤����        000922  2005-10-31~2026-12-31        76658   666.6%    10.1%    -33.4%      56%        545.0%         9.2%
�����Ͳ�100     930955  2006-09-30~2026-12-31        69434   594.3%    10.0%    -32.7%      62%        688.5%        10.7%
�ƴ�50        000688  2021-04-30~2026-12-31        12332    23.3%     3.8%    -30.7%      47%          2.9%         0.5%
��֤800       000906  2007-10-31~2026-12-31        16029    60.3%     2.5%    -33.2%      52%        -18.1%        -1.0%
��ҵ��ָ        399006  2011-03-31~2026-12-31        43200   332.0%     9.7%    -62.1%      49%        133.5%         5.5%
----------------------------------------------------------------------------------------------------------------
��Ȩƽ���껯: ��ʱ 6.6%  vs  ������� 5.3%
��ծ����������: 2002-01-31 ~ 2026-12-31, ����10Y 1.56%

[exit code: 0]
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
cleaned

[exit code: 0]


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "timing_backtest_completed",
  "goal": "record timing backtest",
  "summary": "On 2026-12-07, a temporary Python backtest script at C:\\Users\\Administrator\\AppData\\Local\\Temp\\ma10_backtest.py was created, run, and cleaned up. It tested month-end 10-month SMA versus 10-year SMA timing with next-day execution and cash interest at the government bond yield. Reported rows were: H30269 2009-09-30~2026-12-31 final value 17447, total return 74.5%, annualized return 3.3%, max drawdown -27.6%, in-market share 61%, buy-and-hold total return 199.9%, buy-and-hold annualized return 6.6%; 000922 2005-10-31~2026-12-31 final value 76658, total return 666.6%, annualized return 10.1%, max drawdown -33.4%, in-market share 56%, buy-and-hold total return 545.0%, buy-and-hold annualized return 9.2%; 930955 2006-09-30~2026-12-31 final value 69434, total return 594.3%, annualized return 10.0%, max drawdown -32.7%, in-market share 62%, buy-and-hold total return 688.5%, buy-and-hold annualized return 10.7%; 000688 2021-04-30~2026-12-31 final value 12332, total return 23.3%, annualized return 3.8%, max drawdown -30.7%, in-market share 47%, buy-and-hold total return 2.9%, buy-and-hold annualized return 0.5%; 000906 2007-10-31~2026-12-31 final value 16029, total return 60.3%, annualized return 2.5%, max drawdown -33.2%, in-market share 52%, buy-and-hold total return -18.1%, buy-and-hold annualized return -1.0%; 399006 2011-03-31~2026-12-31 final value 43200, total return 332.0%, annualized return 9.7%, max drawdown -62.1%, in-market share 49%, buy-and-hold total return 133.5%, buy-and-hold annualized return 5.5%. The equal-weight average annualized timing return was 6.6% versus 5.3% for buy-and-hold; the bond-yield range was 2002-01-31 to 2026-12-31 and the latest 10Y yield was 1.56%.",
  "ranges": "113,115-127,129",
  "source_extraction_id": "47e06898525749eab2311e0ad2bfa28e",
  "version": 1,
  "memory_type": "events"
}
-->