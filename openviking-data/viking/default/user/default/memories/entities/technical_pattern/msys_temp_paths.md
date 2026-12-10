# MSYS Windows 临时路径
在 MSYS bash 与 Windows Python 之间共享的临时文件需要使用 Windows 风格路径，因为 `/tmp` 在两个环境中的解析方式不同。

## 问题
- 在 2026-12-08，一次 JSON 验证因 `FileNotFoundError: [Errno 2] No such file or directory: '/tmp/cyb_sens_baseline.json'` 失败（退出码 1）。
- MSYS shell 中的 `$TEMP` 为空，并且从 Windows Python 看，该文件在 `/tmp` 或 `C:/tmp` 都不可见。
- 该文件实际位于 `C:\Users\ADMINI~1\AppData\Local\Temp/cyb_sens_baseline.json`（Windows 的 `%TEMP%` 目录），已通过 `ls` 和 Python 路径检查确认，退出码为 0。

## 可用模式
- 使用具体解析后的路径，而不是 `/tmp`，将共享产物写入 Windows 的 `%TEMP%` 目录。
- 在重试读取该产物的命令之前，先确认具体的 Windows 临时路径存在。
- 写入 `%TEMP%` 的单用例输出已确认正常，并符合 artifact-outside-repo 规则。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->