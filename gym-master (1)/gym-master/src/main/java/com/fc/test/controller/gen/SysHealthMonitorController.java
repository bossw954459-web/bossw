package com.fc.test.controller.gen;

import com.fc.test.model.auto.*;
import com.fc.test.service.SysHealthMonitorService;
import com.fc.test.service.SysUserService;
import com.fc.test.shiro.util.ShiroUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import com.github.pagehelper.PageInfo;
import com.fc.test.common.base.BaseController;
import com.fc.test.common.domain.AjaxResult;
import com.fc.test.model.custom.TableSplitResult;
import com.fc.test.model.custom.Tablepar;
import com.fc.test.model.custom.TitleVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("SysHealthMonitorController")
@Api(value = "")
public class SysHealthMonitorController extends BaseController{
	
	private String prefix = "gen/sysHealthMonitor";
	@Autowired
	private SysHealthMonitorService sysHealthMonitorService;
	@Autowired
    private SysUserService userService;
	
	@GetMapping("view")
	@RequiresPermissions("gen:sysHealthMonitor:view")
    public String view(ModelMap model)
    {	
		String str="";
		setTitle(model, new TitleVo("列表", str+"管理", true,"欢迎进入"+str+"页面", true, false));
        return prefix + "/list";
    }
    @GetMapping("add")
    @RequiresPermissions("gen:sysHealthMonitor:add")
    public String add(ModelMap modelMap)
    {
        return prefix + "/add";
    }
    @GetMapping("my")
    @RequiresPermissions("gen:sysHealthMonitor:my")
    public String my(ModelMap model)
    {
        String str="我的健康监测";
        setTitle(model, new TitleVo("健康监测列表", str+"我的健康监测", true,"欢迎进入"+str+"页面", true, false));
        return prefix + "/mylist";
    }
	
	//@Log(title = "集合查询", action = "111")
	@RequestMapping(value = "list", method = {RequestMethod.GET, RequestMethod.POST})
//	@RequiresPermissions("gen:sysHealthMonitor:list")
	@ResponseBody
	public Object list(Tablepar tablepar,String searchText){
		PageInfo<SysHealthMonitor> page=sysHealthMonitorService.list(tablepar,searchText) ; 
		TableSplitResult<SysHealthMonitor> result=new TableSplitResult<SysHealthMonitor>(page.getPageNum(), page.getTotal(), page.getList()); 
		return  result;
	}
    @RequestMapping(value = "mylist", method = {RequestMethod.GET, RequestMethod.POST})
    @RequiresPermissions("gen:sysHealthMonitor:my")
    @ResponseBody
    public Object mylist(Tablepar tablepar,String searchText){
        PageInfo<SysHealthMonitor> page=sysHealthMonitorService.list2(tablepar,searchText,ShiroUtils.getUserId()) ;
        TableSplitResult<SysHealthMonitor> result=new TableSplitResult<SysHealthMonitor>(page.getPageNum(), page.getTotal(), page.getList());
        return  result;
    }
	
	/**
	 * 新增
	 */

    @PostMapping("add")
	@RequiresPermissions("gen:sysHealthMonitor:add")
	@ResponseBody
	public AjaxResult add(SysHealthMonitor sysHealthMonitor){
        sysHealthMonitor.setUserId(Long.valueOf(ShiroUtils.getUserId()));
        sysHealthMonitor.setUserName(userService.selectByPrimaryKey(ShiroUtils.getUserId()).getNickname());
        sysHealthMonitor.setCreateDate(new Date());
        // 生成健康分析结果和建议
        sysHealthMonitor = sysHealthMonitorService.generateAnalysis(sysHealthMonitor);
        int b=sysHealthMonitorService.insertSelective(sysHealthMonitor);
		if(b>0){
			return success();
		}else{
			return error();
		}
	}
	
	/**
	 * 删除用户
	 * @param ids
	 * @return
	 */
	//@Log(title = "删除", action = "111")
	@PostMapping("remove")
	@RequiresPermissions("gen:sysHealthMonitor:remove")
	@ResponseBody
	public AjaxResult remove(String ids){
		int b=sysHealthMonitorService.deleteByPrimaryKey(ids);
		if(b>0){
			return success();
		}else{
			return error();
		}
	}

	/**
	 * 检查用户
	 * @param
	 * @return
	 */
	@PostMapping("checkNameUnique")
	@ResponseBody
	public int checkNameUnique(SysHealthMonitor sysHealthMonitor){
		return 0;
	}
	
	
	/**
	 * 修改跳转
	 * @param id
	 * @param mmap
	 * @return
	 */
	@GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") String id, ModelMap mmap)
    {
        mmap.put("SysHealthMonitor", sysHealthMonitorService.selectByPrimaryKey(id));

        return prefix + "/edit";
    }
	
	/**
     * 修改保存
     */
    //@Log(title = "修改", action = "111")
    @RequiresPermissions("gen:sysHealthMonitor:edit")
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(SysHealthMonitor record)
    {
        record.setUserId(Long.valueOf(ShiroUtils.getUserId()));
        record.setUserName(userService.selectByPrimaryKey(ShiroUtils.getUserId()).getNickname());
        record.setCreateDate(new Date());
        // 重新生成健康分析结果和建议
        record = sysHealthMonitorService.generateAnalysis(record);
        return toAjax(sysHealthMonitorService.updateByPrimaryKeySelective(record));
    }
    
    /**
    	 * 根据主键查询
    	 * 
    	 * @param id
    	 * @param
    	 * @return
    	 */
    	@PostMapping("/get/{id}")
    	@ApiOperation(value = "根据id查询唯一", notes = "根据id查询唯一")
    	public SysHealthMonitor edit(@PathVariable("id") String id) {
    		return sysHealthMonitorService.selectByPrimaryKey(id);
    	}
    
    /**
     * 查看详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") String id, ModelMap mmap)
    {
        mmap.put("SysHealthMonitor", sysHealthMonitorService.selectByPrimaryKey(id));
        return prefix + "/detail";
    }


}