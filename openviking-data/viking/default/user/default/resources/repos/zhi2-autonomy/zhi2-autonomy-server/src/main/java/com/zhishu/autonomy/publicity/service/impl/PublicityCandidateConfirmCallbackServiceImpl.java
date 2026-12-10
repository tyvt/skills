package com.zhishu.autonomy.publicity.service.impl;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApplyListVo;
import com.zhishu.autonomy.ownerCandidateApply.service.OwnerCandidateApplyService;
import com.zhishu.autonomy.ownerCandidateCollect.constant.CollectBusinessTypeConstant;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirm;
import com.zhishu.autonomy.ownerCandidateConfirm.service.OwnerCandidateConfirmService;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import com.zhishu.autonomy.ownerCommitteeCandidate.service.OwnerCommitteeCandidateService;
import com.zhishu.autonomy.preparatoryMember.domain.PreparatoryMemberVo;
import com.zhishu.autonomy.preparatoryMember.service.PreparatoryMemberService;
import com.zhishu.autonomy.publicity.service.PublicityCallbackService;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.autonomy.publicity.domain.PublicityInfo;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.system.api.common.util.DictUtils;
import com.zhishu.system.api.msg.RemoteNoticeService;
import com.zhishu.system.api.msg.constant.PublishState;
import com.zhishu.system.api.msg.domain.SysMsgDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author zhishu
 * @date 2023-11-27 10:58
 */
@Service("publicityCandidateConfirmCallbackService")
public class PublicityCandidateConfirmCallbackServiceImpl implements PublicityCallbackService {

    @Autowired
    OwnerCandidateConfirmService ownerCandidateConfirmService;

    @Autowired
    PreparatoryMemberService preparatoryMemberService;

    @Autowired
    OwnerCommitteeCandidateService ownerCommitteeCandidateService;

    @Autowired
    RemoteComplexService remoteComplexService;

    @Autowired
    RemoteNoticeService remoteNoticeService;

    @Autowired
    OwnerCandidateApplyService ownerCandidateApplyService;

    @Override
    public void updateOfAddPublicity(PublicityInfo publicityInfo) {
        Long candidateConfirmId = publicityInfo.getRelBusinessId();
        ownerCandidateConfirmService.updateByPublicity(candidateConfirmId, publicityInfo);
        List<Map<String, String>> contents = new ArrayList<>();
        OwnerCandidateConfirm confirm = ownerCandidateConfirmService.getById(candidateConfirmId);
        if(CollectBusinessTypeConstant.PREPARATORY_GROUP.equals(confirm.getBusinessType())){
            List<PreparatoryMemberVo> preparatoryMemberVos = preparatoryMemberService.listByCandidateConfirmIds(Collections.singletonList(confirm.getCandidateConfirmId()));
            List<Long> applyIds = preparatoryMemberVos.stream().map(PreparatoryMemberVo::getCandidateApplyId).collect(Collectors.toList());
            List<OwnerCandidateApplyListVo> ownerCandidateApplyListVos = ownerCandidateApplyService.listAllByIds(applyIds);
            ownerCandidateApplyListVos.forEach(pm -> {
                String sex = DictUtils.getDictLabelByTypeAndValue(pm.getSex(), "sys_user_sex", "");
                String politics = DictUtils.getDictLabelByTypeAndValue(pm.getPoliticsStatus(), "T_MF_POLITICS_STATUS", "");
                Map<String, String> map = new HashMap<>();
                map.put("姓名", pm.getApplyUserName());
                map.put("性别", sex);
                map.put("出生年月", DateUtils.format(pm.getYearOfBirth(),"yyyy-MM"));
                map.put("政治面貌", politics);
                map.put("职务", pm.getJob());
                map.put("工作单位", pm.getWorkCompany());
                map.put("房屋坐落", pm.getPosition());
                contents.add(map);
            });
        }else if(CollectBusinessTypeConstant.COMMITTEE.equals(confirm.getBusinessType())){
            List<OwnerCommitteeCandidate> committeeCandidates = ownerCommitteeCandidateService.listByCandidateConfirmIds(Collections.singletonList(confirm.getCandidateConfirmId()));
            List<Long> applyIds = committeeCandidates.stream().map(OwnerCommitteeCandidate::getCandidateApplyId).collect(Collectors.toList());
            List<OwnerCandidateApplyListVo> ownerCandidateApplyListVos = ownerCandidateApplyService.listAllByIds(applyIds);
            ownerCandidateApplyListVos.forEach(cc -> {
                String sex = DictUtils.getDictLabelByTypeAndValue(cc.getSex(), "sys_user_sex", "");
                String politics = DictUtils.getDictLabelByTypeAndValue(cc.getPoliticsStatus(), "T_MF_POLITICS_STATUS", "");
                Map<String, String> map = new HashMap<>();
                map.put("姓名", cc.getApplyUserName());
                map.put("性别", sex);
                map.put("出生年月", DateUtils.format(cc.getYearOfBirth(),"yyyy-MM"));
                map.put("政治面貌", politics);
                map.put("职务", cc.getJob());
                map.put("工作单位", cc.getWorkCompany());
                map.put("房屋坐落", cc.getPosition());
                contents.add(map);
            });
        }
        //生成公告
        SysMsgDto msg = new SysMsgDto();
        msg.setMsgType("1");
        msg.setDisplayLocation("1");
        msg.setMsgTitle(publicityInfo.getPublicityTopic());
        msg.setMsgContent(getContent(contents));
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
        Long candidateConfirmId = publicityInfo.getRelBusinessId();
        ownerCandidateConfirmService.updateByPublicity(candidateConfirmId, publicityInfo);
    }

