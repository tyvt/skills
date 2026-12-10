
# Summary
2026-12-09，用户报告了更新后的提取文件和 JS 校验输出；在有保证金的案例中，JS 与 Python 在 -70%、未回本、距结束 3 天上一致，在精确峰值回本案例中约 -20%、2 天回本也一致；助手表示两个 JS 案例都通过，并转入浏览器验证。
# 2026-12-09（周三）聊天记录：
**user [peer=github.com-tyvt-fund]**: 文件 C:\Users\Administrator\AppData\Local\Temp\extract_dd_js.py 已成功更新。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
已提取第 834-986 行 -> C:\Users\Administrator\AppData\Local\Temp\fund_dd_js_check.js
{"mdd":-70,"days":null,"unrecovered":true,"daysToEnd":3}

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: JS 与 Python 一致（-70%，未回本 3 天）。我再验证一下审核人指出的 `>=` 回本案例。
**user [peer=github.com-tyvt-fund]**: The file C:\Users\Administrator\AppData\Local\Temp\extract_dd_js.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
extracted lines 834-986 -> C:\Users\Administrator\AppData\Local\Temp\fund_dd_js_check.js
with-deposit {"mdd":-70,"days":null,"unrecovered":true,"daysToEnd":3}
exact-peak-recovery {"mdd":-19.999999999999996,"days":2,"unrecovered":false,"daysToEnd":0}

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 两个 JS 案例都通过。现在进行必需的浏览器验证。


<!-- MEMORY_FIELDS
{
  "event_name": "js_drawdown_verified",
  "goal": "Verify JS parity",
  "summary": "On 2026-12-09, the user reported updated extraction files and JS check outputs; JS matched Python for the with-deposit case at -70%, unrecovered, 3 days to end, and for exact-peak-recovery at about -20%, recovered in 2 days; the assistant stated both JS cases passed and moved to browser verification.",
  "ranges": "1-9",
  "source_extraction_id": "624cfc720b04467c8385c3ef3c911067",
  "version": 1,
  "memory_type": "events"
}
-->