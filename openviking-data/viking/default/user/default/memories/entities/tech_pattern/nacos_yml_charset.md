# Nacos Yml Charset Startup Failure
Local zhi2-maintenance startup fails when Nacos-loaded yml configs with Chinese comments trigger charset errors and missing datasource config.

## Parse Errors
- On 2026-12-08 14:05:25, starting zhi2-maintenance logged `YAMLException: java.nio.charset.MalformedInputException: Input length = 1` from `NacosPropertySourceBuilder.loadNacosData` for dataIds zhi2-maintenance.yml, application.yml, and shared-seata.yml (data beginning with the Chinese comment `# spring配置`).
- Nacos property source parse errors appeared at 2026-12-08T14:05:25.585+08:00 and 14:05:25.643.

## Startup Failure
- Context initialization was cancelled with `UnsatisfiedDependencyException` for `sqlSessionUtil` -> `sqlSessionFactory` -> `dataSource`, ending in `CannotFindDataSourceException: dynamic-datasource can not find primary datasource`; "Application run failed" followed at 2026-12-08 14:05:31.
- Seata's NettyClientChannelManager logged `Failed to get available servers: service.vgroupMapping.default_tx_group configuration item is required` (`ConfigNotFoundException`).

## Config Checks
- The Nacos config endpoint returned http=200; maint.yml was 2954 bytes and application.yml 2042 bytes, both valid UTF-8, no BOM, LF endings (application.yml contained Chinese comments such as sentinel and feign config notes).
- `iconv` was unavailable ("niu: line 1: iconv: command not found"); maint.yml tail showed `environment: suzhou-yuanqu-homeland`.
- A Python one-liner used to fetch Nacos configs hit `SyntaxError: unterminated string literal` from a Windows temp path.

## Server Target
- The maintenance server was started as background job `bash-245aa307f5bc456a` ("Start zhi2-maintenance server"), with a port-9605 check after startup.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "nacos_yml_charset",
  "source_extraction_id": "ee1d50125ce847adb56f2a9d1c0c3a0e",
  "version": 1,
  "memory_type": "entities"
}
-->