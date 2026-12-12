# skill A/B 扩展测试（三技能）
github.com-tyvt-skills 于 2026-12-12 为验证框架可迁移，对三个高价值 skill 做 bespoke 卡集与四臂扩展测试并聚合分数。

## 计划与环境
- 用户确认改 WS 描述与 CR 判据后，先分批测一批高价值 skill 验证框架可迁移：zentao-analyzer / dsh-explore / deploy-dashboard-audit 各建 bespoke 卡集（正例三档+近邻负例）、四臂元数据，跑 pilot + 聚合 + 四选一结论；每 skill 场景按各自问题定制，不复用模板。
- 环境：GW `http://127.0.0.1:3425/v1`，MODEL `workbuddy/deepseek-v4.1-flash`，BASE 要求产物用工具落盘、最终结构化答案用 JSON、不输出思考过程，SEEDS=[11,22,33]。
- pilot 进程（PID 34404，2026-12-12 10:06 启动）存活但慢（216 次调用，部分触 120s 超时），GW 单发 OK 200，属正常延迟而非卡死。

## 结果（scored rows=216、format_error=54、skills=3）
- zentao-analyzer：A=(0.923,12/13)、B=(0.909,10/11)、C=(0.938,15/16)、D=(1.0,11/11)、A−Cpt=5536。
- dsh-explore：A=(0.667,12/18)、B=(0.5,8/16)、C=(0.647,11/17)、D=(0.562,9/16)、A−Cpt=772。
- deploy-dashboard-audit：A=(1.0,10/10)、B=(1.0,9/9)、C=(0.533,8/15)、D=(0.6,6/10)、A−Cpt=5381。
- 数据保全：扩展 pilot 曾覆盖 `ab-v2.json` 为 216 行，先把扩展行另存 `results/ab-v2-expand-rows.json` 再将 `ab-v2.json` 恢复为 360 行，保证报告第五节自洽。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "skill_ab_扩展测试",
  "source_extraction_id": "4f1c1affe06447d594845e8fb840a8a0",
  "version": 1,
  "memory_type": "entities"
}
-->