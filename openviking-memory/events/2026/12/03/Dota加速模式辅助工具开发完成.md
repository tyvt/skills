# Summary
2026-12-03，用户要求开发本地模拟的 Dota2 加速模式辅助工具；助手完成开发，代码落在 D:\repository\dota2-helper，含服务端、模拟器、离线缓存与配置文件；编译、selftest、端到端与 TTS mock 验证均通过，TTS_ENABLED=0 可关播报；工作区非 git 仓库未提交。
# 2026-12-03 (Thursday) ChatLog:
**user**: 你现在是我的 coding agent，按下面需求开发，不要启动 Dota2、不要依赖真实 GSI 服务，全部本地模拟。

需求说明：
目标项目：Dota2 加速模式辅助工具，后续对接 Dota2 GSI，当前先做模拟版本。
整体模块：
1. GSI 模拟推送服务：本地 HTTP POST 服务，模拟 Dota2 GSI 推送 JSON。
   - 路由：POST /，端口 53000
   - 模拟两类阶段：
     a) 选人阶段（draft）：包含 draft 区块，输出双方全部英雄列表（radiant、dire），包含英雄 id、英雄名字；
     b) 对局进行阶段：包含 map、player、hero、abilities、items 区块，只填充本地玩家自身数据：当前金币、等级、复活状态、技能等级/CD、身上装备；
   - 写一个模拟发送器（单独脚本），周期性往 127.0.0.1:53000 发送模拟 GSI payload，支持切换【选人阶段 / 对局阶段】，可以修改模拟英雄、金币、装备用来测试。
   - 模拟数据结构尽量贴合社区标准 Dota2 GSI 格式，字段名称和之前沟通的一致。
2. OpenDota 离线数据模块：
   - 编写脚本，提前拉取 OpenDota Turbo（加速模式）英雄数据，保存为本地 JSON 缓存；
   - 提供查询函数：输入【我方英雄 + 敌方英雄列表】，返回推荐加点顺序、出装时序；
   - 增加简单兜底逻辑：如果该英雄没有加速模式数据，回落普通模式数据；
   - 只在启动时拉一次/定时后台拉取，对局中不请求外网 API。
3. TTS 语音播报模块：
   - 使用 edge-tts，跨平台；
   - 封装 speak 函数，支持文本队列防抖，避免连续多条播报刷屏；
   - 触发时机：
     - 选人结束识别到阵容后：播报本局阵容 + 推荐路线、加点；
     - 检测到玩家金币满足下一件推荐装备时播报提示；
     - 英雄升级时播报技能加点建议；
4. 主接收逻辑：
   - 接收 GSI POST 数据，解析 draft 拿到阵容；对局中持续解析 player、hero、items、gold；
   - 对比本地推荐表，判断是否触发语音；
   - 控制台打印日志，标注来源是模拟 GSI；
   - 解耦：后续只需要替换掉模拟数据源，接入真实 Dota GSI 即可，业务逻辑不用大改。

输出要求：
输出完整可运行 Python 代码，拆成：
- gsi_server.py：接收服务 + 业务解析、推荐判断、TTS 触发
- gsi_simulator.py：模拟发送脚本，可以单独运行，切换阶段、修改参数
- opendota_cache.py：拉取和读取本地缓存
- 附带简单使用说明、依赖清单。

额外约束：
- 不要加入任何游戏内存读取、注入、截图 OCR 逻辑；
- 模拟 payload 尽量贴近真实 GSI，方便后续无缝切换真实数据；
- 代码加注释，变量命名清晰，方便后续迭代；
- 增加开关：可以一键关闭语音播报，只打印日志。
...
**assistant**: 已完成，全部代码落在 `D:\repository\dota2-helper`，全本地模拟，未启动 Dota2、未接真实 GSI、无内存读取/注入/OCR。

**交付文件**
- [gsi_server.py](D:/repository/dota2-helper/gsi_server.py) — aiohttp `POST /`（53000），draft/对局解析、幂等判断、三类触发、内存 TTS
- [gsi_simulator.py](D:/repository/dota2-helper/gsi_simulator.py) — 可切换 draft/game、改英雄/金币/等级/装备，支持单帧/周期/交互
- [opendota_cache.py](D:/repository/dota2-helper/opendota_cache.py) — Turbo 缓存、离线查询与 Turbo→普通→模板→LLM 兜底
- [config.toml](D:/repository/dota2-helper/config.toml) — 语音/大模型/缓存更新三个开关
- [README.md](D:/repository/dota2-helper/README.md)、[requirements.txt](D:/repository/dota2-helper/requirements.txt)

**验证结果**（均通过）
- `py_compile` 三文件；`opendota_cache.py selftest` 4 项（turbo / normal 回落 / 缺缓存 / 坏缓存）
- 端到端日志：`[模拟GSI] 阵容锁定`、`TRIGGER/金币`（1500≥1400）、`TRIGGER/升级`（5→6）；重复 draft 未重播；坏 JSON 返回 400 且状态不变；`/health` 200
- TTS 用 mock 验证队列去重（3 次 speak → 2 次播放）；音频走 `BytesIO`，无临时文件
- 依赖按约束仅 pip 包：aiohttp、edge-tts、soundfile、sounddevice、pygame(降级)、tomli(py<3.11)

**待定项**
- 工作区非 git 仓库，本轮未提交/推送。
- 本机缺 `edge_tts`/`sounddevice`/`pygame`，实际出声需先 `pip install -r requirements.txt`；关闭播报用 `TTS_ENABLED=0`，只打日志。

<!-- MEMORY_FIELDS
{
  "event_name": "Dota加速模式辅助工具开发完成",
  "goal": "完成辅助工具开发",
  "summary": "2026-12-03，用户要求开发本地模拟的 Dota2 加速模式辅助工具；助手完成开发，代码落在 D:\\repository\\dota2-helper，含服务端、模拟器、离线缓存与配置文件；编译、selftest、端到端与 TTS mock 验证均通过，TTS_ENABLED=0 可关播报；工作区非 git 仓库未提交。",
  "ranges": "0-9,93-102",
  "source_extraction_id": "2cdf912aa47942798e3c842a6cade10c",
  "version": 1,
  "memory_type": "events"
}
-->