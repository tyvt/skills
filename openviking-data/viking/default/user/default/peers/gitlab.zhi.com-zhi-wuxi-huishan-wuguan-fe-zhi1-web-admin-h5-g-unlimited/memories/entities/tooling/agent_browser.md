# agent-browser（实体记录）


# agent-browser
用于 web 项目实机复现和只读取证浏览器自动化 skill。

## 用法
- 运行前先按已知精确路径 grep 加载 skill 参考文档；对已知精确参考路径的首次通道探测属豁免。
- 不受信任或自签名证书会导致导航失败；用 `--ignore-https-errors` 参数重启以继续。
- 2026-11-24 用于在 https://180.101.184.99:8280 上对任务 2768（惠山维修基金投票 URL）做只读复现。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "tooling",
  "name": "agent_browser",
  "source_extraction_id": "34843479341349bdb6b1873a2fb5df7e",
  "version": 1,
  "memory_type": "entities"
}
-->