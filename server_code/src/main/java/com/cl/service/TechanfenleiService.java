package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.TechanfenleiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TechanfenleiView;


/**
 * 特产分类
 *
 * @author 
 * @email 
 * @date 2025-02-26 12:03:00
 */
public interface TechanfenleiService extends IService<TechanfenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<TechanfenleiView> selectListView(Wrapper<TechanfenleiEntity> wrapper);
   	
   	TechanfenleiView selectView(@Param("ew") Wrapper<TechanfenleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<TechanfenleiEntity> wrapper);
   	
   
}

