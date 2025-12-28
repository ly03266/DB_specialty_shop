package com.cl.dao;

import com.cl.entity.TechanshangchengEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TechanshangchengView;


/**
 * 特产商城
 * 
 * @author 
 * @email 
 * @date 2025-02-26 12:03:00
 */
public interface TechanshangchengDao extends BaseMapper<TechanshangchengEntity> {
	
	List<TechanshangchengView> selectListView(@Param("ew") Wrapper<TechanshangchengEntity> wrapper);

	List<TechanshangchengView> selectListView(Pagination page,@Param("ew") Wrapper<TechanshangchengEntity> wrapper);
	
	TechanshangchengView selectView(@Param("ew") Wrapper<TechanshangchengEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<TechanshangchengEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<TechanshangchengEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<TechanshangchengEntity> wrapper);



}
