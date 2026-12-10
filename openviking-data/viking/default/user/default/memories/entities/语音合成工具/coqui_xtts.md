# Coqui XTTS v2（记录）
XTTS v2 是 Coqui 推出的参考音频语音克隆模型，但原项目许可和依赖使其不适合本地商用打包。

## 状态与许可
- Coqui 公司于 2024-01 关闭，原仓库停止维护，仅由社区续命。
- XTTS v2 使用 CPML 非商用许可，商用授权已无处可买。

## 运行与集成
- 建议 3–5GB 显存，CPU 上速度很慢。
- 语音克隆需要 6 秒参考音频，难以做到实时播报。
- Python 集成依赖复杂，涉及 Python 3.10 和 torch 版本冲突风险。
- 打包为 exe 时需包含 torch 和几百 MB 到 GB 级模型，体积和依赖较大。

## 中文音色
- XTTS 主要依靠参考音频克隆，不提供固定模型包形式的中文音色库。


<!-- MEMORY_FIELDS
{
  "category": "语音合成工具",
  "name": "coqui_xtts",
  "source_extraction_id": "73ffcfcdc7be443ebb200a9a44995ce8",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "语音合成工具",
  "name": "coqui_xtts",
  "source_extraction_id": "73ffcfcdc7be443ebb200a9a44995ce8",
  "version": 1,
  "memory_type": "entities"
}
-->