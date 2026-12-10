package com.zhishu.autonomy.publicity.service.impl;

import com.zhishu.autonomy.ownerCommitteeVersion.service.OwnerCommitteeVersionService;
import com.zhishu.autonomy.publicity.service.PublicityCallbackService;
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
 * @date 2023-11-27 10:58
 */
@Service("publicityCommitteeVersionCallbackService")
public class PublicityCommitteeVersionCallbackServiceImpl implements PublicityCallbackService {

    @Autowired
    OwnerCommitteeVersionService ownerCommitteeVersionService;

    @Autowired
    RemoteComplexService remoteComplexService;

    @Autowired
    RemoteNoticeService remoteNoticeService;

    @Override
    public void updateOfAddPublicity(PublicityInfo publicityInfo) {
        Long ownerCommitteeVersionId = publicityInfo.getRelBusinessId();
        ownerCommitteeVersionService.updateByPublicity(ownerCommitteeVersionId, publicityInfo);
        //生成公告
        SysMsgDto msg = new SysMsgDto();
        msg.setMsgType("1");
        msg.setDisplayLocation("1");
        msg.setMsgTitle(publicityInfo.getPublicityTopic());
        msg.setMsgContent("公告内容链接");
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
    public void updateOfPublicityResult(PublicityInfo publicityInfo) {
    }

    @Override
    public void updateOfDelPublicity(PublicityInfo publicityInfo) {
    }

    @Override
    public void updateOfPublicityRecord(PublicityInfo publicityInfo) {
    }
}
