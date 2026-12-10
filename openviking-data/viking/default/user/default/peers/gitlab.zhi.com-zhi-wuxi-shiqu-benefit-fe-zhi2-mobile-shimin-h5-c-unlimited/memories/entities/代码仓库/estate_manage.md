# estate-manage（实体记录）
无锡市区小程序嵌入H5 对应的后端仓库；2026-11-30 核对 `develop/v2.6.2-wuxisanzi` 分支的业主决策接口实际返回。

## 决策 URL 接口
- `getToken` 返回 `{appid, token, time, expires}`。
- `getH5VoteUrl` 返回 `{url}`。
- 两个接口均包在 `JsonResult{code, msg, data}` 中。

## 错误处理
- 后端错误同样以 `JsonResult{code, msg, data}` 返回。
- 前端 API 拦截器在 `code != 200` 时 reject 整个响应对象，需从 `e.data` 读取原始后端返回。

## 关联
- 供 `zhi2-mobile-shimin-h5-c-unlimited`（子模块 `dev_wuxi-sfb`）首页「业主决策」跳转使用。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-shiqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "代码仓库",
  "name": "estate_manage",
  "source_extraction_id": "2c500c0158c14cbaa52c654b25b10c1f",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-shiqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "代码仓库",
  "name": "estate_manage",
  "source_extraction_id": "2c500c0158c14cbaa52c654b25b10c1f",
  "version": 1,
  "memory_type": "entities"
}
-->