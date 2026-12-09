# Maven子模块构建入口
多模块项目含独立 pom 的 git 子模块时，须用子模块自身 pom 构建，不能在父仓 reactor 用 -pl 指定子模块内部模块名。

## 现象
- 父仓执行 mvn -pl zhi2-autonomy-server 报模块找不到，reactor 中无该模块
- 易误判为 JVM native memory 不足，hop1 曾如此记录并写入交接文档

## 根因
- zhi2-autonomy 是 git 子模块，有独立 pom，不在父仓 reactor 模块列表
- -pl 只能选 reactor 内模块，选子模块内部模块名必然失败

## 正确做法
- 入口用子模块自身 pom：zhi2-autonomy/pom.xml（内含 zhi2-autonomy-server 模块）
- 配合 MAVEN_OPTS=-Xmx512m 编译通过（BUILD_EXIT=0）
- 基线与改动后编译均成功，证实非代码问题、非 JVM 内存问题

## 归属
- 项目 estate-manage / zhi2-autonomy，分支 develop/v2.6.2
- 会话日期 2026-12-02，hop2 修正 hop1 误判

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "Maven子模块构建入口",
  "source_extraction_id": "bd5294a36f834034bb3047220eedb38f",
  "version": 1,
  "memory_type": "entities"
}
-->