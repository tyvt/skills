# 禅道 Schema
禅道 Schema 记录新禅道和达梦在查询、附件下载与对象表字段上的稳定事实，供安全查询和回写规划使用。

## 数据库行为
- 新禅道数据库表现为 MySQL（ERROR 1146），不是达梦；`ALL_TAB_COLUMNS` 不可用，应使用 `DESCRIBE <table>`。
- 查询前先 describe `zt_action` 和 `zt_bug`，列名可能不同于预期；截至 2026-12-10，`zt_bug` 没有 `priority` 列，选择它会报 ERROR 1054。
- 新禅道 MariaDB/MySQL 用 `information_schema.COLUMNS` 查列；达梦表结构用 `ALL_TAB_COLUMNS`，样本行用 `ROWNUM = 1`，MySQL/MariaDB 用 `LIMIT 1`。
- `zt_story` 有 `title` 而非 `name`，故事正文在 `zt_storyspec`；2026-12-01 bug7153 参考路径受限，但已知 DBX 流程仍能查 bug/备注/steps，长 steps 分段读取。
- `getTrueInfo` 的 `fieldName` 是后端映射名而非页面字段名，如 `idNumber→legalPersonIdNumber`、`phone→contactPhone`；未知映射时调用 `getCompanyRecordDetail(companyRecordId)`，但先确认 `companyRecordId` 确实出现在 detail 接口返回中。

## 文件下载
- Web 登录会把请求重定向到改密码页，二进制下载使用 ZenTao REST v1 Token：`POST /api.php/v1/tokens` 传 `{account,password}` 得到 201 token，再用 `Token` 头请求 `GET /api.php/v1/files/<fileID>`，不要用 `/download` 端点；`zt_user.password` 存明文密码的 md5。

## 对象表
- `zt_bug` 包含 `id,title,status,severity,openedBy,openedDate,resolvedBy,resolvedDate,resolution,resolvedBuild,assignedTo,product,project,execution`，有 `resolvedBuild` 而非 `build`。
- bug 状态流为 `active`→`resolved`→`closed`；resolution 值包括 `bydesign, duplicate, external, fixed, notrepro, postponed, willnotfix, productized`。
- `zt_task` 有 61 列；完成用 `done` 而非 `finished`，写 `finishedBy`/`finishedDate`，置 `left=0`，更新 `consumed`/`estimate`。
- 禅道链接映射为 `m=bug&f=view&bugID=`→`zt_bug`、`m=task&f=view&id=`→`zt_task`、`m=story&f=view&storyID=`→`zt_story` 加 `zt_storyspec`。

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zentao_schema",
  "source_extraction_id": "8917a184fdeb4e7cb4b0a96283f4c44c",
  "version": 2,
  "memory_type": "entities"
}
-->