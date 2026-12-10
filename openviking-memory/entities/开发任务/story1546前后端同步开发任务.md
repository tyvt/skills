# story1546-fe-be-dev 前后端同步开发任务

苏州市房地产检测V3后端仓库的长链开发任务，原始目标为用户原话「同步开始前后端开发」。

## 目标与验收
- 原始目标：同步开始前后端开发（用户原话逐字）
- 验收口径：后端 7 项编译通过 + 前端 12 页经验证门 + 3.1–3.11 接口联调
- 残余工作：mine 深化 + 提交 + 回写禅道附图
- 用户四项确认：scope=前后端同步；后端分支 feature/story1546-cend；applicantType 已补；SSO 先 mock 后补

## 关键决策与约束
- 隔离键只能用 APPLICANT_USER_ID，禁用 CREATE_USER（C 端 mock null）；null 不过滤返回全量，SSO 补真后自动隔离
- currentUserId() 返回 Long，注入 DTO/比对须 String.valueOf（null→null）
- 用户已确认实施（hop45）；提交推送+禅道回写默认在验证门确认后执行，仅明示暂不才跳过
- 前端验证门 P0 顺序：截图→自检→present+内嵌→用户确认→回写→最后清产物

## 环境与进展
- worktree：D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend，分支 feature/story1546-cend
- approved 计划 session-0193ff3d-3094-42e7-96d4-a991177cad60.md，sha256=9ec73ae4bfe606ed7cc4dd5195cf86af25ceec2dde27b642cd341dd60fb60c08，勿重审勿重问
- 截至 2026-12-10 hop52：步骤 1–7 源码落地，compile/package BUILD SUCCESS 4/4，presale 重启注册 Nacos 9213，jar 已核验为新包
- 当前阻塞：应用实际 datasource 未确认、APPLICANT_USER_ID 列未生效、/mine curl 500（无效的列名 APPLICANT_USER_ID）
- 交接链 chain_id=story1546-fe-be-dev，hop52，不设 maxHops，第 4 节非空则继续排下一跳


<!-- MEMORY_FIELDS
{
  "category": "开发任务",
  "name": "story1546前后端同步开发任务",
  "source_extraction_id": "fb96487fd9af405e9b22f5c23471d01d",
  "version": 1,
  "memory_type": "entities"
}
-->