# 建议 timestamp 格式
fund 仓库 2026-12-07 的工作对 advice_engine.js 的 timestamp 字段进行了格式化，使严格的 14 位数字值变为可读的日期时间，而其他值保持不变。

## 计划与评审
- 会话于 2026-12-07 06:11-06:14 在 `D:\repository\fund` 中进行；这是一个纯 Python 项目，没有 `package.json` 或构建脚本，因此构建门禁 `npm run build` 不适用，基线使用 Python 语法检查加测试。
- 计划文件 `D:\plan\fund\session-45b89772-34b1-4677-b4a6-40ca3660d30f.md`；评审由 cursor/grok-4.7@256k 给出 PASS 76/100，0 个 P0 阻断项，approved_sha256 `41922398f041777189f60e8e9434adab931184c311846a8e443d95302b88c0ee`，approved_version 1。
- 评审提出了 3 个 P1 问题：为 14 位数字/带连字符/空输入添加 node 断言，复用现有的第三个代码块格式化逻辑，并明确带有内联输出验证的重新生成命令；随后用户确认实施。

## 实现
- `web/advice_engine.js:54` 从 `var time = f.length > 30 ? f[30] : null;` 改为格式化后的版本：只有严格的 14 位数字值会转换为 `YYYY-MM-DD HH:MM:SS`，其他值保持不变。
- 第三个代码块的格式化函数加载时间晚于第一个代码块，无法直接调用，因此重新实现了相同规则，以保持两者一致。
- 仓库中未添加 JS 测试文件；改用了一次性 node 断言脚本。

## 验证与重新生成
- 基线通过：`py_compile` OK，`node --check` OK，13 个测试在 0.45s 内通过。
- 对 14 位数字、带连字符和空输入的 node 断言全部 PASS：`20261207140633` 变为 `2026-12-07 14:06:33`，而带连字符和空值保持不变。
- `backtest_html.py` 是被调用的模块，没有独立入口；`save_backtest_html` 会保留现有的 daily-advice 块，因此无需进行完整的 `python backtest.py -m trade` 重新生成。
- `push.py` 使用实时数据刷新了 `output\backtest\trade_inception_present.html` 并退出 0；在交接时，检查 inline JS 是否包含新逻辑仍待完成，尚未提交或推送任何内容。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "advice_timestamp_format",
  "source_extraction_id": "d0c1a38f672f4fff8bc57b546a2c8492",
  "version": 1,
  "memory_type": "entities"
}
-->