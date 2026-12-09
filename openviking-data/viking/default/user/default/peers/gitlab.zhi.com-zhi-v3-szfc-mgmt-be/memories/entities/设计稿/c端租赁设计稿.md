# C端租赁设计稿
C端租赁设计稿是 story1546 C 端 UI 还原的权威依据，共 17 个编号页。

## 位置与结构
- 路径：`C:/Users/Administrator/Downloads/C端租赁/C端租赁`。
- 页面编号为 `1`~`5`、`_1`~`_12`，各页均有 `code.html`。
- 主流程页面为产权核验、房源信息、租赁信息、双方信息、附件提交。
- 辅助页面包括首页 `_1`、详情 `_3`/`_5`、证明 `_7`、新增承租方个人 `_8`、单位 `_9`、重复备案 `_10`、选身份 `_11`、暂存确认 `_12`。
- 5 步均有暂存按钮和确认弹窗。

## 读取注意
- `code.html` 中文在 bash 终端直接输出会乱码，应使用 python 以 UTF-8 读取并写临时文件后再读，读完删除临时文件。
- `_7/code.html` 约 412KB，是备案证明页且含内嵌图，不应整读，只需标题和下载按钮文案。
- UI 还原以设计稿为权威，交付前需逐页截图比对。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "设计稿",
  "name": "C端租赁设计稿",
  "source_extraction_id": "616b33795ec04f7a84365b329c7120a4",
  "version": 1,
  "memory_type": "entities"
}
-->