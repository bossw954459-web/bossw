package com.fc.test.mapper.auto;

import com.fc.test.model.auto.SysHealthMonitor;
import com.fc.test.model.auto.SysHealthMonitorExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SysHealthMonitorMapper {
    long countByExample(SysHealthMonitorExample example);

    int deleteByExample(SysHealthMonitorExample example);

    int deleteByPrimaryKey(Long id);

    int insert(SysHealthMonitor record);

    int insertSelective(SysHealthMonitor record);

    List<SysHealthMonitor> selectByExample(SysHealthMonitorExample example);

    SysHealthMonitor selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") SysHealthMonitor record, @Param("example") SysHealthMonitorExample example);

    int updateByExample(@Param("record") SysHealthMonitor record, @Param("example") SysHealthMonitorExample example);

    int updateByPrimaryKeySelective(SysHealthMonitor record);

    int updateByPrimaryKey(SysHealthMonitor record);
}