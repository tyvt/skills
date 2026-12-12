# 苏住房G 公共收益监管账户环形图结构
home/v2 页面 PublicBenefit.vue 中「公共收益监管账户结构构成」环形图的代码位置、配置与展示逻辑。
## 文件与入口
- 文件：`zhi2-web-admin/src/views/home/v2/components/PublicBenefit.vue`，仓库根 D:\repository\苏住房G。
- 模板 `.pb__donut` 容器用 `:option="donutOption"` 渲染 EChartsBox，加载态用 HomeValueSkeleton（variant chart、高 176px）；标题为「公共收益监管账户结构构成（业委会/物管会/物业企业）」。
- 上方三张统计卡点击跳转监管账户列表，按管理主体类型过滤（0 业委会、2 物管会、1 物业企业）。
## 环形图配置
- `donutOption`：DONUT_NAMES = ['业委会开户数','物管会开户数','物业企业开户数']，DONUT_COLORS = ['#005ad8','#ef4444','#84cc16']；数据来自 d.owners/committee/company.total。
- 外环 pie radius ['48%','76%']、center ['50%','50%']，label 设 formatter:'{b}'、overflow:'none'，labelLine length 10 / length2 18（已做防标签截断设置）。
- 内环 pie radius ['0%','47%']，中心文字为「监管账户 + summary.account.total」，silent 且 tooltip 关闭。
- 全 0 时用等分占位 value:1 并沿用 DONUT_COLORS 饱和色避免发灰；tooltip 用 realValue 显示真实开户数。
## 布局与访问
- `.pb__layout` flex 横向 gap 20px，`.pb__side` 占 39%；窄屏（max-width 767px）改上下堆叠，`.pb__donut` 固定高 200px。
- 部署注册表项目 key 为 `suzhufang-g`（无 `suzhufang` 记录，否则报环境记录未找到），local 地址 http://localhost:8165/。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "技术模式",
  "name": "public_benefit_donut",
  "source_extraction_id": "db2578e4ca8f42568cf6ead65ce4b7af",
  "version": 1,
  "memory_type": "entities"
}
-->