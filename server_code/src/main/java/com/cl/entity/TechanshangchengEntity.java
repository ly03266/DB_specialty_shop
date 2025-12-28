package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 特产商城
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-02-26 12:03:00
 */
@TableName("techanshangcheng")
public class TechanshangchengEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public TechanshangchengEntity() {
		
	}
	
	public TechanshangchengEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 名称
	 */
					
	private String mingcheng;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 特产分类
	 */
					
	private String techanfenlei;
	
	/**
	 * 产地
	 */
					
	private String chandi;
	
	/**
	 * 规格
	 */
					
	private String guige;
	
	/**
	 * 保质期
	 */
					
	private String baozhiqi;
	
	/**
	 * 营养价值
	 */
					
	private String yingyangjiazhi;
	
	/**
	 * 植物外观
	 */
					
	private String zhiwuwaiguan;
	
	/**
	 * 生长习性
	 */
					
	private String shengzhangxixing;
	
	/**
	 * 食用禁忌
	 */
					
	private String shiyongjinji;
	
	/**
	 * 特产详情
	 */
					
	private String techanxiangqing;
	
	/**
	 * 价格
	 */
					
	private Double price;
	
	/**
	 * 赞
	 */
					
	private Integer thumbsupNumber;
	
	/**
	 * 踩
	 */
					
	private Integer crazilyNumber;
	
	/**
	 * 收藏数
	 */
					
	private Integer storeupNumber;
	
	/**
	 * 评论数
	 */
					
	private Integer discussNumber;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	/**
	 * 单限
	 */
					
	private Integer onelimittimes;
	
	/**
	 * 库存
	 */
					
	private Integer alllimittimes;
	

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：名称
	 */
	public void setMingcheng(String mingcheng) {
		this.mingcheng = mingcheng;
	}
	/**
	 * 获取：名称
	 */
	public String getMingcheng() {
		return mingcheng;
	}
	/**
	 * 设置：图片
	 */
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
	/**
	 * 设置：特产分类
	 */
	public void setTechanfenlei(String techanfenlei) {
		this.techanfenlei = techanfenlei;
	}
	/**
	 * 获取：特产分类
	 */
	public String getTechanfenlei() {
		return techanfenlei;
	}
	/**
	 * 设置：产地
	 */
	public void setChandi(String chandi) {
		this.chandi = chandi;
	}
	/**
	 * 获取：产地
	 */
	public String getChandi() {
		return chandi;
	}
	/**
	 * 设置：规格
	 */
	public void setGuige(String guige) {
		this.guige = guige;
	}
	/**
	 * 获取：规格
	 */
	public String getGuige() {
		return guige;
	}
	/**
	 * 设置：保质期
	 */
	public void setBaozhiqi(String baozhiqi) {
		this.baozhiqi = baozhiqi;
	}
	/**
	 * 获取：保质期
	 */
	public String getBaozhiqi() {
		return baozhiqi;
	}
	/**
	 * 设置：营养价值
	 */
	public void setYingyangjiazhi(String yingyangjiazhi) {
		this.yingyangjiazhi = yingyangjiazhi;
	}
	/**
	 * 获取：营养价值
	 */
	public String getYingyangjiazhi() {
		return yingyangjiazhi;
	}
	/**
	 * 设置：植物外观
	 */
	public void setZhiwuwaiguan(String zhiwuwaiguan) {
		this.zhiwuwaiguan = zhiwuwaiguan;
	}
	/**
	 * 获取：植物外观
	 */
	public String getZhiwuwaiguan() {
		return zhiwuwaiguan;
	}
	/**
	 * 设置：生长习性
	 */
	public void setShengzhangxixing(String shengzhangxixing) {
		this.shengzhangxixing = shengzhangxixing;
	}
	/**
	 * 获取：生长习性
	 */
	public String getShengzhangxixing() {
		return shengzhangxixing;
	}
	/**
	 * 设置：食用禁忌
	 */
	public void setShiyongjinji(String shiyongjinji) {
		this.shiyongjinji = shiyongjinji;
	}
	/**
	 * 获取：食用禁忌
	 */
	public String getShiyongjinji() {
		return shiyongjinji;
	}
	/**
	 * 设置：特产详情
	 */
	public void setTechanxiangqing(String techanxiangqing) {
		this.techanxiangqing = techanxiangqing;
	}
	/**
	 * 获取：特产详情
	 */
	public String getTechanxiangqing() {
		return techanxiangqing;
	}
	/**
	 * 设置：价格
	 */
	public void setPrice(Double price) {
		this.price = price;
	}
	/**
	 * 获取：价格
	 */
	public Double getPrice() {
		return price;
	}
	/**
	 * 设置：赞
	 */
	public void setThumbsupNumber(Integer thumbsupNumber) {
		this.thumbsupNumber = thumbsupNumber;
	}
	/**
	 * 获取：赞
	 */
	public Integer getThumbsupNumber() {
		return thumbsupNumber;
	}
	/**
	 * 设置：踩
	 */
	public void setCrazilyNumber(Integer crazilyNumber) {
		this.crazilyNumber = crazilyNumber;
	}
	/**
	 * 获取：踩
	 */
	public Integer getCrazilyNumber() {
		return crazilyNumber;
	}
	/**
	 * 设置：收藏数
	 */
	public void setStoreupNumber(Integer storeupNumber) {
		this.storeupNumber = storeupNumber;
	}
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupNumber() {
		return storeupNumber;
	}
	/**
	 * 设置：评论数
	 */
	public void setDiscussNumber(Integer discussNumber) {
		this.discussNumber = discussNumber;
	}
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussNumber() {
		return discussNumber;
	}
	/**
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
	/**
	 * 设置：单限
	 */
	public void setOnelimittimes(Integer onelimittimes) {
		this.onelimittimes = onelimittimes;
	}
	/**
	 * 获取：单限
	 */
	public Integer getOnelimittimes() {
		return onelimittimes;
	}
	/**
	 * 设置：库存
	 */
	public void setAlllimittimes(Integer alllimittimes) {
		this.alllimittimes = alllimittimes;
	}
	/**
	 * 获取：库存
	 */
	public Integer getAlllimittimes() {
		return alllimittimes;
	}

}
