# ZenTao Bug 7346
Bug 7346 is a Learning Garden field-name and placement mismatch in the Suzhufang project.

## Basic Information
- ZenTao link: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7346; title: 【苏住房】学习园地：增加字段名和需求不一致.
- Status active, severity 4, type Page; openedBy lichandan, assignedTo tiany; openedDate 2026-12-08 10:11:21.
- product=50, project=141, execution=142.
- zt_action has only opened and assigned actions by lichandan at 2026-12-08 10:11:21 and 10:11:22; no comments or backend-change notes.

## Requirement
- In Learning Garden module detail pages, the added field currently sits last, named 阅读次数（共阅读人数）, with content 0（0）.
- Required change: move the field to immediately after the title, rename it to 阅读人次, and show content 0次（共0人）.

## Attachments
- Two attachments are linked to bug 7346: fileID 26154 and fileID 26156, both titled image.png.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7346",
  "source_extraction_id": "890a0bddb4bd4bd981138051431461ee",
  "version": 1,
  "memory_type": "entities"
}
-->