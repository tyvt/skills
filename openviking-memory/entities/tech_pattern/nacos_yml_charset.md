
# Nacos Yml 字符集启动失败
当 Nacos 加载的带中文注释的 yml 配置触发字符集错误和数据源配置缺失时，本地 zhi2-maintenance 启动失败。

## 解析错误
- 2026-12-08 14:05:25，启动 zhi2-maintenance 时，`NacosPropertySourceBuilder.loadNacosData` 针对 dataId zhi2-maintenance.yml、application.yml 和 shared-seata.yml（数据以中文注释 `# spring配置` 开头）记录了 `YAMLException: java.nio.charset.MalformedInputException: Input length = 1`。
- Nacos 属性源解析错误出现在 2026-12-08T14:05:25.585+08:00 和 14:05:25.643。

## 启动失败
- 上下文初始化被取消，出现 `sqlSessionUtil` -> `sqlSessionFactory` -> `dataSource` 的 `UnsatisfiedDependencyException`，最终以 `CannotFindDataSourceException: dynamic-datasource can not find primary datasource` 结束；随后在 2026-12-08 14:05:31 出现“Application run failed”。
- Seata 的 NettyClientChannelManager 记录了 `Failed to get available servers: service.vgroupMapping.default_tx_group configuration item is required`（`ConfigNotFoundException`）。

## 配置检查
- Nacos 配置端点返回 http=200；maint.yml 为 2954 字节、application.yml 为 2042 字节，均为有效 UTF-8、无 BOM、LF 换行（application.yml 含中文注释，如 sentinel 和 feign 配置说明）。
- `iconv` 不可用（“niu: line 1: iconv: command not found”）；maint.yml 尾部显示 `environment: suzhou-yuanqu-homeland`。
- 一个用于拉取 Nacos 配置的 Python 单行脚本因 Windows 临时路径触发了 `SyntaxError: unterminated string literal`。

## 服务器目标
- 维护服务器作为后台任务 `bash-245aa307f5bc456a`（“Start zhi2-maintenance server”）启动，启动后检查 9605 端口。


<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "nacos_yml_charset",
  "source_extraction_id": "ee1d50125ce847adb56f2a9d1c0c3a0e",
  "version": 1,
  "memory_type": "entities"
}
-->