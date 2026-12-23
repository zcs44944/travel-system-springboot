package com.entity.view;

import com.entity.LvyoujihuaEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 旅游计划
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-01-05 11:30:17
 */
@TableName("lvyoujihua")
public class LvyoujihuaView  extends LvyoujihuaEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public LvyoujihuaView(){
	}
 
 	public LvyoujihuaView(LvyoujihuaEntity lvyoujihuaEntity){
 	try {
			BeanUtils.copyProperties(this, lvyoujihuaEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
