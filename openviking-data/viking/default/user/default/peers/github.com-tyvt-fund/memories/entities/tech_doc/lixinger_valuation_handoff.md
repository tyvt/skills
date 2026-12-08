# 理杏仁指数估值数据核查交接链
记录 2026-12-07 核查理杏仁能否为 980081/980092 提供历史股息率与 PE 数据的交接链、调查发现与待办。

## 链路与目标
- chain_id=理杏仁指数估值数据核查；hop1 文档 `D:\plan\fund\HANDOFF-CHAIN-理杏仁指数估值数据核查-hop1-20261207-1629.md` 共9节，hop=1/maxHops=10。
- 原始目标逐字：「理杏仁 搜代码 980081 和 980092看看能不能拉到数据」；为两码找历史股息率+PE 支撑「利差>3个百分点且PE分位<20%」买入规则回测。
- 完成判定：明确回答理杏仁对两码能提供哪些数据（尤其历史 dyr/PE 是否可得）并回报用户；第4节4项未完成且 hop<10，hop2 继续。
- hop2 新会话先读§5 chain 元信息、先回报目标与待办、文档优先，不重做已完成项；本会话未改任何源码/数据，纯只读核查。

## 调查发现
- 980081/980092 在理杏仁搜索框均命中指数：`价值100 980081(指数)`、`自由现金流 980092(指数)`。
- 详情页 URL `https://www.lixinger.com/equity/index/detail/sz/<code>/<code>`，curl 与浏览器均持续 429 限流，字段无法读取。
- 开放平台 API 文档 `https://www.lixinger.com/open/api` 可访问；API 需用户专属 token（POST `https://open.lixinger.com/api/...`，token 必填），试用剩余 0 次。
- 「大陆/香港/美国 > 指数接口」按钮可见但字段清单未展开；公司基本面 API 有 pe_ttm/dyr/pb 及 pe_ttm.y10.cvpos 分位，但非指数接口。
- 官网 `hq.cnindex.com.cn/market/market/getIndexDailyData?indexCode=<code>` 对两码返回 3381 行纯价格无估值；本地 duckdb `cn_index_indicator` 仅含 000688/000906/H30269/000922/930955；akshare `stock_zh_index_value_csindex` 对两码 404。

## 约束与待办
- 买入规则口径严格只用「利差>3个百分点且PE分位<20%」两条；未获用户确认前不改代码/不落地数据。
- token/账号属私有凭据，必须由用户提供、走 privacy_upsert 存引用，绝不硬编码或猜测。
- 待办：展开理杏仁指数接口确认字段/URL/参数/付费；判断是否覆盖两码；若需 token 按 clarify-first 问用户后实测；回报结论。
- 验证状态：详情页失败（429）、搜索命中通过、API 文档通过、API 实测未执行（缺 token）；未做 build/test（纯只读）。

## 已知坑与禁止重做
- 勿再直读理杏仁详情页（持续 429），改用 API 文档展开指数接口。
- 勿用 curl 打 `push2.eastmoney.com` 取估值（返回空/CSP 拦），东财只有实时快照价。
- 官网已枚举详情/首页全部 API 无估值端点；akshare `index_value_hist_funddb` 在 1.18.74 不存在。
- 网页「980081 股息率4.82%/PE10.29/近5年分位10.37%」是东财股吧 AI 回帖，禁止采信。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "lixinger_valuation_handoff",
  "source_extraction_id": "2c85cf47d1144d9b98043870bb1ade56",
  "version": 1,
  "memory_type": "entities"
}
-->