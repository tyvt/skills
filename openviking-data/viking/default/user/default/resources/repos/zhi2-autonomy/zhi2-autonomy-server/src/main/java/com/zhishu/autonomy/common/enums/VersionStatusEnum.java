package com.zhishu.autonomy.common.enums;

import com.zhishu.common.core.exception.ServiceException;
import lombok.Getter;

@Getter
public enum VersionStatusEnum {

    PRESENT(1L, "当前版本"),
    HISTORY(2L, "历史版本");

    private final Long code;

    private final String message;

    VersionStatusEnum(Long code, String message) {
        this.code = code;
        this.message = message;
    }


    public static VersionStatusEnum getByCode(Long code){
        for (VersionStatusEnum versionType : VersionStatusEnum.values()) {
            if (versionType.getCode().equals(code)) {
                return versionType;
            }
        }
        throw new ServiceException("版本类型字段异常");
    }

}
