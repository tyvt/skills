package com.zhishu.autonomy.suggestTopic.domain;

import com.zhishu.autonomy.suggest.domain.SuggestVo;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

/**
 * 倡议议题VO对象 t_suggest_topic
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议议题树状图Vo对象" , description = "")
public class SuggestTopicParentVo {

    SuggestVo parent;

    List<SuggestVo> childrenSuggestVoList;

}
