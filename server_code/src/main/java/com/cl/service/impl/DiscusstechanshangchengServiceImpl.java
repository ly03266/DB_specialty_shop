package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.DiscusstechanshangchengDao;
import com.cl.entity.DiscusstechanshangchengEntity;
import com.cl.service.DiscusstechanshangchengService;
import com.cl.entity.view.DiscusstechanshangchengView;

@Service("discusstechanshangchengService")
public class DiscusstechanshangchengServiceImpl extends ServiceImpl<DiscusstechanshangchengDao, DiscusstechanshangchengEntity> implements DiscusstechanshangchengService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusstechanshangchengEntity> page = this.selectPage(
                new Query<DiscusstechanshangchengEntity>(params).getPage(),
                new EntityWrapper<DiscusstechanshangchengEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusstechanshangchengEntity> wrapper) {
		  Page<DiscusstechanshangchengView> page =new Query<DiscusstechanshangchengView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscusstechanshangchengView> selectListView(Wrapper<DiscusstechanshangchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusstechanshangchengView selectView(Wrapper<DiscusstechanshangchengEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
