# 通用 WebConfigurer
`D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend/common-framework/src/main/java/com/zhishu/file/common/web/WebConfigurer.java` 中的 Spring Web MVC 通用映射配置类，负责本地文件资源映射与跨域配置。

## 身份与路径
- 包名是 `com.zhishu.file.common.web`，文件路径是 `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend/common-framework/src/main/java/com/zhishu/file/common/web/WebConfigurer.java`。
- 类声明在第 17 行，使用 `@Configuration` 并实现 `WebMvcConfigurer`，`author` 注释为 `ruoyi`。

## 配置
- `@Value("${file.path:null}")` 注入 `localFilePath`，`@Value("${file.prefix:null}")` 注入公共字段 `localFilePrefix`。
- `addResourceHandlers` 将 `localFilePrefix + "/**"` 映射到 `file://` + `localFilePath` + 文件分隔符。
- `addCorsMappings` 在第 42 行，对 `localFilePrefix + "/**"` 设置 `allowedOrigins("*")`，但只允许 `GET` 方法。

<!-- MEMORY_FIELDS
{
  "category": "Java 类",
  "name": "common_framework_web_configurer",
  "source_extraction_id": "0a6189c70b1748ab824e08fbdfb672bf",
  "version": 1,
  "memory_type": "entities"
}
-->