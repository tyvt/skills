package com.zhishu.autonomy.regulation.constant;

import com.zhishu.common.core.exception.ServiceException;
import lombok.Getter;

/**
 * @author zhishu
* @date 2023-10-26
*/
@Getter
public enum RegulationTypeConstant {

    /**
     * 规则类型
     * Management Regulations
     *
     * Work rules
     *
     * rules of procedure
     */
    MANAGE_REGULATION("管理规约", 1L),
    WORK_REGULATION("工作规则", 2L),
    PROCEDURE_REGULATION("议事规则", 3L);

    private final String message;

    private final Long value;

    RegulationTypeConstant(String message, Long value){
        this.message = message;
        this.value = value;
    }

    public static RegulationTypeConstant getByValue(Long value){
        for (RegulationTypeConstant regulationType : RegulationTypeConstant.values()) {
            if (regulationType.getValue().equals(value)) {
                return regulationType;
            }
        }
        throw new ServiceException("规则类型字段异常");
    }
}