package com.entity.view;

import com.entity.GonglvefenleiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 攻略分类
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-01-05 11:30:16
 */
@TableName("gonglvefenlei")
public class GonglvefenleiView  extends GonglvefenleiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GonglvefenleiView(){
	}
 
 	public GonglvefenleiView(GonglvefenleiEntity gonglvefenleiEntity){
 	try {
			BeanUtils.copyProperties(this, gonglvefenleiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
