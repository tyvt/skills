package com.zhishu.autonomy.suggest.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggest.domain.SuggestCancelDto;
import com.zhishu.autonomy.suggest.domain.SuggestCloseDto;
import com.zhishu.autonomy.suggest.domain.SuggestDto;

/**
 * 倡议Mapper接口
 *
 * @author zhishu
 * @date 2023-08-11
 */
public interface SuggestMapper extends BaseMapper<Suggest>{

        /**
         *  关闭倡议
         * @param suggestCloseDto
         * @return
         */
        public int updateSuggestById(SuggestCloseDto suggestCloseDto);

        /**
         *  撤回倡议
         * @param suggestCancelDto
         * @return
         */
        public int cancelTSuggest(SuggestCancelDto suggestCancelDto);
}
