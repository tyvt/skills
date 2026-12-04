# 苏住房 G 8165 登录 500 与阅读次数联调
禅道 1558 / task 3015 的阅读次数统计本地联调中，8165 登录 500 的根因已收窄到 Feign 调用失败而非账密错误。

## 联调目标
- 禅道 1558 / task 3015：用 agent-browser 打开 6 类已发布详情（?formMode=view），展示「阅读次数（共阅读人数）」且刷新递增，通过后推送前后端并在禅道 3015 附图
- 未完成待办：8165 稳定登录进详情 hash、6 类详情验收与阅读递增截图、用户确认后推送并禅道 3015

## 登录 500 根因
- 登录 500「登录时遇到问题…」对应 RemoteCompanyRecordFallbackFactory：userValidate 中 Feign getOrganAdminRoles（DATA_PROPERTY）失败走降级，不是账密错
- 端口 9211 实为 common-framework（非 data-property），直连 getOrganAdminRoles 返回 404
- 验证码用同一次 /code 的 captcha + uuid 可过校验；agent-browser 算术可识别但登录仍 500，登录钮曾被 toast 挡

## 环境配置现状
- 8165/8080/9610/9211 均在听
- nginx 的 security/system 现为 zhi-project-id: suzhufang；hop14 曾记 product0 下 curl 登录 200，与现配置可能不一致

## 下一步与交接
- hop27：起 data-property 或恢复 Feign 可达，和/或 nginx 改 product0 后 reload → 页内 fetch 登录写 Admin-Token → 用 hop24/25 有效 ID 进新闻详情验「阅读次数」
- 交接文档 D:/plan/苏住房后端/HANDOFF-CHAIN-禅道1558学习园地阅读人次统计后端-hop26-20261202-1035.md；下一跳 schedule-0fc28a9f… 约 2026-12-02 10:36 本地，target=new_once


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "suzhufang_8165_login",
  "source_extraction_id": "c0f87f77e6a3486fa2e026ecf6ff3880",
  "version": 1,
  "memory_type": "entities"
}
-->