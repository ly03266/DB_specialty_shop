package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscusstechanshangchengEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusstechanshangchengView;


/**
 * 特产商城评论表
 *
 * @author 
 * @email 
 * @date 2025-02-26 12:03:00
 */
public interface DiscusstechanshangchengService extends IService<DiscusstechanshangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusstechanshangchengView> selectListView(Wrapper<DiscusstechanshangchengEntity> wrapper);
   	
   	DiscusstechanshangchengView selectView(@Param("ew") Wrapper<DiscusstechanshangchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusstechanshangchengEntity> wrapper);
   	
   
}

