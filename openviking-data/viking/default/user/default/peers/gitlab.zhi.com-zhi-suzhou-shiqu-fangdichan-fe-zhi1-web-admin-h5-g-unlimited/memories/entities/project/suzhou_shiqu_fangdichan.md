# 苏州市房地产监测（suzhou-shiqu-fangdichan zhi1-web-admin）
苏州 shiqu-fangdichan 前端单仓，GitLab 项目为 `gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi1-web-admin-h5-g-unlimited`，本地路径 `D:/repository/苏州市房地产监测/`。

## 仓库结构
- 采用多应用（monorepo）结构，业务代码位于 `apps/chanpin`，登录页为 `apps/chanpin/src/views/login-suzhou.vue`。
- 本轮作业分支为 `suzhou-shiqu-fangdichan-ops-v1.20.5`。

## 登录页要点
- 登录页有 `mobile`（手机登录）与 `account`（账号登录）两个页签；`account` 是合法页签值，第 338 行有对应登录逻辑、第 255-257 行注释提及。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "project",
  "name": "suzhou_shiqu_fangdichan",
  "source_extraction_id": "7103b5419a8440d4b2481841f8f18c75",
  "version": 1,
  "memory_type": "entities"
}
-->