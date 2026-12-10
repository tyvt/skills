# Adição da coluna APPLICANT_TYPE（记录）
Em 2026-12-10, a coluna APPLICANT_TYPE VARCHAR(128) NULL foi adicionada à tabela T_LEASE_CONTRACT do esquema ZHISHU_PRESALE por JDBC com driver Dameng e JDK 21; a checagem retornou ALTER_EXECUTED e VERIFY_OK type=VARCHAR len=128 nullable=Y, e a coluna não deve ser adicionada novamente.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...残余＝跑通 3.1–3.11 实测 + 提交 + 回写。
11 |
12 | ## 已完成
13 | 1. 【hop38 关键｜补列已成功】用 JDK21 + 本地 Maven 达梦驱动经 JDBC 直连执行 `ALTER TABLE T_LEASE_CONTRACT ADD APPLICANT_TYPE VARCHAR(128)`，输出 `ALTER_EXECUTED` / `VERIFY_OK type=VARCHAR len=128 nullable=Y`。**不要重跑补列**；三个 dbx_* DDL 通道无需再试。
14 | 2. 【hop38｜DDL 通道已打通】驱动 `C:/Users/Administrator/.m2/repository/com/dameng/DmJdbcDriver18/8.1.3.62/DmJdbcDriver18-8.1.3.62.jar`；JDK `D:/sdk/apps/temurin21-jdk/21.0.13-9.0/bin/{javac,java}`；连接账号位于 Nacos `nacos.dev.zhi.com` namespace `suzhou-shiqu-fangchanzonghe` 的 dataId `zhi3-presale.yml`（键 `spring.datasource.dynamic.datasource.master`，driver `dm.jdbc.driver.DmDriver`，SCHEMA=ZHISHU_PRESALE）；账号密码从该配置读取，**勿写入交接文档/项目目录**。
15 | 3. 【hop38｜临时产物已清零】`$TEMP/story1546-ddl/`（DdlRunner.java/.class）已删除并复核。...
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...后端编译主仓、G1/G2、hop10–13 移植、hop18–24 各项。
17 |
18 | ## 未完成（按优先级）
19 | 1. **【P0｜重测 3.3/3.5/3.10】** 补列已完成，用真实合同 id 直连 `POST http://127.0.0.1:9213/leaseContract/c/....
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236` SCHEMA=ZHISHU_PRESALE，表 `T_LEASE_CONTRACT`，列 `APPLICANT_TYPE VARCHAR(128) NULL`（已加）。...

<!-- MEMORY_FIELDS
{
  "event_name": "Adição da coluna APPLICANT_TYPE",
  "goal": "Registrar mudança no banco",
  "summary": "Em 2026-12-10, a coluna APPLICANT_TYPE VARCHAR(128) NULL foi adicionada à tabela T_LEASE_CONTRACT do esquema ZHISHU_PRESALE por JDBC com driver Dameng e JDK 21; a checagem retornou ALTER_EXECUTED e VERIFY_OK type=VARCHAR len=128 nullable=Y, e a coluna não deve ser adicionada novamente.",
  "ranges": "7-11,14,24",
  "source_extraction_id": "9ac2618a88644f28abd63bde0d4d8b5f",
  "version": 1,
  "memory_type": "events"
}
-->