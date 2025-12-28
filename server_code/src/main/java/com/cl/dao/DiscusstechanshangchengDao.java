package com.cl.dao;

import com.cl.entity.DiscusstechanshangchengEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusstechanshangchengView;


/**
 * 特产商城评论表
 * 
 * @author 
 * @email 
 * @date 2025-02-26 12:03:00
 */
public interface DiscusstechanshangchengDao extends BaseMapper<DiscusstechanshangchengEntity> {
	
	List<DiscusstechanshangchengView> selectListView(@Param("ew") Wrapper<DiscusstechanshangchengEntity> wrapper);

	List<DiscusstechanshangchengView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusstechanshangchengEntity> wrapper);
	
	DiscusstechanshangchengView selectView(@Param("ew") Wrapper<DiscusstechanshangchengEntity> wrapper);


}
