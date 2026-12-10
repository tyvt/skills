# tyvt skills（实体记录）
github.com-tyvt-skills 维护 GitHub 仓库，位于 D:\repository\skills，跟踪 origin/main，保存可复用 DSH skills、OpenViking 记忆快照和导入脚本。

## 描述与状态
- 2026-11-29T09:43:34+08:00 自描述审计有效，2026-11-29T15:42:46+08:00 复审有效，2026-11-29T19:19:55+08:00 再核查仍有效；当前是 D:\repository\skills 的 git 仓，memory_audit.py、openviking-data、scripts、dsh 等子目录与 git 结构吻合。
- 截至 2026-11-30，本地 main 领先 origin/main 3 个提交（含 11-25 未推送的 30209316）；新增本地提交 903d157dd（部署看板审计脚本公司域名 C2 豁免 + 注册表 dev/test 行变更，2 files +15/-1）。
- 因 github.com:443 连接被重置，fetch/ls-remote/push 三种形态均不可达，推送失败；网络恢复后执行 git -C D:/repository/skills push origin main 即可；脏文件仍未解决，批 2 草案待用户决策；相关卡片 tyvt_skills_20261114。
- 已推送提交：2026-11-13 75d14ff5；2026-11-10 86279dd0（zentao-analyzer SKILL.md submodule status）；2026-11-14 b3b9a7a1（plan 与批 1 验证）、ca2a29d9（批 1 配置实施）、21766e33（六组修复）、4e25406e（第二轮清理）。

## 评审与使用
- 2026-11-13 全量评审覆盖 19 个 skill 目录和 10 个 dsh 插件；报告在 .task-state\REVIEW-2026-11-13.md。
- grill-me、i-have-adhd、long-form-corpus-rewrite 于 2026-11-04 删除后，含 SKILL.md 的真实 skill 从 8 个降至 5 个。
- 2026-11-13 评级：instruction skills 8A/4B/0C，script skill zentao-analyzer C，dsh 插件多为 A；P0 运行时/大二进制问题包括 tool-error-today.json 和重复 PNG。
- 2026-11-14 调用数：zentao-analyzer 128、decision-options 22、token-frugal 7、tool-call-hygiene 4、tdd 1；2026-11-04 ~/.dsh/sessions 有 1602 个多帧 zstd 日志。

## 审计指引
- OpenViking 记忆审计历史、无效判定、跳过回写与交接链记录在 OpenViking Memory Audit 实体；各轮审计未改变记忆正文语义、未删除记忆、未提交 git 变更、未修改项目代码、未运行构建或测试。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "tyvt_skills",
  "source_extraction_id": "b31f96809829469695449447ec707b8f",
  "source_extraction_ids": [
    "06401e30356f44b7931a89723cf979f0",
    "56afe6d268ed4224b7de33d546af5e42"
  ],
  "version": 80,
  "memory_type": "entities"
}
-->