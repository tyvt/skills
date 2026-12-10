package com.zhishu.autonomy.ownerCommitteeUser.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeDto;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUser;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUserDto;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUserListDto;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUserVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 用户信息Mapper接口
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Mapper
public interface OwnerCommitteeUserMapper extends BaseMapper<OwnerCommitteeUser> {

}
