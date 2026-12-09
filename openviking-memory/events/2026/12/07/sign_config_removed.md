# Summary
On 2026-12-07, the stale .sign/sign-config.json5 debug configuration was deleted and backed up under /tmp/suxiaofu-build-backup/ because it used the old bundle name and could override build-profile.json5.
# 2026-12-07 (Monday) ChatLog:
**user**: ...19 | - 已删除过期 `.sign/sign-config.json5`（DevEco 自动签名 debug 配置，旧包名+加密密码，优先于 build-profile.json5；备份在 /tmp/suxiaofu-build-backup/）。...
...
**user**: ...json5（已删，备份在 /tmp）。
43 | - 产物：entry/build/default/outputs/default/entry-default-unsigned.hap；signed-out/entry-default-signed....
...
**user**: ...json5。
58 | - 不要再全盘递归 grep 整个 D:/DevEco Studio（曾超时转后台）；定位 jar 用 find -maxdepth 或直接已知路径。
59 | - 不要改 entry/src/main/ets/pages/Index....

<!-- MEMORY_FIELDS
{
  "event_name": "sign_config_removed",
  "goal": "Remove signing config",
  "summary": "On 2026-12-07, the stale .sign/sign-config.json5 debug configuration was deleted and backed up under /tmp/suxiaofu-build-backup/ because it used the old bundle name and could override build-profile.json5.",
  "ranges": "16,32,42",
  "source_extraction_id": "7faddee8e1034138b4db69d930834372",
  "version": 1,
  "memory_type": "events"
}
-->