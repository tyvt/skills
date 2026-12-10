# Falha de assinatura no deploy do HAP（记录）
Em 2026-12-07, o deploy do HAP com.zhishu.suxiaofu para o dispositivo falhou com o codigo 9568320 "no signature file" porque o build-profile.json5 nao referenciava signingConfig "default"; o assistente diagnosticou a causa e planejou restaurar a referencia.
# 2026-12-07 (Monday) ChatLog:
**user**: Install Failed: error: failed to install bundle.
code:9568320
error: no signature file.
打开签名配置
14:02:55.541: $ hdc shell rm -rf data/local/tmp/85214412dafa4a59b093ad3bb1dbe977
14:02:55.542: Launch com.zhishu.suxiaofu failed, starting handle failure progress
以下操作中发生错误：部署Hap...
...
**assistant**: 问题找到了：`build-profile.json5` 里 `"signingConfigs": []` 是空的，product 也没有 `signingConfig` 引用——所以 DevEco 构建时根本没签名，报 `no signature file`（9568320）。虽然 `.sign/sign-config.json5` 里有 debug 配置，但 product 没引用它就不生效。

让我确认一下这个错误码，并看看之前的备份里签名配置原本是怎么写的。
...
**assistant**: 根因找到了，不是你操作的问题，是项目配置被之前打 release 包时改过：

- `build-profile.json5:3` 里 `"signingConfigs": []` 是空的，product 也没有 `signingConfig` 引用 → DevEco 构建时没签名 → 装到手机报 `no signature file`（9568320）。
- `.sign/sign-config.json5` 里其实有 14:02 刚生成的新 debug 配置（新证书 `6Vx...=` 那套），但 build-profile 不引用它就不生效。
- 报错弹窗里的「**打开签名配置**」按钮，正是 DevEco 检测到签名配置缺失给的快捷入口。

修复只需让 `build-profile.json5` 重新引用上 debug 签名。两条路，你选一条：

<!-- MEMORY_FIELDS
{
  "event_name": "Falha de assinatura no deploy do HAP",
  "goal": "Registrar falha de deploy",
  "summary": "Em 2026-12-07, o deploy do HAP com.zhishu.suxiaofu para o dispositivo falhou com o codigo 9568320 \"no signature file\" porque o build-profile.json5 nao referenciava signingConfig \"default\"; o assistente diagnosticou a causa e planejou restaurar a referencia.",
  "ranges": "0-1,23,39",
  "source_extraction_id": "1332e5c6d74e463c8dd0d26a79f25f10",
  "version": 1,
  "memory_type": "events"
}
-->