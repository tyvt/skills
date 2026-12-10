# OpenViking CLI（记录）


# OpenViking CLI
OpenViking 是记忆存储，其文件通过 `viking://` URI 寻址，并用 `ov` CLI 管理。

## 接口
- 记忆文件可通过实体类别目录下的 `viking://` URI 寻址。
- `ov mv` 把源记忆 URI 重命名为目标记忆 URI。
- `ov glob` 用于列出记忆实体根下的 `.md` 文件以做验证。

## 观察到的用法
- 受影响的根包括 `viking://user/default/memories/entities` 和 `viking://user/default/peers/github.com-tyvt-fund/memories/entities`。
- 中文 `.md` 文件名被成功用作目标 URI。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_tool",
  "name": "openviking_cli",
  "source_extraction_id": "3e78768d58664eb18b45f9215bfd1eac",
  "version": 1,
  "memory_type": "entities"
}
-->