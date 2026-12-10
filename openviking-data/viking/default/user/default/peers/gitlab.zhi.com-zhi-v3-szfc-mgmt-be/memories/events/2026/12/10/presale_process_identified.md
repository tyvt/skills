# 摘要
On 2026-12-10, the running presale process was identified as PID 18380, started at 09:06:05 with a relative jar path zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar, while its working directory remained unconfirmed.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: Key finding: the packaged `master.xml` **does** contain the new changeSet — so the jar is fresh (not the "old jar" hypothesis). Let me verify the SQL file is packaged, and check the actual running process + datasource.
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
entries: ['BOOT-INF/classes/liquibase/presale/dm/sql/changelog/V3.0.0-20261210-001.sql']
--- BOOT-INF/classes/liquibase/presale/dm/sql/changelog/V3.0.0-20261210-001.sql ---
-- ============================================================
-- Story1546 C��(�շ������ס�����ޱ���) ���������û�ID�����ֶ�
-- ����: zhishu  ����: 2026-12-10
-- ҵ��:
--   ZHISHU_PRESALE.T_LEASE_CONTRACT ���� APPLICANT_USER_ID ��:
--   �����,��¼C�˷��𱸰��������û�ID���ɿ�;null ʱ������(����ȫ��),
--   SSO �ӹܺ�д����ʵ�û�ID�Զ����롣
--   ��ֹ�� CREATE_USER �������(ֵΪ userName,C�� mock Ϊ null)��
-- �ھ�: �״�ִ�� ADD ��;master.xml �� columnExists ������֤�ݵȡ�
-- ============================================================...


<!-- MEMORY_FIELDS
{
  "event_name": "presale_process_identified",
  "goal": "Identify running process",
  "summary": "On 2026-12-10, the running presale process was identified as PID 18380, started at 09:06:05 with a relative jar path zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar, while its working directory remained unconfirmed.",
  "ranges": "90-96",
  "source_extraction_id": "588c09c918ac4b39b242992efde2dded",
  "version": 1,
  "memory_type": "events"
}
-->