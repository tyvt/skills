package com.zhishu.autonomy.suggestTopic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopic;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopicDownVo;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopicQueryDto;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopicVo;

import java.util.List;

/**
 * 倡议议题Mapper接口
 *
 * @author zhishu
 * @date 2023-08-11
 */
public interface SuggestTopicMapper extends BaseMapper<SuggestTopic> {

    /**
     * 获取议题下拉列表
     *
     * @param queryDto
     * @return
     */
    List<SuggestTopicDownVo> selectSuggestTopicDownList(SuggestTopicQueryDto queryDto);

    List<SuggestTopicVo> selectSuggestParentTreeList(SuggestTopicQueryDto queryDto);

}
