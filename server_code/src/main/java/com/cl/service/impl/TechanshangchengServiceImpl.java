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


import com.cl.dao.TechanshangchengDao;
import com.cl.entity.TechanshangchengEntity;
import com.cl.service.TechanshangchengService;
import com.cl.entity.view.TechanshangchengView;

@Service("techanshangchengService")
public class TechanshangchengServiceImpl extends ServiceImpl<TechanshangchengDao, TechanshangchengEntity> implements TechanshangchengService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<TechanshangchengEntity> page = this.selectPage(
                new Query<TechanshangchengEntity>(params).getPage(),
                new EntityWrapper<TechanshangchengEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<TechanshangchengEntity> wrapper) {
		  Page<TechanshangchengView> page =new Query<TechanshangchengView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<TechanshangchengView> selectListView(Wrapper<TechanshangchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public TechanshangchengView selectView(Wrapper<TechanshangchengEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<TechanshangchengEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<TechanshangchengEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<TechanshangchengEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
