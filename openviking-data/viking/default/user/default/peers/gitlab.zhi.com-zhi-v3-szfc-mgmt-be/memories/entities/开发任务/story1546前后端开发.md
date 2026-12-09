# story1546前后端开发
该任务是围绕租赁一件事 H5 与后端同步开发的任务链。
## 范围与目标
- 用户原话为“同步开始前后端开发”。
- 验收聚焦后端编译通过、前端页面按设计稿视觉还原并通过截图对比、接口联调。
## 路径与链路
- chain_id=story1546-fe-be-dev，hop=7；前端项目位于 D:/repository/苏州市区租赁一件事H5。
- 后端 worktree 位于 D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend。
- 设计稿根目录为 C:/Users/Administrator/Downloads/C端租赁/C端租赁。
- 部署面板数据库为 D:/repository/skills/deploy-env/registry.sqlite，suzhou-lease-h5/local 对应 8202 端口，看板端口为 8099。
## 硬约束
- 前端验证门要求逐页按设计稿代码还原并截图对比；骨架方案已被否决。
- 增量计划须经 plan_review 与 ask_user_question 人工确认后才可编辑或写入文件。
- 调度 DTSTART 需现算现用且严格晚于当前时刻，目标为 new_once，提示词禁带 maxHops。
## 已知坑
- 后端编译须用 JDK21 并先清理 target；master.xml 新增脚本须加 changeSet 与 columnExists 守卫，达梦查列用 USER_TAB_COLUMNS。
- gen_nginx_sites.ps1 用 pwsh 7；agent-browser 使用原生 exe 并在同一 shell 串行执行；uni-push overrides=8001 勿降主版本，uni.scss 不要 import，easycom 规则已在 pages.json。
- 设计稿 _7 约 412KB 勿整读；17 份 config 已比对一致无需重比；终端中文乱码加 PYTHONIOENCODING=utf-8。
- 改动一律在 worktree；过程产物落临时目录，前端截图确认前禁删；_review.json 与 RegulatorProjectBuildMapper.xml 是前序产物勿动。
- 不重做单位承租/出租、统一社会信用代码、房屋归属发起人校验、企业档案分支、管理端接口改动和单位页。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "开发任务",
  "name": "story1546前后端开发",
  "source_extraction_id": "8b34da9b3fcc4c73b3d2ac1049a9ef18",
  "version": 1,
  "memory_type": "entities"
}
-->