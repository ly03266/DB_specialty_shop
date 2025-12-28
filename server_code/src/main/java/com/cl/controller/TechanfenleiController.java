package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.TechanfenleiEntity;
import com.cl.entity.view.TechanfenleiView;

import com.cl.service.TechanfenleiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 特产分类
 * 后端接口
 * @author 
 * @email 
 * @date 2025-02-26 12:03:00
 */
@RestController
@RequestMapping("/techanfenlei")
public class TechanfenleiController {
    @Autowired
    private TechanfenleiService techanfenleiService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,TechanfenleiEntity techanfenlei,
                                            HttpServletRequest request){
                                    EntityWrapper<TechanfenleiEntity> ew = new EntityWrapper<TechanfenleiEntity>();
                                                        
        
        
        PageUtils page = techanfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, techanfenlei), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,TechanfenleiEntity techanfenlei, 
		HttpServletRequest request){
        EntityWrapper<TechanfenleiEntity> ew = new EntityWrapper<TechanfenleiEntity>();

		PageUtils page = techanfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, techanfenlei), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( TechanfenleiEntity techanfenlei){
       	EntityWrapper<TechanfenleiEntity> ew = new EntityWrapper<TechanfenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( techanfenlei, "techanfenlei")); 
        return R.ok().put("data", techanfenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(TechanfenleiEntity techanfenlei){
        EntityWrapper< TechanfenleiEntity> ew = new EntityWrapper< TechanfenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( techanfenlei, "techanfenlei")); 
		TechanfenleiView techanfenleiView =  techanfenleiService.selectView(ew);
		return R.ok("查询特产分类成功").put("data", techanfenleiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        TechanfenleiEntity techanfenlei = techanfenleiService.selectById(id);
		techanfenlei = techanfenleiService.selectView(new EntityWrapper<TechanfenleiEntity>().eq("id", id));
        return R.ok().put("data", techanfenlei);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        TechanfenleiEntity techanfenlei = techanfenleiService.selectById(id);
		techanfenlei = techanfenleiService.selectView(new EntityWrapper<TechanfenleiEntity>().eq("id", id));
        return R.ok().put("data", techanfenlei);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody TechanfenleiEntity techanfenlei, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(techanfenlei);
        techanfenleiService.insert(techanfenlei);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody TechanfenleiEntity techanfenlei, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(techanfenlei);
        techanfenleiService.insert(techanfenlei);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody TechanfenleiEntity techanfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(techanfenlei);
        techanfenleiService.updateById(techanfenlei);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        techanfenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
