
- 只用 read 工具配 offset/limit 读取源文件；禁止用 pwsh Get-Content 读源文件，因为绕过 read 裁剪与 spill 会填满上下文.
- 用 grep 在 HTML/JSON 中定位关键标签，用 read 继续读取 spill 文件，不用 pwsh 做二次转存.
- 定位未知路径时先用单次 glob（如 **/.env* and **/permission.js); 禁止连续超过 3 次 Get-ChildItem 目录猜测.
- 当关键源码行被工具脱敏（token/密码）时，不据掩码构造 edit 的 old_string；而是用脚本按行号重建，并用断言校验锚点.
- 当精确路径读取被探索门禁拦截时，适用 "direct narrow read by main controller" 豁免，把形态从 read 改为 pwsh 对该单文件精确读取，不做整目录探索，也不放弃读取文档.
- 当 glob 在受保护容器根（如 D:\repository or C:\Users\Administrator\.dsh), 改用 pwsh 做窄范围名称搜索并限制深度，不横扫工作区根目录.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "source_file_reading",
  "source_extraction_id": "7f7eb3911112412b8e0c07cf29567ff3",
  "version": 1,
  "memory_type": "preferences"
}
-->