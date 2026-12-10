# tee 输出缓冲
将长时间运行的 test command 通过 `tee` 管道传输可能会缓冲输出，使一个实际上正在推进的 active job 看起来卡住。

## 诊断
- 2026-12-08，单个 case 在约 14 秒内完成（exit code 0），表明运行正常；早前完整 quick run 中感觉卡住是 `tee` pipe 造成的 output buffering，并非真正的 hang。
- 一个 background job 在仍在运行时似乎没有产生 output。

## 可用模式
- 使用 `python -u` 以 unbuffered 方式重新运行 long suites，将 logs 写入 Windows `%TEMP%` 目录，并在后台配合 heartbeat 运行。
- 判断 stall 前先检查 case scale：quick suite 有 37 个 cases（18 个 parameters × 2 个 endpoint tiers，加上 baseline），总计约 9 分钟。
- 不要假定没有输出的 piped job 已卡住；先用 expected runtime 和 unbuffered logs 验证。

<!-- MEMORY_FIELDS
{
  "category": "technical_patterns",
  "name": "tee_output_buffering",
  "source_extraction_id": "9d2414c9ee3345438e6b8587d6630866",
  "version": 1,
  "memory_type": "entities"
}
-->