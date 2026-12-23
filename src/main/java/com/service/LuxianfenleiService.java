package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.LuxianfenleiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.LuxianfenleiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.LuxianfenleiView;


/**
 * 路线分类
 *
 * @author 
 * @email 
 * @date 2030-01-05 11:30:16
 */
public interface LuxianfenleiService extends IService<LuxianfenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LuxianfenleiVO> selectListVO(Wrapper<LuxianfenleiEntity> wrapper);
   	
   	LuxianfenleiVO selectVO(@Param("ew") Wrapper<LuxianfenleiEntity> wrapper);
   	
   	List<LuxianfenleiView> selectListView(Wrapper<LuxianfenleiEntity> wrapper);
   	
   	LuxianfenleiView selectView(@Param("ew") Wrapper<LuxianfenleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LuxianfenleiEntity> wrapper);

   	

}

