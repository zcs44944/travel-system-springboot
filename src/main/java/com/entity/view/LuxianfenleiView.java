package com.entity.view;

import com.entity.LuxianfenleiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 路线分类
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-01-05 11:30:16
 */
@TableName("luxianfenlei")
public class LuxianfenleiView  extends LuxianfenleiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public LuxianfenleiView(){
	}
 
 	public LuxianfenleiView(LuxianfenleiEntity luxianfenleiEntity){
 	try {
			BeanUtils.copyProperties(this, luxianfenleiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
