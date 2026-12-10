package com.zhishu.autonomy.regulation.constant;

import com.zhishu.common.core.exception.ServiceException;
import lombok.Getter;

/**
 * @author zhishu
* @date 2023-10-26
*/
@Getter
public enum VersionTypeConstant {

    /**
     * 版本类型
     */
    DRAFT("草拟", 0L),
    REVISE("修订", 1L),
    FORMAL("正式", 2L);

    private final String message;

    private final Long value;

    VersionTypeConstant(String message, Long value){
        this.message = message;
        this.value = value;
    }

    public static VersionTypeConstant getByValue(Long value){
        for (VersionTypeConstant versionType : VersionTypeConstant.values()) {
            if (versionType.getValue().equals(value)) {
                return versionType;
            }
        }
        throw new ServiceException("版本类型字段异常");
    }
}