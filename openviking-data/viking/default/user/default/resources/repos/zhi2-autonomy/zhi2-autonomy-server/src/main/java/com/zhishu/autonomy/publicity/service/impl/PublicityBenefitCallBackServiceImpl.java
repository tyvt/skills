package com.zhishu.autonomy.publicity.service.impl;

import com.zhishu.autonomy.api.publicity.constant.PublicityCallBackBeanType;
import com.zhishu.autonomy.publicity.domain.PublicityInfo;
import com.zhishu.autonomy.publicity.service.PublicityCallbackService;
import com.zhishu.benefit.api.pubLeaseApply.RemotePubLeaseApplyService;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.system.api.msg.RemoteNoticeService;
import com.zhishu.system.api.msg.constant.PublishState;
import com.zhishu.system.api.msg.domain.SysMsgDto;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;

/**
 * @author zhishu
 * @date 2023-11-27 10:02
 */
@Service("publicityBenefitCallbackService")
public class PublicityBenefitCallBackServiceImpl implements PublicityCallbackService {
    @Resource
    private RemotePubLeaseApplyService remotePubLeaseApplyService;

    @Autowired
    RemoteComplexService remoteComplexService;

    @Autowired
    RemoteNoticeService remoteNoticeService;

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void updateOfAddPublicity(PublicityInfo publicityInfo) {
        if(PublicityCallBackBeanType.BENEFIT_LEASE_APPLY.getType().equals(publicityInfo.getPublicityType())) {
            remotePubLeaseApplyService.updateOfAddPublicity(publicityInfo.getPublicityId(), publicityInfo.getRelBusinessId());
        } else if (PublicityCallBackBeanType.BENEFIT_USE_MONEY_APPLY.getType().equals(publicityInfo.getPublicityType())) {

        }
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void updateOfDelPublicity(PublicityInfo publicityInfo) {
        if(PublicityCallBackBeanType.BENEFIT_LEASE_APPLY.getType().equals(publicityInfo.getPublicityType())) {
            remotePubLeaseApplyService.updateOfAddPublicity(null, publicityInfo.getRelBusinessId());
        } else if (PublicityCallBackBeanType.BENEFIT_USE_MONEY_APPLY.getType().equals(publicityInfo.getPublicityType())) {

        }
    }

    @Override
    public void updateOfPublicityRecord(PublicityInfo publicityInfo) {
        //生成公告
        SysMsgDto msg = new SysMsgDto();
        msg.setMsgType("1");
        msg.setDisplayLocation("1");
        msg.setMsgTitle(publicityInfo.getPublicityTopic());
        String content = publicityInfo.getPublicityTopic();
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

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void updateOfPublicityResult(PublicityInfo publicityInfo) {
        if(PublicityCallBackBeanType.BENEFIT_LEASE_APPLY.getType().equals(publicityInfo.getPublicityType())) {
            remotePubLeaseApplyService.updateOfPublicityResult(publicityInfo.getPublicityId(), publicityInfo.getRelBusinessId(), publicityInfo.getPublicityConclusion());
        } else if (PublicityCallBackBeanType.BENEFIT_USE_MONEY_APPLY.getType().equals(publicityInfo.getPublicityType())) {

        }
    }
}
