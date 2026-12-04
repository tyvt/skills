# 自治业务接口验证环境
惠山二期G 自治功能的实机验证涉及本地 8120 入口、dev 域名与 localhost:9606 后端，当前自治业务接口不可用。

## 验证入口与登录
- 本地入口 `http://localhost:8120` 可达（HTTP 200），是 agent-browser 一直使用的验证入口，登录态下首页待办能渲染出标题
- 登录验证码为算术题（如 `3+4=?=7`、`8+6=?=14`），答错会触发提示并刷新图片
- 登录按钮常被 span 覆盖层遮挡，改用验证码框按回车提交
- dev 域名（用户 2026-11-30 提供，确认可登录）裸请求自治接口返回 401，带签名头经浏览器拿到 SPA HTML（假 200），浏览器侧报 `ERR_BLOCKED_BY_CLIENT`

## 自治后端状态
- 自治后端本地地址 `localhost:9606` 不可用：curl HTTP=000、exit 7（hop4~hop26 持续）
- 本地 8120 登录态下自治业务接口全部 502：`decisionManage`、`decision/page`、`decisionRange/listForManage`、`resultViewPermission`
- 字典接口返回 200，说明网关正常、自治后端服务自身 502
- 详情页基本信息全为 `-`、表决项「暂无数据」并弹「异常提示：Request failed with status code 502」
- 登录可达 ≠ 自治数据接口可达：无法走到「表决完成 → 维护表决结果」流程，无法产出真实修复验证证据

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "autonomous_api_verify",
  "source_extraction_id": "d74d2e2d78e2454b852b8ecaf4c7d2d2",
  "version": 1,
  "memory_type": "entities"
}
-->