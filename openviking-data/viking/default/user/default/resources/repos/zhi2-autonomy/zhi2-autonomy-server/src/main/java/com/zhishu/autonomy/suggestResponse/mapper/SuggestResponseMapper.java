package com.zhishu.autonomy.suggestResponse.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhishu.autonomy.suggestResponse.domain.SuggestResponse;
import com.zhishu.autonomy.suggestResponse.domain.SuggestResponseDto;

/**
 * 倡议响应Mapper接口
 *
 * @author zhishu
 * @date 2023-08-11
 */
public interface SuggestResponseMapper extends BaseMapper<SuggestResponse> {
    int cancelTSuggestResponse(SuggestResponseDto suggestReponseDto);
}
