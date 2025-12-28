package com.cl.dao;

import com.cl.entity.TechanfenleiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TechanfenleiView;


/**
 * 特产分类
 * 
 * @author 
 * @email 
 * @date 2025-02-26 12:03:00
 */
public interface TechanfenleiDao extends BaseMapper<TechanfenleiEntity> {
	
	List<TechanfenleiView> selectListView(@Param("ew") Wrapper<TechanfenleiEntity> wrapper);

	List<TechanfenleiView> selectListView(Pagination page,@Param("ew") Wrapper<TechanfenleiEntity> wrapper);
	
	TechanfenleiView selectView(@Param("ew") Wrapper<TechanfenleiEntity> wrapper);


}
