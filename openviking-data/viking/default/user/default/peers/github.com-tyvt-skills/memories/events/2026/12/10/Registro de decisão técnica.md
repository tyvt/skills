# Registro de decisão técnica（记录）
Em 2026-12-10, a decisão de usar shell=false na chamada spawnSync em scripts/pm.mjs (commit 4af9b6c46246da4cc64d2b0e04489c69dfa15210 do repositório 苏住房G) foi validada e gravada como suzhufang-spawn-sync-shell-false em viking://user/default/memories/entities/decisions/, com WRITE_EXIT=0.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...fix(pm): 修复生成图标 sprite 时路径空格问题
- 修改 spawnSync 调用，shell 参数改为 false，避免路径空格导致命令截断
- 确保使用 process.execPath 和参数数组传入，提升跨平台兼容性...
...
**user [peer=github.com-tyvt-skills]**: <path>C:\Users\Administrator\AppData\Local\Temp\phase0-sprite-shell-decision.md</path>
<type>file</type>
<content>
Created file
</content>
...
**user [peer=github.com-tyvt-skills]**: У��ͨ��: decision_id=suzhufang-spawn-sync-shell-false source_repo=��ס��G commit_sha=4af9b6c46246da4cc64d2b0e04489c69dfa15210
=== check passed, writing ===
У��ͨ��: decision_id=suzhufang-spawn-sync-shell-false source_repo=��ס��G commit_sha=4af9b6c46246da4cc64d2b0e04489c69dfa15210
д�벢���سɹ�: viking://user/default/memories/entities/decisions/suzhufang-spawn-sync-shell-false.md
WRITE_EXIT=0

<!-- MEMORY_FIELDS
{
  "event_name": "Registro de decisão técnica",
  "goal": "Registrar decisão no pipeline",
  "summary": "Em 2026-12-10, a decisão de usar shell=false na chamada spawnSync em scripts/pm.mjs (commit 4af9b6c46246da4cc64d2b0e04489c69dfa15210 do repositório 苏住房G) foi validada e gravada como suzhufang-spawn-sync-shell-false em viking://user/default/memories/entities/decisions/, com WRITE_EXIT=0.",
  "ranges": "66,77,79-81",
  "source_extraction_id": "907b64f7129a4bd28e72ed1ec53748d4",
  "version": 1,
  "memory_type": "events"
}
-->