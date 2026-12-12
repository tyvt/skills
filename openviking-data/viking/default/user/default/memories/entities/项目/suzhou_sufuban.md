# 苏州市区苏服办
苏州市区苏服办是位于 `D:\repository\苏州市区苏服办` 的本地前端项目，包名为 `house-query`，本次探查聚焦字典接口、Hook 与字典数据。

## 项目结构
- package.json 中 name=house-query、version=0.0.0；scripts.dev=uni，scripts.build:dev=uni build --mode development。
- 探查到的 src 一级目录：api、components、hooks、layout、pages、request、static、stores、ui、utils；api 下有 config.js、gateway.js、index.js。
- 字典相关 grep 命中 `D:\repository\苏州市区苏服办\src\api\modules\common.js` 与 `D:\repository\苏州市区苏服办\src\hooks\useDicts.js`。

## 字典接口与 Hook
- `getDicts(data)` 在 `src\api\modules\common.js` POST `/system/dict/data/typeV2`，携带 data 与固定 id `zjjspfxqycxjk2`；`preSaleList(data)` POST `/presale/dataCenter/applications`。
- `src\hooks\useDicts.js` 从 `@/api/modules/common` 导入 `getDicts`；`useArea()` 请求 `dictType: 'transaction_region'`，并把 `res.data` 映射为保留 item 且 `dictValue: item.dictLabel`。
- `useHouseUsage()` 返回两项本地字典：`住宅` → `住宅`、`非住宅` → `非住宅`。
- `src\pages\housePrice\index.vue` 和 `src\pages\sellingLicense\index.vue` 使用区域下拉：`form-select` 绑定 `form.qy`、占位符“请选择所属区域”、options 为 `areaOptions`，并导入 `useArea,useHouseUsage` 后执行 `areaOptions=useArea()`。

## 字典数据（一）
- 第一批字典查询共 38 行，列为 DICT_TYPE/DICT_LABEL/DICT_VALUE/DICT_SORT/STATUS，显示行 STATUS=0；`certificate_type`：不动产权证书=1（排序1）、建设工程施工许可证=2（排序2）、建设工程规划许可证=3（排序3）。
- `company_certificate_level`：国家级=0、江苏省=1、苏州市=2；`company_personnel_certificate_status`：有效=0、失效=1。
- `company_personnel_certificate_organ`：江苏省房地产估价与经纪协会=0、中国房地产估价师与房地产经纪人学会=1、苏州市住房和城乡建设局=2。
- `company_personnel_certificate_type`：江苏省协理=0、经纪人=1、经纪人协理=2、苏州合格证=3；`house_area_type`/`wq_area_type` 均为预测面积=1、实测面积=2。
- `extract_area`：工业园区=RD002、苏相合作区=RD002_ST006、吴中区=RD003、相城区=RD004、高新区=RD005；`region_level`：省/直辖市=1、地级市=2、区/县=3。

## 权证与销售字典
- `real_estate_certType`：不动产权证=0、房产证=1。
- `wq_land_certificate`：国有土地分割证=1、国有土地使用证=2；`wq_land_use_certificate`：不动产权证书=1、国有土地使用证号=2。
- `wq_sale_certificate`：不动产权证书=1、不动产单元首次登记信息表=2、房屋所有权证=3、商品房屋初始登记证明=4、商品房预售许可证=5。
- 第二批 ECONOMIC_INSTITUTIONS_REGION/extract_area 查询共 16 行：`ECONOMIC_INSTITUTIONS_REGION` 11 项为全部=0、张家港市=1、常熟市=2、太仓市=3、昆山市=4、吴江区=5、吴中区=6、相城区=7、姑苏区=8、苏州工业园区=9、苏州高新区=10；`extract_area` 同为工业园区=RD002、苏相合作区=RD002_ST006、吴中区=RD003、相城区=RD004、高新区=RD005。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "suzhou_sufuban",
  "source_extraction_id": "a44a39afad344478ae89d52664194464",
  "version": 1,
  "memory_type": "entities"
}
-->