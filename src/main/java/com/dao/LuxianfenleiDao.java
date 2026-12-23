package com.dao;

import com.entity.LuxianfenleiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.LuxianfenleiVO;
import com.entity.view.LuxianfenleiView;


/**
 * 路线分类
 * 
 * @author 
 * @email 
 * @date 2030-01-05 11:30:16
 */
public interface LuxianfenleiDao extends BaseMapper<LuxianfenleiEntity> {
	
	List<LuxianfenleiVO> selectListVO(@Param("ew") Wrapper<LuxianfenleiEntity> wrapper);
	
	LuxianfenleiVO selectVO(@Param("ew") Wrapper<LuxianfenleiEntity> wrapper);
	
	List<LuxianfenleiView> selectListView(@Param("ew") Wrapper<LuxianfenleiEntity> wrapper);

	List<LuxianfenleiView> selectListView(Pagination page,@Param("ew") Wrapper<LuxianfenleiEntity> wrapper);

	
	LuxianfenleiView selectView(@Param("ew") Wrapper<LuxianfenleiEntity> wrapper);
	

}
