# OpenViking 中文语言覆盖补丁
OpenViking 本地部署中强制中文输出的配置项与会话概览补丁集合，2026-12-11 用户要求纳入 dsh/patches 可复现文档。

## 配置字段
- `output_language_override` 是 `OpenVikingConfig` 的顶层字段（定义于 `C:\Program Files\Python310\Lib\site-packages\openviking_cli\utils\config\open_viking_config.py`，约第 425-433 行）；非空时绕过基于内容的语言检测，强制记忆抽取与语义摘要/概览使用指定语言。
- 取值示例包括 `en`、`zh-CN`、`ja`；留空则按内容自动检测；旧字段 `language_fallback` 已废弃且不再生效（非 en 时仅告警）。
- `C:\Users\Administrator\.openviking\ov.conf` 已加入顶层 `"output_language_override": "zh"`，与 OpenVikingConfig 同级；层级放错会导致该字段不生效。

## 会话概览补丁
- `C:\Program Files\Python310\Lib\site-packages\openviking\session\session.py` 的 `_generate_overview`（约第 4316 行）新增中文分支：读取 `get_openviking_config().output_language_override`，以 `zh` 开头时生成「# 会话目录结构 / ## 文件说明 / ## 访问方式」等中文内容，否则保留英文原文。
- 新会话中文 `.overview` 依赖重启后的服务与 `output_language_override: zh`；pip 升级 openviking 会覆盖该补丁，需留存补丁副本。
- 2026-12-11 用户要求把该配置与补丁写入可复现文档，按 `dsh/patches/openviking-embed-retry` 的既有模式编排副本与 README；相关改动位于 `~/.openviking` 与 `%TEMP%\ov_*.py`，不进入 skills git 仓。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "OpenViking系统",
  "name": "openviking_zh_patch",
  "source_extraction_id": "2f128f7f92ea440f9e2ef5d37148e4f0",
  "version": 1,
  "memory_type": "entities"
}
-->