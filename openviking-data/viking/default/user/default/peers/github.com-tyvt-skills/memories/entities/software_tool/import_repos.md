# import repos.py（实体记录）


# import_repos.py
memory-pipeline 中的 Python 脚本，使用 `ov add-resource` CLI 批量导入仓库和子模块到 OpenViking 资源库，不触发会话抽取链。

## 身份与位置
- 路径： `D:\repository\skills\scripts\memory-pipeline\import_repos.py`
- 读取 `config.yaml`（位于脚本旁）；发现根目录默认为 `D:/repository`
- 默认资源父节点为 `viking://~/resources/repos`
- 需要 PyYAML（`pip install pyyaml`），缺失时以退出码 2 退出

## 已确认的导入策略
- 用户确认的策略：全量发现，子模块优先（因为实际代码在子模块中），仅当主仓无子模块时才导入主仓
- 排除他人的 worktree 和非业务目录
- 使用 `ov add-resource`（CLI），不触发会话抽取链

## 使用模式
- `--check` 扫描并校验清单、打印计划但不导入；`--check --json` 给出机器可读输出
- `--dry-run` 打印将要运行的 `ov` 命令但不导入
- `--limit 2 --wait` 导入前两个目标作为首批验证；`--only <name> --wait` 导入指定的单个仓库
- `--wait` 以后台分批方式执行完整导入

## 幂等性与存储
- `--skip-existing` 默认开启，使用 `ov ls <target>` 跳过已存在的目标
- `--to` 配精确 URI 会覆盖，但脚本使用 `--parent-auto-create` 加固定叶子名，因此重复投递指向同一 URI、净增为零
- 中间状态保存在项目之外 `~/.dsh/cache/memory-pipeline/`（`import_state.json`、`import.log`）；产物不写入项目目录

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_tool",
  "name": "import_repos",
  "source_extraction_id": "6d4aa1d6589e4abe81978438516591a7",
  "version": 1,
  "memory_type": "entities"
}
-->