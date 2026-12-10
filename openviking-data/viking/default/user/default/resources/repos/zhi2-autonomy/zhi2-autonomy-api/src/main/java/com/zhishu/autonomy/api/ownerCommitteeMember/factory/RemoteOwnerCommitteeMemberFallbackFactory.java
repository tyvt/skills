package com.zhishu.autonomy.api.ownerCommitteeMember.factory;


import com.zhishu.autonomy.api.ownerCommitteeMember.RemoteOwnerCommitteeMemberService;
import com.zhishu.autonomy.api.ownerCommitteeMember.domain.OwnerCommitteeMemberBasicVo;
import com.zhishu.common.web.domain.JsonResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;

import java.util.List;


@Slf4j
public class RemoteOwnerCommitteeMemberFallbackFactory implements FallbackFactory<RemoteOwnerCommitteeMemberService> {

    @Override
    public RemoteOwnerCommitteeMemberService create(Throwable cause) {
        return new RemoteOwnerCommitteeMemberService() {
            @Override
            public JsonResult<List<OwnerCommitteeMemberBasicVo>> listByComplex(String complexName){
                return JsonResult.fail("查询业委会委员失败");
            }
        };
    }
}
