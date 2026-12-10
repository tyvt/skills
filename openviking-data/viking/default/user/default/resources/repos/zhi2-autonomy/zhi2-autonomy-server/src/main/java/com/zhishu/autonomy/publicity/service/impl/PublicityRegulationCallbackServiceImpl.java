package com.zhishu.autonomy.publicity.service.impl;

import com.zhishu.autonomy.publicity.service.PublicityCallbackService;
import com.zhishu.autonomy.regulation.constant.VersionTypeConstant;
import com.zhishu.autonomy.regulation.domain.Regulation;
import com.zhishu.autonomy.regulation.service.RegulationService;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.autonomy.publicity.domain.PublicityInfo;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.system.api.msg.RemoteNoticeService;
import com.zhishu.system.api.msg.constant.PublishState;
import com.zhishu.system.api.msg.domain.SysMsgDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * @author zhishu
 * @date 2023-11-27 11:04
 */
@Service("publicityRegulationCallbackService")
public class PublicityRegulationCallbackServiceImpl implements PublicityCallbackService {

    @Autowired
    RegulationService regulationService;

    @Autowired
    RemoteComplexService remoteComplexService;

    @Autowired
    RemoteNoticeService remoteNoticeService;

    @Override
    public void updateOfAddPublicity(PublicityInfo publicityInfo) {
        regulationService.updateByPublicity(publicityInfo.getRelBusinessId(), publicityInfo);
    }

    @Override
    public void updateOfPublicityResult(PublicityInfo publicityInfo) {
    }

    @Override
    public void updateOfDelPublicity(PublicityInfo publicityInfo) {
    }

    @Override
    public void updateOfPublicityRecord(PublicityInfo publicityInfo) {
        //拟定修订公示发布公告
        Regulation regulation = regulationService.getById(publicityInfo.getRelBusinessId());
        if (regulation.getVersionType().equals(VersionTypeConstant.DRAFT.getValue())) {
            //生成公告
            SysMsgDto msg = new SysMsgDto();
            msg.setMsgType("1");
            msg.setDisplayLocation("1");
            msg.setMsgTitle(publicityInfo.getPublicityTopic());
            String content = regulation.getContent();
//            if(StringUtils.hasText(regulation.getContent2())){
//                content = content + regulation.getContent2();
//            }
            msg.setMsgContent(content);
            msg.setPublishTime(publicityInfo.getPublicityBeginDate());
            msg.setEffectiveTime(publicityInfo.getPublicityEndDate());
            msg.setPublishUnit(publicityInfo.getComplexName());
            msg.setUseRange("1");
            msg.setRangeType("1");
            JsonResult<ComplexDto> complex = remoteComplexService.getById(publicityInfo.getComplexId());
            msg.setRangeList(Collections.singletonList(complex.getCheckedData().getDeptId()));
            msg.setPublishState(PublishState.PUBLISH);
            JsonResult<Long> jsonResult = remoteNoticeService.addFinishedMsg(msg);
            jsonResult.getCheckedData();
        }
    }
}
