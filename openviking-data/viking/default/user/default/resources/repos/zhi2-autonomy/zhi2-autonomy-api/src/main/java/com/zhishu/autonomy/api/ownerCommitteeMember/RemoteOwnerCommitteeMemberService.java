package com.zhishu.autonomy.api.ownerCommitteeMember;

import com.zhishu.autonomy.api.ownerCommitteeMember.domain.OwnerCommitteeMemberBasicVo;
import com.zhishu.autonomy.api.ownerCommitteeMember.factory.RemoteOwnerCommitteeMemberFallbackFactory;
import com.zhishu.common.web.domain.JsonResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        contextId = "remoteOwnerCommitteeMemberService",
        value = "${feign-service.autonomy:zhi2-autonomy}",
        fallbackFactory = RemoteOwnerCommitteeMemberFallbackFactory.class
)
public interface RemoteOwnerCommitteeMemberService {
    /**
     * 查询公示信息
     *
     * @param complexName
     * @return
     */
    @GetMapping("/v2.0/autonomy/ownerCommitteeMember/listByComplex")
    JsonResult<List<OwnerCommitteeMemberBasicVo>> listByComplex(@RequestParam("complexName") String complexName);
}
