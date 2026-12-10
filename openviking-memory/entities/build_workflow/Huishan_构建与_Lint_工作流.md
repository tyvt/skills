# Huishan 构建与 Lint 工作流
该构建与 lint 工作流记录了 Huishan Phase II G zhi2-web-admin 的稳定验证约束。

## 构建
- 每次改动前确认 build baseline。
- `npm run build` 超过了 orchestrator 的 180-second limit，需要后台执行并进行带日志的 polling。
- 2026-11-24 的 baseline 和改动后的 verify-build 均以 0 退出。

## Lint 与 Diff
- Root-level repository grep 被阻止，因此 grep 被限定在 submodule 范围内。
- ESLint 从 `zhi2-web-admin` cwd 运行，使用 parent repo 的本地 ESLint，因为 parent cwd 产生了 16 个 alias false positives。
- Commit lint-staged 仍然报告已有的 `@/` alias-resolution errors；Huishan/Suzhufang baseline differences 使用 `git merge-file`，whole-file conflicts 通常是 CRLF/LF 差异，通过规范化 line endings 解决。

<!-- MEMORY_FIELDS
{
  "category": "build_workflow",
  "name": "huishan_build_workflow",
  "source_extraction_id": "748827b492384189b6c34f2f0a091299",
  "version": 1,
  "memory_type": "entities"
}
-->