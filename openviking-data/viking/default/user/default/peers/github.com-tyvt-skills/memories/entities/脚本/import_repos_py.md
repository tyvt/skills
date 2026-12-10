# import repos.py（实体记录）
Phase1 资源管道脚本，用于批量把仓库和子模块导入 OpenViking 资源库。

## 用途
- 全量发现仓库与子模块；实际代码在子模块时优先导入子模块，对无子模块仓库导入主仓。
- 排除他人的 worktree 与非业务目录。
- 通过 `ov add-resource` CLI 导入资源，不触发会话抽取链路。

## 调用方式
- `--check` 只扫描并校验清单、打印计划且不导入；`--check --json` 输出机器可读清单。
- `--dry-run` 打印将执行的 `ov` 命令且不导入。
- `--limit 2 --wait` 真实导入前 2 个目标作为首批验证；`--only <name> --wait` 只导入指定仓库。
- `--wait` 全量导入，后台分批运行。

## 导入与幂等
- 默认开启 `--skip-existing`，用 `ov ls <target>` 判断目标已存在则跳过。
- `--to` 精确 URI 为覆盖式；脚本默认用 `--parent-auto-create` 加固定 leaf 名，使重复投递指向同一 URI。
- 重复投递配合 skip-existing 实现“零新增”。

## 状态与依赖
- 中间状态写入工作区外缓存 `~/.dsh/cache/memory-pipeline/`，产物不落项目目录。
- 状态文件为 `~/.dsh/cache/memory-pipeline/import_state.json`，日志为 `~/.dsh/cache/memory-pipeline/import.log`。
- 配置文件为脚本同目录的 `config.yaml`，发现配置从 `discovery` 字段读取。
- 需要 PyYAML；缺少时打印 `ERROR: 需要 PyYAML (pip install pyyaml)` 并以退出码 2 结束。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "import_repos_py",
  "source_extraction_id": "e0ad0d2312e94f9d8cc3ce370dbaa61d",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "import_repos_py",
  "source_extraction_id": "e0ad0d2312e94f9d8cc3ce370dbaa61d",
  "version": 1,
  "memory_type": "entities"
}
-->