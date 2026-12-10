package com.zhishu.autonomy.common.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.zhishu.autonomy.decisionRange.domain.BuildHouse;
import com.zhishu.autonomy.decisionRange.domain.BuildingFloorVo;
import com.zhishu.autonomy.decisionRange.domain.FloorHouseVo;
import com.zhishu.autonomy.decisionRange.domain.UnitHouse;
import com.zhishu.property.api.house.domain.HouseVo;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class BuildingUtil {

    /**
     * 楼层房屋楼盘表
     *
     * @param houseVos
     * @return
     */
    public static List<BuildingFloorVo> getBuildingFloor(List<HouseVo> houseVos, Consumer<BuildHouse> otherOperations) {
        //根据楼楼幢分组
        List<BuildingFloorVo> buildingFloors = new ArrayList<>();
        Map<Long, List<HouseVo>> buildingHouses = houseVos.stream()
                .collect(Collectors.groupingBy(HouseVo::getBuildingVId));
        buildingHouses.forEach((buildingVId, buildHouses) -> {
            BuildingFloorVo buildingFloor = new BuildingFloorVo();
            List<FloorHouseVo> floorHouseList = new ArrayList<>();
            Map<Long, String> maxUnitMap = new HashMap<>();
            //查询是否有一单元
            AtomicReference<Long> firstUnitId = new AtomicReference<>(1L);
            buildHouses.stream().filter(item -> "一单元".equals(item.getUnitName())).findFirst().ifPresent(item -> {
                firstUnitId.set(item.getUnitId());
            });
            //根据楼层分组
            Long finalFirstUnitId = firstUnitId.get();
            Map<BigDecimal, List<HouseVo>> floorHouses = buildHouses.stream()
                    .filter(item -> item.getPhysicalFloor() != null)
                    .map(item -> {
                        item.setUnitId(Optional.ofNullable(item.getUnitId()).orElse(finalFirstUnitId));
                        item.setUnitName(Optional.ofNullable(item.getUnitName()).orElse("一单元"));
                        maxUnitMap.put(item.getUnitId(), item.getUnitName());
                        return item;
                    })
                    .collect(Collectors.groupingBy(HouseVo::getPhysicalFloor));
            //迭代楼层房屋map 根据单元分组
            floorHouses.forEach((floor, houses) -> {
                FloorHouseVo floorHouse = new FloorHouseVo();
                String floorName = floor.toString();
                if(StrUtil.isNotBlank(floorName) && floorName.endsWith(".0")){
                    int ind = floorName.lastIndexOf(".0");
                    if(ind > 0){
                        floorName = StrUtil.sub(floorName, 0, ind);
                    }
                }
                floorHouse.setFloorName(floorName);
                Map<Long, List<HouseVo>> unitHouses = houses.stream().collect(Collectors.groupingBy(HouseVo::getUnitId));
                //补充单元ID和单元名称
                if (unitHouses.size() != maxUnitMap.size()) {
                    maxUnitMap.forEach((k, v) -> {
                        if (!unitHouses.containsKey(k)) {
                            unitHouses.put(k, new ArrayList<>());
                        }
                    });
                }
                //迭代单元房屋map
                List<UnitHouse> unitHouseVos = new ArrayList<>();
                unitHouses.forEach((unitId, item) -> {
                    UnitHouse unitHouseVo = new UnitHouse();
                    List<BuildHouse> houseVoCollect = item.stream().map(houseVoItem -> {
                        BuildHouse houseVo = new BuildHouse();
                        BeanUtil.copyProperties(houseVoItem, houseVo);
                        if (otherOperations != null) {
                            otherOperations.accept(houseVo);
                        }
                        BigDecimal buildingArea = houseVoItem.getActualFloorArea() == null ? houseVoItem.getPredictFloorArea() : houseVoItem.getActualFloorArea();
                        houseVo.setBuildArea(Optional.ofNullable(buildingArea).orElse(BigDecimal.ZERO));
                        houseVo.setConstructionNo(houseVoItem.getBuildingNo());
                        return houseVo;
                    }).collect(Collectors.toList());
                    unitHouseVo.setUnitId(unitId);
                    unitHouseVo.setUnitName(maxUnitMap.get(unitId));
                    unitHouseVo.setTLpHouses(houseVoCollect);
                    unitHouseVos.add(unitHouseVo);
                });
                floorHouse.setUnitHouses(unitHouseVos);
                floorHouseList.add(floorHouse);
            });
            buildingFloor.setBuildingVId(buildingVId);
            buildingFloor.setBuildingNo(buildHouses.get(0).getBuildingNo());
            buildingFloor.setBuildingType(buildHouses.get(0).getBuildingType());
            buildingFloor.setFloorHouses(floorHouseList);
            buildingFloors.add(buildingFloor);
        });
        //根据单元号排序
        buildingFloors.forEach(item -> item.getFloorHouses().forEach(floorHouse -> floorHouse.getUnitHouses().sort(Comparator.comparing(UnitHouse::getUnitId))));
        //根据楼幢buildingVId排序
        buildingFloors.sort(Comparator.comparing(BuildingFloorVo::getBuildingVId));
        return buildingFloors;
    }

    /**
     * 计算房屋面积
     *
     * @param houseVo
     * @return
     */
    public static BigDecimal calculateArea(HouseVo houseVo) {
        if (houseVo.getActualFloorArea() == null || houseVo.getActualFloorArea().compareTo(BigDecimal.ZERO) == 0) {
            return Optional.ofNullable(houseVo.getPredictFloorArea()).orElse(BigDecimal.ZERO);
        } else {
            return Optional.ofNullable(houseVo.getActualFloorArea()).orElse(BigDecimal.ZERO);
        }
    }

    /**
     * 拼接房屋坐落
     *
     * @param complexName 小区名称
     * @param buildingNo          楼幢号
     * @param unitName            单元名
     * @param houseNo              房号
     * @return
     */
    public static String genHousePosition(String complexName, String buildingNo, String unitName, String houseNo) {
        complexName = Optional.ofNullable(complexName).orElse("");
        buildingNo = Optional.ofNullable(buildingNo).orElse("");
        unitName = Optional.ofNullable(unitName).orElse("");
        houseNo = Optional.ofNullable(houseNo).orElse("");
        StringBuilder builder = new StringBuilder();
        builder.append(complexName).append(buildingNo);
        if (cn.hutool.core.util.NumberUtil.isNumber(buildingNo)) {
            builder.append("栋");
        }
        builder.append(unitName).append(houseNo);
        if (NumberUtil.isNumber(houseNo)) {
            builder.append("室");
        }
        return builder.toString();
    }
}
