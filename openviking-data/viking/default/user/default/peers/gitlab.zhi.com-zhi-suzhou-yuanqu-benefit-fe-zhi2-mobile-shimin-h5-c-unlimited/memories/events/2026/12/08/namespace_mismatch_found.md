# Summary
On 2026-12-08, the assistant found that zhi2-maintenance used Nacos namespace wuxi-huishan-product while zhi2-autonomy used suzhou-yuanqu-benefit; calls through the suzhou-yuanqu-benefit gateway to owner/listProjectApplyByProjectId were likely to fail because the local maintenance instance was not registered there.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 你用的nacos命名空间是什么？
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 两个服务用的命名空间不一样，而且都是代码里 `bootstrap.yml` 写死的，我没有改：

| 服务 | 命名空间 | 端口 | 注册结果 |
|---|---|---|---|
| `zhi2-autonomy` | `suzhou-yuanqu-benefit` | 9606 | 已注册 `192.168.1.129:9606` |
| `zhi2-maintenance` | `wuxi-huishan-product` ⚠️ | 9605 | 已注册 `192.168.1.129:9605` |

⚠️ 这里有问题：**`zhi2-maintenance` 的 `bootstrap.yml` 里写的是 `wuxi-huishan-product`（无锡惠山），而不是本链路的 `suzhou-yuanqu-benefit`**。它启动成功，是因为它读取的是无锡命名空间的那套配置（其中 `environment: suzhou-yuanqu-homeland`）。

这意味着：前端经 `suzhou-yuanqu-benefit` 网关调用 `zhi2-maintenance` 的 `owner/listProjectApplyByProjectId` 时，**大概率会路由失败**，因为苏州命名空间里没有这台本地实例。

另外补充两条已遇到并已解决的问题：
- `mvn` 在 MSYS 下无法启动（nohup 报 Win32 错误），我改用 `cmd.exe /c` 执行批处理脚本，构建结果为 BUILD SUCCESS。
- maintenance 首次启动报 `MalformedInputException`（Nacos YAML 中文无法解码），我加上 `-Dfile.encoding=UTF-8` 后启动成功。

请确认维护服务的命名空间怎么处理：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: {"answers":[{"id":"maint_ns","selected":[],"custom":"你看下分支是不是用错了，如果没用错就改yml"}]}

<!-- MEMORY_FIELDS
{
  "event_name": "namespace_mismatch_found",
  "goal": "Record Nacos routing risk",
  "summary": "On 2026-12-08, the assistant found that zhi2-maintenance used Nacos namespace wuxi-huishan-product while zhi2-autonomy used suzhou-yuanqu-benefit; calls through the suzhou-yuanqu-benefit gateway to owner/listProjectApplyByProjectId were likely to fail because the local maintenance instance was not registered there.",
  "ranges": "65-67",
  "source_extraction_id": "9a56a01a82df4750888e0d5049ca0443",
  "version": 1,
  "memory_type": "events"
}
-->