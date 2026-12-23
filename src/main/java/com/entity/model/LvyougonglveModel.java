package com.entity.model;

import com.entity.LvyougonglveEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 旅游攻略
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-01-05 11:30:17
 */
public class LvyougonglveModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 攻略封面
	 */
	
	private String gonglvefengmian;
		
	/**
	 * 攻略分类
	 */
	
	private String gonglvefenlei;
		
	/**
	 * 交通方式
	 */
	
	private String jiaotongfangshi;
		
	/**
	 * 预算
	 */
	
	private String yusuan;
		
	/**
	 * 注意事项
	 */
	
	private String zhuyishixiang;
		
	/**
	 * 攻略内容
	 */
	
	private String gonglveneirong;
		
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
	 * 设置：攻略封面
	 */
	 
	public void setGonglvefengmian(String gonglvefengmian) {
		this.gonglvefengmian = gonglvefengmian;
	}
	
	/**
	 * 获取：攻略封面
	 */
	public String getGonglvefengmian() {
		return gonglvefengmian;
	}
				
	
	/**
	 * 设置：攻略分类
	 */
	 
	public void setGonglvefenlei(String gonglvefenlei) {
		this.gonglvefenlei = gonglvefenlei;
	}
	
	/**
	 * 获取：攻略分类
	 */
	public String getGonglvefenlei() {
		return gonglvefenlei;
	}
				
	
	/**
	 * 设置：交通方式
	 */
	 
	public void setJiaotongfangshi(String jiaotongfangshi) {
		this.jiaotongfangshi = jiaotongfangshi;
	}
	
	/**
	 * 获取：交通方式
	 */
	public String getJiaotongfangshi() {
		return jiaotongfangshi;
	}
				
	
	/**
	 * 设置：预算
	 */
	 
	public void setYusuan(String yusuan) {
		this.yusuan = yusuan;
	}
	
	/**
	 * 获取：预算
	 */
	public String getYusuan() {
		return yusuan;
	}
				
	
	/**
	 * 设置：注意事项
	 */
	 
	public void setZhuyishixiang(String zhuyishixiang) {
		this.zhuyishixiang = zhuyishixiang;
	}
	
	/**
	 * 获取：注意事项
	 */
	public String getZhuyishixiang() {
		return zhuyishixiang;
	}
				
	
	/**
	 * 设置：攻略内容
	 */
	 
	public void setGonglveneirong(String gonglveneirong) {
		this.gonglveneirong = gonglveneirong;
	}
	
	/**
	 * 获取：攻略内容
	 */
	public String getGonglveneirong() {
		return gonglveneirong;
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
