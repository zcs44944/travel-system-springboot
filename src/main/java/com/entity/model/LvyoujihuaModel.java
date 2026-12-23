package com.entity.model;

import com.entity.LvyoujihuaEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 旅游计划
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-01-05 11:30:17
 */
public class LvyoujihuaModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 计划封面
	 */
	
	private String jihuafengmian;
		
	/**
	 * 出发地
	 */
	
	private String chufadi;
		
	/**
	 * 目的地
	 */
	
	private String mudedi;
		
	/**
	 * 计划天数
	 */
	
	private Integer jihuatianshu;
		
	/**
	 * 计划内容
	 */
	
	private String jihuaneirong;
		
	/**
	 * 行程内容
	 */
	
	private String xingchengneirong;
		
	/**
	 * 发布日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date faburiqi;
		
	/**
	 * 账号
	 */
	
	private String zhanghao;
		
	/**
	 * 姓名
	 */
	
	private String xingming;
		
	/**
	 * 收藏数
	 */
	
	private Integer storeupnum;
				
	
	/**
	 * 设置：计划封面
	 */
	 
	public void setJihuafengmian(String jihuafengmian) {
		this.jihuafengmian = jihuafengmian;
	}
	
	/**
	 * 获取：计划封面
	 */
	public String getJihuafengmian() {
		return jihuafengmian;
	}
				
	
	/**
	 * 设置：出发地
	 */
	 
	public void setChufadi(String chufadi) {
		this.chufadi = chufadi;
	}
	
	/**
	 * 获取：出发地
	 */
	public String getChufadi() {
		return chufadi;
	}
				
	
	/**
	 * 设置：目的地
	 */
	 
	public void setMudedi(String mudedi) {
		this.mudedi = mudedi;
	}
	
	/**
	 * 获取：目的地
	 */
	public String getMudedi() {
		return mudedi;
	}
				
	
	/**
	 * 设置：计划天数
	 */
	 
	public void setJihuatianshu(Integer jihuatianshu) {
		this.jihuatianshu = jihuatianshu;
	}
	
	/**
	 * 获取：计划天数
	 */
	public Integer getJihuatianshu() {
		return jihuatianshu;
	}
				
	
	/**
	 * 设置：计划内容
	 */
	 
	public void setJihuaneirong(String jihuaneirong) {
		this.jihuaneirong = jihuaneirong;
	}
	
	/**
	 * 获取：计划内容
	 */
	public String getJihuaneirong() {
		return jihuaneirong;
	}
				
	
	/**
	 * 设置：行程内容
	 */
	 
	public void setXingchengneirong(String xingchengneirong) {
		this.xingchengneirong = xingchengneirong;
	}
	
	/**
	 * 获取：行程内容
	 */
	public String getXingchengneirong() {
		return xingchengneirong;
	}
				
	
	/**
	 * 设置：发布日期
	 */
	 
	public void setFaburiqi(Date faburiqi) {
		this.faburiqi = faburiqi;
	}
	
	/**
	 * 获取：发布日期
	 */
	public Date getFaburiqi() {
		return faburiqi;
	}
				
	
	/**
	 * 设置：账号
	 */
	 
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
				
	
	/**
	 * 设置：姓名
	 */
	 
	public void setXingming(String xingming) {
		this.xingming = xingming;
	}
	
	/**
	 * 获取：姓名
	 */
	public String getXingming() {
		return xingming;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
