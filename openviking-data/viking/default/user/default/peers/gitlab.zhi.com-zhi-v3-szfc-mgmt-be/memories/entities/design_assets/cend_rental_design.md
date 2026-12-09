# C端租赁设计稿
Design draft directory for the story1546 C-end rental filing page reconstruction, provided directly by the user on 2026-12-09.
## Location And Structure
- Root path: C:\Users\Administrator\Downloads\C端租赁\C端租赁设计稿地址
- 17 numbered subdirectories, each containing a code.html: 1, 2, 3, 4, 5, _1, _2, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12.
- _7/code.html is 402KB (备案证明), the largest file; other files are 8KB-27KB.
- Step pages: 1 产权核验 (18KB), 2 房源信息 (27KB), 3 租赁信息 (21KB), 4 双方信息 (22KB), 5 附件上传与提交 (27KB).
- Dialog/aux pages: _1/_2 个人住房租赁备案, _3 选择申请身份, _4 产权核验, _5 房源信息, _6 提交成功页, _8 新增承租方, _9 新增承租方单位, _10 重复备案提示页, _11 选择此前数据弹窗, _12 暂存确认弹窗.
## Reading Notes
- code.html files are UTF-8 encoded; the bash output layer displays garbled Chinese (mojibake), a known pitfall from handoff doc section 8.
- Extract Chinese text with Python into a UTF-8 temp file, then read that file with ops_inspect_local_file; do not echo Chinese through bash.
- Do not read _7/code.html in full (402KB); extract text nodes only.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "design_assets",
  "name": "cend_rental_design",
  "source_extraction_id": "344d95ca5dd44a1cbf25feb30e77d744",
  "version": 1,
  "memory_type": "entities"
}
-->