# Liquibase 达梦加列模式（参考）

## 独立 changelog SQL 文件

路径惯例（presale 模块）：

```
zhi3-presale/src/main/resources/liquibase/presale/dm/sql/changelog/V3.0.0-YYYYMMDD-NNN.sql
```

文件头注释写明 Story/票号、作者、日期、业务含义。正文示例（列名、表名按任务替换）：

```sql
-- Story1546 / 票#7 现象2：延续登记来源关联
ALTER TABLE ZHISHU_PRESALE.T_LEASE_CONTRACT ADD SOURCE_LEASE_CONTRACT_ID BIGINT;
COMMENT ON COLUMN ZHISHU_PRESALE.T_LEASE_CONTRACT.SOURCE_LEASE_CONTRACT_ID IS '延续登记来源合同ID，指向本表 LEASE_CONTRACT_ID，可空';
```

> 达梦加列语法以现场模板为准；若项目用 `ADD COLUMN` 变体，复制同目录最近一份已合并脚本。

## master.xml 末尾 changeSet（幂等）

原则：

- **只追加**，不编辑已在 `DATABASECHANGELOG` 出现且已执行的 changeSet 体内 SQL。
- `id` 与团队命名一致，如 `changelog-presale-20261216-001`。
- 使用 **columnExists** + `onFail="MARK_RAN"`，避免列已存在时失败。

逻辑结构（具体 namespace/xsi 以仓库 `master.xml` 为准）：

```xml
<!-- 简短业务说明；columnExists 守卫保证幂等 -->
<changeSet id="changelog-presale-20261216-001" author="zhishu">
    <preConditions onFail="MARK_RAN">
        <not>
            <columnExists schemaName="ZHISHU_PRESALE"
                          tableName="T_LEASE_CONTRACT"
                          columnName="SOURCE_LEASE_CONTRACT_ID"/>
        </not>
    </preConditions>
    <sqlFile path="liquibase/presale/dm/sql/changelog/V3.0.0-20261216-001.sql"
             relativeToChangelogFile="false"
             encoding="UTF-8"
             splitStatements="true"
             stripComments="false"/>
</changeSet>
```

执行记录核对（只读）：

```sql
SELECT ID, DATEEXECUTED, EXECTYPE
FROM ZHISHU_PRESALE.DATABASECHANGELOG
WHERE ID LIKE 'changelog-presale-202612%'
ORDER BY DATEEXECUTED DESC;
```

## 应用代码同步检查清单

| 层 | 典型路径 | 内容 |
|----|----------|------|
| 实体 | `.../domain/LeaseContract.java` | 新字段 + `@Schema` 注释 |
| VO | `.../domain/LeaseContractVo.java` | 同名字段供详情接口返回 |
| 写入 | `.../service/impl/LeaseContractServiceImpl.java` | 新建延续单等处 `setXxx(...)` |
| C 端 VO | 若有 `CendDetailVo` 等 | 仅当接口契约需要时补字段 |

## Git 提交范围

一次 feat 提交应至少包含：

1. `V3.0.0-*.sql`（新文件）
2. `liquibase/master.xml`（追加 changeSet）
3. 上述 Java 改动

不要：仅在 dev 库 `ALTER` 而不提交 changelog。