    @Override
    public void updateOfDelPublicity(PublicityInfo publicityInfo) {
        Long candidateConfirmId = publicityInfo.getRelBusinessId();
        publicityInfo.setPublicityId(null);
        publicityInfo.setPublicityConclusion(null);
        ownerCandidateConfirmService.updateByPublicity(candidateConfirmId, publicityInfo);
    }

    @Override
    public void updateOfPublicityRecord(PublicityInfo publicityInfo) {
    }

    private String getContent(List<Map<String, String>> contents){
        return "  <table align='center' style='border: 1px solid #000;border-collapse: collapse;width: 100%;' >" +
                "    <thead>" +
                "      <tr>" +
                "        <th style='border: 1px solid #000;text-align: center;padding: 0 4px;' >姓名</th>" +
                "        <th style='border: 1px solid #000;text-align: center;padding: 0 4px;' >性别</th>" +
                "        <th style='border: 1px solid #000;text-align: center;padding: 0 4px;' >出生年月</th>" +
                "        <th style='border: 1px solid #000;text-align: center;padding: 0 4px;' >政治面貌</th>" +
                "        <th style='border: 1px solid #000;text-align: center;padding: 0 4px;' >职务</th>" +
                "        <th style='border: 1px solid #000;text-align: center;padding: 0 4px;' >工作单位</th>" +
                "        <th style='border: 1px solid #000;text-align: center;padding: 0 4px;' >房屋坐落</th>" +
                "      </tr>" +
                "    </thead>" +
                "    <tbody>"
                + getContentBody(contents) +
                "    </tbody>" +
                "  </table>";
    }

    private String getContentBody(List<Map<String, String>> contents){
        StringBuffer content = new StringBuffer();
        String style = " style='border: 1px solid #000;text-align: center;padding: 0 4px;' ";
        contents.forEach(c -> {
            content.append("<tr>");
            content.append("   <td").append(style).append(">").append(null == c.get("姓名") ?  "" : c.get("姓名")).append("</td>");
            content.append("   <td").append(style).append(">").append(null == c.get("性别") ?  "" : c.get("性别")).append("</td>");
            content.append("   <td").append(style).append(">").append(null == c.get("出生年月") ?  "" : c.get("出生年月")).append("</td>");
            content.append("   <td").append(style).append(">").append(null == c.get("政治面貌") ?  "" : c.get("政治面貌")).append("</td>");
            content.append("   <td").append(style).append(">").append(null == c.get("职务") ?  "" : c.get("职务")).append("</td>");
            content.append("   <td").append(style).append(">").append(null == c.get("工作单位") ?  "" : c.get("工作单位")).append("</td>");
            content.append("   <td").append(style).append(">").append(null == c.get("房屋坐落") ?  "" : c.get("房屋坐落")).append("</td>");
            content.append("</tr>");
        });
        return content.toString();
    }
}
