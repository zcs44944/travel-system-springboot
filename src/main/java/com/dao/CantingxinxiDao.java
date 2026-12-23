package com.dao;

import com.entity.CantingxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.CantingxinxiVO;
import com.entity.view.CantingxinxiView;


/**
 * 餐厅信息
 * 
 * @author 
 * @email 
 * @date 2030-01-05 11:30:17
 */
public interface CantingxinxiDao extends BaseMapper<CantingxinxiEntity> {
	
	List<CantingxinxiVO> selectListVO(@Param("ew") Wrapper<CantingxinxiEntity> wrapper);
	
	CantingxinxiVO selectVO(@Param("ew") Wrapper<CantingxinxiEntity> wrapper);
	
	List<CantingxinxiView> selectListView(@Param("ew") Wrapper<CantingxinxiEntity> wrapper);

	List<CantingxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<CantingxinxiEntity> wrapper);

	
	CantingxinxiView selectView(@Param("ew") Wrapper<CantingxinxiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<CantingxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<CantingxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<CantingxinxiEntity> wrapper);



}
