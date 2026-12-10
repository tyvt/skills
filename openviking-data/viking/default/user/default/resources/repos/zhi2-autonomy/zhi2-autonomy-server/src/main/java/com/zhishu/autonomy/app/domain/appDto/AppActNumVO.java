package com.zhishu.autonomy.app.domain.appDto;

import lombok.Data;

@Data
public class AppActNumVO {

    /**
     * 类型名称(业主表决,业委会选举)
     */
    private String name;

    /**
     * 未参与的活动数量
     */
    private Integer num;
}
