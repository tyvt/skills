# Summary
The user said that when navigation targets a budget maintenance fund usage announcement or a final-account maintenance fund usage announcement, the received business ID may be a maintenance project; the frontend must first let the user select a maintenance application and then navigate to the corresponding maintenance fund usage detail page's budget or final-account tab.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 和后端沟通过了，公告没有已读未读功能，这个需要加表和接口。根据维修项目查维修申请只有G端接口，本次C端可以仿照写一个新的接口。前端这边如果是跳转到预算维修资金使用公告或者决算维修资金使用公告时，拿到的业务ID可能是维修项目，需要先选择维修申请，然后跳转到对应的维修资金使用详情页面的对应预算或者决算tab。排查一下前端要实现哪些页面，和后端需要改动什么

<!-- MEMORY_FIELDS
{
  "event_name": "fund_notice_routing",
  "goal": "Clarify fund notice navigation",
  "summary": "The user said that when navigation targets a budget maintenance fund usage announcement or a final-account maintenance fund usage announcement, the received business ID may be a maintenance project; the frontend must first let the user select a maintenance application and then navigate to the corresponding maintenance fund usage detail page's budget or final-account tab.",
  "ranges": "34",
  "source_extraction_id": "a3f49b2627f34b61954ce6cc8a920c14",
  "version": 1,
  "memory_type": "events"
}
-->