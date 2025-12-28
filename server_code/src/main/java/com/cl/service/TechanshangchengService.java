package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.TechanshangchengEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TechanshangchengView;


/**
 * 特产商城
 *
 * @author 
 * @email 
 * @date 2025-02-26 12:03:00
 */
public interface TechanshangchengService extends IService<TechanshangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<TechanshangchengView> selectListView(Wrapper<TechanshangchengEntity> wrapper);
   	
   	TechanshangchengView selectView(@Param("ew") Wrapper<TechanshangchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<TechanshangchengEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<TechanshangchengEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<TechanshangchengEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<TechanshangchengEntity> wrapper);



}

