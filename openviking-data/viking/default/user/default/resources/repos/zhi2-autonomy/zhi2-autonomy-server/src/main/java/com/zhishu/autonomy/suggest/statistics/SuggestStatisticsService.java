package com.zhishu.autonomy.suggest.statistics;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zhishu.autonomy.suggest.contant.DictConstant;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggest.service.SuggestService;
import com.zhishu.autonomy.suggestResponse.domain.SuggestResponse;
import com.zhishu.autonomy.suggestResponse.service.SuggestResponseService;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeSimple;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 倡议统计计算服务
 * <p>
 * 计算规则：
 * 1. 已响应业主权数：计算权数（即1户计1条），议题发起人自增1条响应数（该发起人多套房屋也只计算1条）
 * 2. 已响应业主权数占比(%) = 已参与响应业主人数 ÷ 小区总业主人数 × 100%
 *    权数特殊计算规则：一套房屋多个权利人，各算1票；一个权利人多套房屋，计算1票；空置房屋计算1票
 * 3. 已响应业主面积占比(%)：统计已响应业主建筑面积，发起人的建筑面积也需统计
 * 4. 已响应业主面积占比(%) = 已参与响应业主建筑面积 ÷ 小区总建筑面积 × 100%
 *
 *
 *  实现说明
 *   总权数算法：按权利人组合去重
 *   总权数 = 不同权利人组合数 + 空置房屋数
 *   不同房屋权利人一样算1票；没有权利人的房屋一房一票
 *
 *   已响应指标均以SuggestResponse表已响应数据为基数
 *   已响应权数 = 已响应房屋中不同权利人组合数（权利人集合相同的户室算1票）
 *   已响应面积 = 已响应房屋的面积累加
 *   已响应户数 = 已响应房屋数
 *
 *   举例：H1有业主A、B，H2有业主A，H3有业主B、C，H4有业主D，H5有业主A，H6无权利人
 *   权利人组合：{A,B}=1票、{A}=1票(H2/H5相同)、{B,C}=1票、{D}=1票 → 4
 *   空置房屋：H6 → 1
 *   总权数 = 4 + 1 = 5
 *   若A响应了H1和H2 → 已响应houseIds={H1,H2} → 组合{A,B}和{A}去重 → 已响应权数=2
 *   若D响应了H4 → 已响应houseIds={H4} → 组合{D} → 已响应权数=1
 *   若A响应H1、D响应H4 → 已响应houseIds={H1,H4} → 组合{A,B}和{D} → 已响应权数=2
 *
 *   数据来源
 *   总权数和总面积：由calculateTotalWeight方法计算，结果持久化到Suggest对象，calculate方法直接从suggest中读取
 *   已响应权数、已响应面积、已响应户数：以SuggestResponse表已响应数据为基数实时计算
 *
 *   六个指标计算逻辑
 *   ┌──────────────┬──────────────────────────────────────────────┐
 *   │    指标      │                   计算方式                   │
 *   ├──────────────┼──────────────────────────────────────────────┤
 *   │ 总户数       │ suggest.suggestHouse（由calculateTotalWeight  │
 *   │              │ 计算并持久化：房屋总数）                     │
 *   ├──────────────┼──────────────────────────────────────────────┤
 *   │ 已响应户数   │ SuggestResponse中已响应的不同houseId数       │
 *   ├──────────────┼──────────────────────────────────────────────┤
 *   │ 总权数       │ suggest.suggestWeight（由calculateTotalWeight │
 *   │              │ 计算并持久化：不同权利人组合数+空置房屋数）   │
 *   ├──────────────┼──────────────────────────────────────────────┤
 *   │ 已响应权数   │ 已响应房屋中不同权利人组合数                  │
 *   │              │ （权利人集合相同的户室算1票）                 │
 *   ├──────────────┼──────────────────────────────────────────────┤
 *   │ 权数占比(%)  │ 已响应权数 ÷ 总权数 × 100%                   │
 *   ├──────────────┼──────────────────────────────────────────────┤
 *   │ 总面积       │ suggest.suggestArea（由calculateTotalWeight   │
 *   │              │ 计算并持久化）                               │
 *   ├──────────────┼──────────────────────────────────────────────┤
 *   │ 已响应面积   │ SuggestResponse中已响应房屋的面积累加        │
 *   ├──────────────┼──────────────────────────────────────────────┤
 *   │ 面积占比(%)  │ 已响应面积 ÷ 总面积 × 100%                   │
 *   └──────────────┴──────────────────────────────────────────────┘
 *
 *   发起人自动计入：finish()已为发起人创建响应记录，所以其面积和权数自动被统计
 */
@Slf4j
@Service
public class SuggestStatisticsService {

