package com.zhishu.autonomy.decisionRange.constant;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum PurposeEnum {
    RESIDENCE("1", "住宅"),
    LOW_DENSITY("2", "低密度"),
    COMMERCE("3", "商业"),
    WORK("4", "办公"),
    PROPERTY_OCCUPANCY("5", "物业用房"),
    COMMUNITY_OCCUPANCY("6", "社区用房"),
    UNDERGROUND_PARKING_SPACE("98", "地下车位"),
    OTHER("99", "其他");

    private String code;
    private String name;

    PurposeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public static String getNameByCode(String code) {
        PurposeEnum purposeEnum = Arrays.stream(PurposeEnum.values())
                .filter(x -> x.getCode().equals(code))
                .findFirst().orElse(null);
        return purposeEnum == null ? null : purposeEnum.getName();
    }
}
