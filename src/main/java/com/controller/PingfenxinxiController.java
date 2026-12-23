package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.PingfenxinxiEntity;
import com.entity.view.PingfenxinxiView;

import com.service.PingfenxinxiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 评分信息
 * 后端接口
 * @author 
 * @email 
 * @date 2030-01-05 11:30:18
 */
@RestController
@RequestMapping("/pingfenxinxi")
public class PingfenxinxiController {
    @Autowired
    private PingfenxinxiService pingfenxinxiService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PingfenxinxiEntity pingfenxinxi,
                @RequestParam(required = false) Double fenshustart,
                @RequestParam(required = false) Double fenshuend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			pingfenxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<PingfenxinxiEntity> ew = new EntityWrapper<PingfenxinxiEntity>();
                if(fenshustart!=null) ew.ge("fenshu", fenshustart);
                if(fenshuend!=null) ew.le("fenshu", fenshuend);

		PageUtils page = pingfenxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pingfenxinxi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PingfenxinxiEntity pingfenxinxi, 
                @RequestParam(required = false) Double fenshustart,
                @RequestParam(required = false) Double fenshuend,
		HttpServletRequest request){
        EntityWrapper<PingfenxinxiEntity> ew = new EntityWrapper<PingfenxinxiEntity>();
                if(fenshustart!=null) ew.ge("fenshu", fenshustart);
                if(fenshuend!=null) ew.le("fenshu", fenshuend);

		PageUtils page = pingfenxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pingfenxinxi), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( PingfenxinxiEntity pingfenxinxi){
       	EntityWrapper<PingfenxinxiEntity> ew = new EntityWrapper<PingfenxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( pingfenxinxi, "pingfenxinxi")); 
        return R.ok().put("data", pingfenxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PingfenxinxiEntity pingfenxinxi){
        EntityWrapper< PingfenxinxiEntity> ew = new EntityWrapper< PingfenxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( pingfenxinxi, "pingfenxinxi")); 
		PingfenxinxiView pingfenxinxiView =  pingfenxinxiService.selectView(ew);
		return R.ok("查询评分信息成功").put("data", pingfenxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PingfenxinxiEntity pingfenxinxi = pingfenxinxiService.selectView(new EntityWrapper<PingfenxinxiEntity>().eq("id", id));
        return R.ok().put("data", pingfenxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PingfenxinxiEntity pingfenxinxi = pingfenxinxiService.selectView(new EntityWrapper<PingfenxinxiEntity>().eq("id", id));
        return R.ok().put("data", pingfenxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody PingfenxinxiEntity pingfenxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(pingfenxinxi);
        pingfenxinxiService.insert(pingfenxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody PingfenxinxiEntity pingfenxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(pingfenxinxi);
        pingfenxinxiService.insert(pingfenxinxi);
        return R.ok();
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody PingfenxinxiEntity pingfenxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(pingfenxinxi);
        pingfenxinxiService.updateById(pingfenxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        pingfenxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	







    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,PingfenxinxiEntity pingfenxinxi, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            pingfenxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
        }
        EntityWrapper<PingfenxinxiEntity> ew = new EntityWrapper<PingfenxinxiEntity>();
        int count = pingfenxinxiService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pingfenxinxi), params), params));
        return R.ok().put("data", count);
    }



}
