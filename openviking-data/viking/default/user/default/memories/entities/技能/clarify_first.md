# 不确定先问（clarify-first）
clarify-first 是 dsh 技能集合中的一项提问规范，要求凭据与外部地址类信息缺失时先问用户而非猜测。

## 定位与原则
- 位于 dsh\skills\clarify-first，基准目录 C:\Users\Administrator\.，相对路径先按基准目录解析再使用。
- 只解决“哪些信息必须问用户”，不负责“怎么弹框”；提问一律走 decision-options 的 ask_user_question 选项框。
- 核心判断：凭据与外部地址猜错代价远高于问一次；缺口出现时先问再做，不检索试错、不硬编码默认值。

## 必须问的信息
- 凭据：账号、密码、token、api key、私钥/密钥、验证码渠道。
- 仓库：仓库地址、分支名、目标 worktree、子模块归属。
- 部署/环境：部署地址、环境名（测试/预发/生产）、端口、域名。
- 数据库/中间件：连接串、库名、实例名、Redis/Kafka 地址。
- 外部服务：第三方 API 的 URL、回调地址、AppId/Secret；以及任何无法从上下文或代码推断且猜错代价高于一次提问的信息。

## 可自答的信息
- 能 grep/read/glob 得到的代码事实（方法名、字段、目录结构）。
- 现有配置文件、.env、系统参数中可读到的默认值，以及公开约定、框架标准做法、明显唯一的实现路径。
- 用户上一轮已明确给出的信息，不重复问。

## 提问规范
- 判据须同时满足才问：① 没有它结果无法唯一推进；② 代码/配置/历史里确实拿不到；③ 猜错要返工或造成污染。
- 一次问清：同类缺口合并成一次 ask_user_question（多个 question，≤3），不挤牙膏式追问。
- 按 decision-options 规范：2–4 个选项、推荐项置顶并标“（推荐）”、每个选项写清代价。
- 密码/token 等敏感值让用户自己填（custom），不给猜测选项；正文说清“为什么需要 / 缺它卡在哪”，选项框只放要拍板的内容。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "clarify_first",
  "source_extraction_id": "a0f173b7f4d4450aa9abe22772493759",
  "version": 1,
  "memory_type": "entities"
}
-->