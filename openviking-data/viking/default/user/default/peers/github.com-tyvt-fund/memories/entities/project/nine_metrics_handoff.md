
# 九项指标交接
交接链文档记录了 2026-12-05 回测九项指标重构的 P0 成本、提交状态与后续工作。

## 交接
- 等效成本在上限处为 1.05M，为 10 跳中的第 1 跳。
- 九节文档是 D:/plan/fund/HANDOFF-CHAIN-回测HTML红框九项指标-hop1-20261205-110309.md。
- 下一跳是 session-6358039b…；投递发生在 11:03:47，使用 new_once，从第 1 跳传到第 2 跳，会话按硬指令停止。

## 提交与推送
- 用户明确要求提交并推送，无需二次确认。
- 只有 backtest_html.py 变更（新增 173 行、删除 44 行，无子模块），上游是 origin/master，git commit 作为本地代码提交成功。
- git push origin master 首次遇到瞬时网络重置，随后确认 github.com:443 连接失败（curl 20 秒超时）；gh-proxy.com 镜像可达，但推送挂起超过 10 分钟，判定为交互式凭据提示；正在排查凭据，推送未完成。
- 后续工作是把推送恢复到 origin/master、核对远端 head，并清理 _regen_html.py 与 _check.js。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "nine_metrics_handoff",
  "source_extraction_id": "b67e26fa3a8b4068af19a61cbc437b2a",
  "version": 1,
  "memory_type": "entities"
}
-->