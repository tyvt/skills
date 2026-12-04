# 禅道 Bug 7194
禅道缺陷 7194：无锡锡山V2 权数更新批量保存失败，初步根因是业主证件号已加密但 is_encrypted 标志仍为 0，查询时二次加密成 160 位 hex 超出字段长度。

## 问题根因
- 用户说明：原身份证未加密，后续改成加密时标志未同步。
- 截图确认：杜修石（house_id=4084146）的 obligee_id_number 为 64 位 hex 密文，前缀 ae6a68e83478b0634b125ac49d88dccf32545e0…，但 IS_ENCRYPTED=0；其余 8 行为 18 位明文且 IS_ENCRYPTED=0。
- 加密实现 Sm4Util.java:41 使用 SM4/ECB/PKCS5Padding 并 Hex.toHexString。
- 正常 18 位明文在 is_encrypted=0 时补加密为 64 hex；该脏数据被再加密为 160 hex，触发 Column [ID_NUMBER] out of length。

## 修复方案
- 数据修复建议：将 house_id=4084146 且 LENGTH(obligee_id_number)=64 且 is_encrypted=0 的记录置 is_encrypted=1，并全表排查同类脏数据。
- 代码修复思路：对已是 64 位 hex 密文或可被 SM4 解密的值做幂等判断，直接返回避免二次加密。

## 当前状态与待办
- 初步定位 HouseObligeeServiceImpl.java:341-355 的 resolveEncryptedIdNumber 只按 is_encrypted=0 无条件加密；随后发现 DecisionServiceImpl:1770 走 queryByHouseIds → selectByHouseIds，真正的二次加密路径尚未确认，需先读 HouseObligeeServiceImpl.java:200-220 定准修复点。
- 本会话未改任何代码，仅落盘交接文档与排程；后端代码修改、计划审批、编译验证、禅道回写留给下一跳。
- 交接文档：D:\plan\无锡锡山V2\HANDOFF-CHAIN-禅道7194权数更新批量保存失败-hop1-20261203-102639.md（9 节齐全，第 5 节含 chain_id/hop/maxHops，第 4 节列 6 项未完成）。
- 下一跳为 new_once，scheduledAtLocal=2026-12-03 10:27:38，sessionId session-bb981166…，目标为续接代码修复；先回报目标与待办，再出计划送审、人工确认后改代码。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "禅道缺陷",
  "name": "zentao_bug_7194",
  "source_extraction_id": "197b83a4575b445a86e4793d50f83506",
  "version": 1,
  "memory_type": "entities"
}
-->