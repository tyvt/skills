package com.zhishu.autonomy.decisionInquiry.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.decisionInquiry.domain.DecisionInquiryDto;
import com.zhishu.autonomy.decisionInquiry.domain.DecisionInquiryListDto;
import com.zhishu.autonomy.decisionInquiry.domain.DecisionInquiryQueryDto;

public interface DecisionInquiryService {
    Long decision(DecisionInquiryDto dto);

    IPage<DecisionInquiryListDto> page(Integer pageNum, Integer pageSize, DecisionInquiryQueryDto queryDto);
}
