package com.wfuhui.modules.cms.service;

import java.util.List;
import java.util.Map;

import com.wfuhui.modules.cms.entity.CommentEntity;

/**
 * 
 * @author lizhengle
 * @email 
 */
public interface CommentService {
	
	CommentEntity queryObject(Integer id);
	
	List<CommentEntity> queryList(Map<String, Object> map);
	
	int queryTotal(Map<String, Object> map);
	
	void save(CommentEntity comment);
	
	void update(CommentEntity comment);
	
	void delete(Integer id);
	
	void deleteBatch(Integer[] ids);
}
