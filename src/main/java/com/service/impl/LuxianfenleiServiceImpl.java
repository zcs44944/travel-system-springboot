package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.LuxianfenleiDao;
import com.entity.LuxianfenleiEntity;
import com.service.LuxianfenleiService;
import com.entity.vo.LuxianfenleiVO;
import com.entity.view.LuxianfenleiView;

@Service("luxianfenleiService")
public class LuxianfenleiServiceImpl extends ServiceImpl<LuxianfenleiDao, LuxianfenleiEntity> implements LuxianfenleiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LuxianfenleiEntity> page = this.selectPage(
                new Query<LuxianfenleiEntity>(params).getPage(),
                new EntityWrapper<LuxianfenleiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<LuxianfenleiEntity> wrapper) {
		  Page<LuxianfenleiView> page =new Query<LuxianfenleiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<LuxianfenleiVO> selectListVO(Wrapper<LuxianfenleiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LuxianfenleiVO selectVO(Wrapper<LuxianfenleiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LuxianfenleiView> selectListView(Wrapper<LuxianfenleiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LuxianfenleiView selectView(Wrapper<LuxianfenleiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
