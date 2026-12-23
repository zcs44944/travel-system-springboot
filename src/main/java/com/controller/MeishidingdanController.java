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

import com.entity.MeishidingdanEntity;
import com.entity.view.MeishidingdanView;

import com.service.MeishidingdanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 美食订单
 * 后端接口
 * @author 
 * @email 
 * @date 2030-01-05 11:30:18
 */
@RestController
@RequestMapping("/meishidingdan")
public class MeishidingdanController {
    @Autowired
    private MeishidingdanService meishidingdanService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,MeishidingdanEntity meishidingdan,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			meishidingdan.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<MeishidingdanEntity> ew = new EntityWrapper<MeishidingdanEntity>();

		PageUtils page = meishidingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, meishidingdan), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,MeishidingdanEntity meishidingdan, 
		HttpServletRequest request){
        EntityWrapper<MeishidingdanEntity> ew = new EntityWrapper<MeishidingdanEntity>();

		PageUtils page = meishidingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, meishidingdan), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( MeishidingdanEntity meishidingdan){
       	EntityWrapper<MeishidingdanEntity> ew = new EntityWrapper<MeishidingdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( meishidingdan, "meishidingdan")); 
        return R.ok().put("data", meishidingdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(MeishidingdanEntity meishidingdan){
        EntityWrapper< MeishidingdanEntity> ew = new EntityWrapper< MeishidingdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( meishidingdan, "meishidingdan")); 
		MeishidingdanView meishidingdanView =  meishidingdanService.selectView(ew);
		return R.ok("查询美食订单成功").put("data", meishidingdanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        MeishidingdanEntity meishidingdan = meishidingdanService.selectView(new EntityWrapper<MeishidingdanEntity>().eq("id", id));
        return R.ok().put("data", meishidingdan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        MeishidingdanEntity meishidingdan = meishidingdanService.selectView(new EntityWrapper<MeishidingdanEntity>().eq("id", id));
        return R.ok().put("data", meishidingdan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MeishidingdanEntity meishidingdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(meishidingdan);
        meishidingdanService.insert(meishidingdan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody MeishidingdanEntity meishidingdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(meishidingdan);
        meishidingdanService.insert(meishidingdan);
        return R.ok();
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody MeishidingdanEntity meishidingdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(meishidingdan);
        meishidingdanService.updateById(meishidingdan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        meishidingdanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