    @Autowired
    private SuggestService suggestService;
    @Autowired
    private RemoteHouseObligeeService houseObligeeService;
    @Autowired
    private RemoteHouseService remoteHouseService;
    @Autowired
    private SuggestResponseService suggestResponseService;

    /**
     * 计算倡议统计结果
     *
     * @param suggestId 倡议ID
     * @return 统计结果
     */
    public SuggestStatisticsResult calculate(Long suggestId) {
        Suggest suggest = suggestService.getById(suggestId);
        if (suggest == null) {
            return new SuggestStatisticsResult();
        }
        return calculate(suggest);
    }

    /**
     * 计算倡议统计结果
     *
     * @param suggest 倡议对象
     * @return 统计结果
     */
    public SuggestStatisticsResult calculate(Suggest suggest) {
        SuggestStatisticsResult result = new SuggestStatisticsResult();
        Long complexId = suggest.getComplexId();

        // ========== 1. 从suggest获取总户数、总权数和总面积 ==========
        long totalHouse = suggest.getSuggestHouse() != null ? suggest.getSuggestHouse() : 0L;
        long totalWeight = suggest.getSuggestWeight() != null ? suggest.getSuggestWeight() : 0L;
        BigDecimal totalArea = suggest.getSuggestArea() != null ? suggest.getSuggestArea() : BigDecimal.ZERO;
        result.setTotalHouse(totalHouse);
        result.setTotalWeight(totalWeight);
        result.setTotalArea(totalArea);

        // ========== 2. 获取小区所有权利人 ==========
        JsonResult<List<HouseObligeeSimple>> obligeeResult = houseObligeeService.queryObligeesByComplexId(complexId);
        List<HouseObligeeSimple> obligeeList = obligeeResult.getData() == null ? new ArrayList<>() : obligeeResult.getData();

        // ========== 3. 获取已响应记录（包含发起人自动生成的响应） ==========
        List<SuggestResponse> responses = suggestResponseService.list(
                new LambdaQueryWrapper<SuggestResponse>()
                        .eq(SuggestResponse::getSuggestId, suggest.getSuggestId())
                        .eq(SuggestResponse::getSuggestResponseStatus, DictConstant.SuggestResponseStatusType.RESPONSE));

        // ========== 4. 构建房屋-权利人关系 ==========
        // houseId → 关联的证件号集合（用于权数计算）
        Map<Long, Set<String>> houseToCerts = new HashMap<>();

        for (HouseObligeeSimple obligee : obligeeList) {
            Long houseId = obligee.getHouseId();
            String pjIdNumber = obligee.getPjIdNumber();
            if (houseId == null || StrUtil.isBlank(pjIdNumber)) {
                continue;
            }
            List<String> certNumbers = StrUtil.split(pjIdNumber, ',');
            for (String cert : certNumbers) {
                if (StrUtil.isBlank(cert)) {
                    continue;
                }
                String certUpper = cert.trim().toUpperCase();
                houseToCerts.computeIfAbsent(houseId, k -> new HashSet<>()).add(certUpper);
            }
        }

        // ========== 5. 计算已响应权数 ==========
        // 已响应权数：以SuggestResponse表中已响应数据为基数，按权利人组合去重，权利人集合相同的房屋算1票
        Set<Long> respondedHouseIds = responses.stream()
                .map(SuggestResponse::getHouseId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        long respondedWeight = respondedHouseIds.stream()
                .map(houseId -> houseToCerts.getOrDefault(houseId, Collections.emptySet()))
                .filter(certs -> !certs.isEmpty())
                .distinct()
                .count();

        result.setRespondedWeight(respondedWeight);

        // ========== 6. 计算已响应业主权数占比(%) ==========
        if (totalWeight > 0) {
            BigDecimal proportion = BigDecimal.valueOf(respondedWeight)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(BigDecimal.valueOf(totalWeight), 2, RoundingMode.HALF_UP);
            result.setRespondedWeightProportion(proportion);
        } else {
            result.setRespondedWeightProportion(BigDecimal.ZERO);
        }

        // ========== 7. 计算已响应业主建筑面积 ==========
        // 以SuggestResponse表中已响应的数据为基，累加每户的面积
        // 面积计算仍需获取房屋列表
        JsonResult<List<HouseVo>> houseResult = remoteHouseService.listByComplexId(complexId);
        List<HouseVo> houseVoList = houseResult.getData() == null ? new ArrayList<>() : houseResult.getData();

        Map<Long, HouseVo> houseMap = houseVoList.stream()
                .collect(Collectors.toMap(HouseVo::getHouseId, h -> h, (a, b) -> a));

        BigDecimal respondedArea = BigDecimal.ZERO;
        for (Long houseId : respondedHouseIds) {
            HouseVo house = houseMap.get(houseId);
            if (house != null) {
                respondedArea = respondedArea.add(getHouseArea(house));
            }
        }
        result.setRespondedArea(respondedArea);
        result.setRespondedHouse((long) respondedHouseIds.size());

        // ========== 8. 计算已响应业主面积占比(%) ==========
        if (totalArea.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal areaProportion = respondedArea
                    .multiply(BigDecimal.valueOf(100))
                    .divide(totalArea, 2, RoundingMode.HALF_UP);
            result.setRespondedAreaProportion(areaProportion);
        } else {
            result.setRespondedAreaProportion(BigDecimal.ZERO);
        }

        return result;
    }

    /**
     * 计算小区总权数和总面积
     * 总权数 = 不同权利人组合数 + 空置房屋数
     * 不同房屋权利人一样算1票；没有权利人的房屋一房一票
     *
     * @param complexId 小区ID
     * @return 总权数和总面积
     */
    public TotalWeightResult calculateTotalWeight(Long complexId) {
        // 获取小区所有房屋
        JsonResult<List<HouseVo>> houseResult = remoteHouseService.listByComplexId(complexId);
        List<HouseVo> houseVoList = houseResult.getData() == null ? new ArrayList<>() : houseResult.getData();

        // 获取小区所有权利人
        JsonResult<List<HouseObligeeSimple>> obligeeResult = houseObligeeService.queryObligeesByComplexId(complexId);
        List<HouseObligeeSimple> obligeeList = obligeeResult.getData() == null ? new ArrayList<>() : obligeeResult.getData();

        // 构建每套房屋的权利人证件号集合
        Map<Long, Set<String>> houseToCerts = new HashMap<>();
        for (HouseObligeeSimple obligee : obligeeList) {
            Long houseId = obligee.getHouseId();
            String pjIdNumber = obligee.getPjIdNumber();
            if (houseId == null || StrUtil.isBlank(pjIdNumber)) {
                continue;
            }
            List<String> certNumbers = StrUtil.split(pjIdNumber, ',');
            for (String cert : certNumbers) {
                if (StrUtil.isBlank(cert)) {
                    continue;
                }
                houseToCerts.computeIfAbsent(houseId, k -> new HashSet<>()).add(cert.trim().toUpperCase());
            }
        }

        // 按权利人组合去重：相同组合的房屋算1票
        Set<Long> housesWithObligees = houseToCerts.keySet();
        long uniqueCombinationCount = houseToCerts.values().stream()
                .distinct()
                .count();

        // 空置房屋：一房一票
        long vacantHouseCount = houseVoList.stream()
                .map(HouseVo::getHouseId)
                .filter(id -> !housesWithObligees.contains(id))
                .count();

        long totalWeight = uniqueCombinationCount + vacantHouseCount;

        // 总建筑面积
        BigDecimal totalArea = houseVoList.stream()
                .map(this::getHouseArea)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        TotalWeightResult totalWeightResult = new TotalWeightResult();
        totalWeightResult.setTotalHouse((long) houseVoList.size());
        totalWeightResult.setTotalWeight(totalWeight);
        totalWeightResult.setTotalArea(totalArea);
        return totalWeightResult;
    }

    /**
     * 获取房屋建筑面积（优先实测面积，否则预测面积）
     */
    private BigDecimal getHouseArea(HouseVo house) {
        BigDecimal actual = house.getActualFloorArea();
        if (actual != null && actual.compareTo(BigDecimal.ZERO) > 0) {
            return actual;
        }
        BigDecimal predict = house.getPredictFloorArea();
        return predict != null ? predict : BigDecimal.ZERO;
    }

    // ==================== 统计结果DTO ====================

    @Data
    public static class TotalWeightResult {
        /** 小区总户数 */
        private Long totalHouse;

        /** 小区总权数 */
        private Long totalWeight;

        /** 小区总建筑面积（㎡） */
        private BigDecimal totalArea;
    }

    @Data
    public static class SuggestStatisticsResult {
        /** 小区总户数 */
        private Long totalHouse;

        /** 已响应总户数 */
        private Long respondedHouse;

        /** 小区总权数（按权数规则计算的总业主人数） */
        private Long totalWeight;

        /** 已响应业主权数 */
        private Long respondedWeight;

        /** 已响应业主权数占比(%) */
        private BigDecimal respondedWeightProportion;

        /** 小区总建筑面积（㎡） */
        private BigDecimal totalArea;

        /** 已响应业主建筑面积（㎡） */
        private BigDecimal respondedArea;

        /** 已响应业主面积占比(%) */
        private BigDecimal respondedAreaProportion;
    }
}
