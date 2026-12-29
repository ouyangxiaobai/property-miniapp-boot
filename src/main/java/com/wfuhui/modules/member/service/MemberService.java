package com.wfuhui.modules.member.service;

import java.util.List;
import java.util.Map;

import com.wfuhui.modules.member.entity.MemberEntity;

/**
 * 用户
 * 
 * @author xxx
 * @email xxx
 */
public interface MemberService {
	
	MemberEntity queryObject(Long id);
	
	List<MemberEntity> queryList(Map<String, Object> map);
	
	int queryTotal(Map<String, Object> map);
	
	void save(MemberEntity member);
	
	void update(MemberEntity member);
	
	void delete(Long id);
	
	void deleteBatch(Integer[] ids);

	MemberEntity queryByLoginName(String loginName);

	void updatePwd(Long id, String password);
}
