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

import com.entity.LuxianfenleiEntity;
import com.entity.view.LuxianfenleiView;

import com.service.LuxianfenleiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 路线分类
 * 后端接口
 * @author 
 * @email 
 * @date 2030-01-05 11:30:16
 */
@RestController
@RequestMapping("/luxianfenlei")
public class LuxianfenleiController {
    @Autowired
    private LuxianfenleiService luxianfenleiService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LuxianfenleiEntity luxianfenlei,
		HttpServletRequest request){
        EntityWrapper<LuxianfenleiEntity> ew = new EntityWrapper<LuxianfenleiEntity>();

		PageUtils page = luxianfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, luxianfenlei), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LuxianfenleiEntity luxianfenlei, 
		HttpServletRequest request){
        EntityWrapper<LuxianfenleiEntity> ew = new EntityWrapper<LuxianfenleiEntity>();

		PageUtils page = luxianfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, luxianfenlei), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LuxianfenleiEntity luxianfenlei){
       	EntityWrapper<LuxianfenleiEntity> ew = new EntityWrapper<LuxianfenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( luxianfenlei, "luxianfenlei")); 
        return R.ok().put("data", luxianfenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LuxianfenleiEntity luxianfenlei){
        EntityWrapper< LuxianfenleiEntity> ew = new EntityWrapper< LuxianfenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( luxianfenlei, "luxianfenlei")); 
		LuxianfenleiView luxianfenleiView =  luxianfenleiService.selectView(ew);
		return R.ok("查询路线分类成功").put("data", luxianfenleiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LuxianfenleiEntity luxianfenlei = luxianfenleiService.selectView(new EntityWrapper<LuxianfenleiEntity>().eq("id", id));
        return R.ok().put("data", luxianfenlei);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LuxianfenleiEntity luxianfenlei = luxianfenleiService.selectView(new EntityWrapper<LuxianfenleiEntity>().eq("id", id));
        return R.ok().put("data", luxianfenlei);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LuxianfenleiEntity luxianfenlei, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(luxianfenlei);
        luxianfenleiService.insert(luxianfenlei);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LuxianfenleiEntity luxianfenlei, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(luxianfenlei);
        luxianfenleiService.insert(luxianfenlei);
        return R.ok();
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LuxianfenleiEntity luxianfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(luxianfenlei);
        luxianfenleiService.updateById(luxianfenlei);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        luxianfenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
