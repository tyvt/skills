# user store（实体记录）


# user_store
user store 为物业手持端 H5 应用持久化会话和所选项目状态。

## 持久化
- user store 通过 $subscribe 持久化到 uni storage 键 user。
- last-selected-projects 按 id:<userId> 或 username:<userName> 记录每个用户最后选择的项目，并在登录时恢复。
- 字段包括 avatar、token、userId、username、nickname、phone、securePhone、roles、permissions、organizationId/Name、terminalType、projectId/Name、selectedComplex 和 hasPassword。

## 登录会话
- identityLastFour 是 idNumber/idCard/idCardNo/.../certNo 的最后 4 个字符，用于水印。
- 登录时从 peekUrlTicket() 初始化 checkingTicket，在票据交换前保存门户返回 URL，剥离一次性票据，忽略失败的交换，发送加密密码以及条件的 code/uuid，要求 accessToken 或 token，保存会话，加载用户信息/资料（资料失败不阻塞），300 ms toast 后跳转，失败时清除会话与 code、刷新验证码，并显示已知消息或 网络异常，请稍后重试。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "state_store",
  "name": "user_store",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->