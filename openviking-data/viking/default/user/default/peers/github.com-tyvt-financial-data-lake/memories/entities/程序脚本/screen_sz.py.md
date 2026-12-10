# screen sz.py（实体记录）
深市打新底仓筛选脚本，隶属数据湖选股模块，按《深市打新底仓专用标准.md》7 条筛选深市候选股并输出 CSV。

## 筛选逻辑
- ①基础池 SQL：深市主板 A 股、上市满 3 年（⑦并入）、剔 ST/退市与创业板
- B 方案拆两道私设门（净利增速门、股息倍数门），仅留文档 7 条；④三年平均股息率>3.5% 前置；③低波仅对④通过者算复权收益；OCF 取数 SQL 加 PIT 防未来函数
- 银行须过独立银行专项门，2026-11-14 起近三年平均股息率须严格 >5%（yld3），缺失或无效股息率视为不通过
- 2026-11-15 起沪深脚本按 PIT 公告日过滤、累计净利还原为单季；单季净利同比 < −30% 即暂停并进风险观察池，连续两期恢复后自动回候选；合同负债、销售收现科目不存在，标注暂不可计算
- 禁用 --no-gov；GBK 控制台不能输出 −(U+2212)

## 验证与效果
- py_compile/AST 通过；⑥通过 ~41~42 只；2026-11-11 新口径重跑基础池 2653→1383，全 7 条候选 246 只
- ④改三年平均>3.5% 后漏斗 1383→26→22→19→19→12→入选9→待确认1；最终 9 只：格力、平安银行、粤高速A、五粮液、招商公路、陕天然气、东莞控股、现代投资、宁波银行，与文档第四节零差异
- 2026-11-14 银行股息率门槛重跑：深市入选 8 只（平安银行三年均 6.03% 入选）；青农商行、兰州银行、宁波银行低于 5% 被银行门剔除，苏州银行 5.10% 但核心一级资本未达标；退出码 0
- 2026-11-14 双股息率门槛（三年均>4% 且当前 TTM>4%）重跑成功：条件后 63 只，最终过治理与银行专项 4 只（格力、平安银行、粤高速、五粮液）

## 风险暂停与性能
- 2026-11-15 五粮液 000858.SZ 2025Q3 单季净利同比 −68.4931%，两脚本路径一致并触发暂停；py_compile 与 git diff --check 通过，未跑正式选股
- 2026-11-11 向量化 div_agg 13.96s→0.57s（32.5×），加速沪市 screen_sh.py

## 运行与提交
- 默认只改不跑，授权后才重跑
- 2026-11-15 前的改动未提交 git；OUT/PEND/FUNNEL/治理否决 CSV 改绝对路径
- 2026-11-15 本地提交 e2fd61c2（Restructure stock filters and add profit risk pause）含《筛选标准_最终版.md》、screen_sh.py、screen_sz.py；推送两次遭 GitHub 连接重置，仅在本地 main
- 治理否决表仅 6 行（治理通过==False），银行专项不达标单列 3 行
- 与 screen_sh.py、final_portfolio_v3.py 同模块；筛选标准细节见实体「数据湖筛选标准」

<!-- MEMORY_FIELDS
{
  "category": "程序脚本",
  "name": "screen_sz.py",
  "source_extraction_id": "3d3b149817064af2be9a29e2f05bcc7f",
  "peer_id": "github.com-tyvt-financial-data-lake",
  "version": 17,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "程序脚本",
  "name": "screen_sz.py",
  "source_extraction_id": "3d3b149817064af2be9a29e2f05bcc7f",
  "peer_id": "github.com-tyvt-financial-data-lake",
  "version": 17,
  "memory_type": "entities"
}
-->