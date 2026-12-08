# 理杏仁指数基本面数据API

理杏仁开放平台提供的指数基本面数据接口，用于查询指数估值与分位指标。

## 基本信息
- 文档地址：https://www.lixinger.com/api/open-api/html-doc/cn/index/fundamental
- 归属：理杏仁开放平台指数接口下的「基本面数据」接口
- 访问方式：付费接口，需用户专属且唯一的 token；API 试用剩余访问次数为 0

## 支持字段
- 支持 pe_ttm（PE-TTM）、dyr（股息率）及 pe_ttm.y10.mcw.cvpos（10年PE分位）字段
- 会话中确认上述字段可覆盖买入规则「利差>3个百分点 + PE分位<20%」的数据需求

## 参数与范围
- 必选参数：token（String）、stockCodes（数组，长度 1-100）
- date 与 startDate 至少传一个；startDate 需与 endDate 同用，间隔不超过 10 年，endDate 默认上周一
- 指数来源包括国证 cni、中证 csi、理杏仁 lxri；stockCode 需通过指数信息API 获取合法值

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "金融数据API",
  "name": "理杏仁指数基本面数据API",
  "source_extraction_id": "456eace7e41e4a589cbd1fadb4fddcf6",
  "version": 1,
  "memory_type": "entities"
}
-->