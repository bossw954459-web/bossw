package com.fc.test.service;

import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

import com.fc.test.shiro.util.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.fc.test.common.base.BaseService;
import com.fc.test.common.support.Convert;
import com.fc.test.mapper.auto.SysHealthMonitorMapper;
import com.fc.test.model.auto.SysHealthMonitor;
import com.fc.test.model.auto.SysHealthMonitorExample;
import com.fc.test.model.custom.Tablepar;
import com.fc.test.util.SnowflakeIdWorker;

/**
 *  SysHealthMonitorService
 * @Title: SysHealthMonitorService.java 
 * @Package com.fc.test.service 
 * @author fuce_自动生成
 * @email 115889198@qq.com
 * @date 2020-02-26 20:17:02  
 **/
@Service
public class SysHealthMonitorService implements BaseService<SysHealthMonitor, SysHealthMonitorExample>{
	@Autowired
	private SysHealthMonitorMapper sysHealthMonitorMapper;
       	     	     	     	     	     	     	     	     	     	     	     	     	     	     	     	     	     	     	     	     	     	     	     	
	/**
	 * 分页查询
	 * @param pageNum
	 * @param pageSize
	 * @return
	 */
	 public PageInfo<SysHealthMonitor> list(Tablepar tablepar,String name){
	        SysHealthMonitorExample testExample=new SysHealthMonitorExample();
	        testExample.setOrderByClause("id ASC");
	        if(name!=null&&!"".equals(name)){
	        	testExample.createCriteria().andUserNameLike("%"+name+"%");
	        }

	        PageHelper.startPage(tablepar.getPageNum(), tablepar.getPageSize());
	        List<SysHealthMonitor> list= sysHealthMonitorMapper.selectByExample(testExample);
	        PageInfo<SysHealthMonitor> pageInfo = new PageInfo<SysHealthMonitor>(list);
	        return  pageInfo;
	 }
    public PageInfo<SysHealthMonitor> list2(Tablepar tablepar,String name,String id){
        SysHealthMonitorExample testExample=new SysHealthMonitorExample();
        testExample.setOrderByClause("id ASC");
        SysHealthMonitorExample.Criteria criteria = testExample.createCriteria();
        if(name!=null&&!"".equals(name)){
            criteria.andUserNameLike("%"+name+"%");
        }
        criteria.andUserIdEqualTo(Long.valueOf(id));

        PageHelper.startPage(tablepar.getPageNum(), tablepar.getPageSize());
        List<SysHealthMonitor> list= sysHealthMonitorMapper.selectByExample(testExample);
        PageInfo<SysHealthMonitor> pageInfo = new PageInfo<SysHealthMonitor>(list);
        return  pageInfo;
    }

	@Override
	public int deleteByPrimaryKey(String ids) {
			
			Long[] integers = Convert.toLongArray(",", ids);
			List<Long> stringB = Arrays.asList(integers);
			SysHealthMonitorExample example=new SysHealthMonitorExample();
			example.createCriteria().andIdIn(stringB);
			return sysHealthMonitorMapper.deleteByExample(example);
		
			
	}
	
	
	@Override
	public SysHealthMonitor selectByPrimaryKey(String id) {
			
			Long id1 = Long.valueOf(id);
			return sysHealthMonitorMapper.selectByPrimaryKey(id1);
			
			
	}

	
	@Override
	public int updateByPrimaryKeySelective(SysHealthMonitor record) {
		return sysHealthMonitorMapper.updateByPrimaryKeySelective(record);
	}
	
	
	/**
	 * 添加
	 */
	@Override
	public int insertSelective(SysHealthMonitor record) {
			
		record.setId(null);
		
			
		return sysHealthMonitorMapper.insertSelective(record);
	}
	
	
	@Override
	public int updateByExampleSelective(SysHealthMonitor record, SysHealthMonitorExample example) {
		
		return sysHealthMonitorMapper.updateByExampleSelective(record, example);
	}

	
	@Override
	public int updateByExample(SysHealthMonitor record, SysHealthMonitorExample example) {
		
		return sysHealthMonitorMapper.updateByExample(record, example);
	}

	@Override
	public List<SysHealthMonitor> selectByExample(SysHealthMonitorExample example) {
		
		return sysHealthMonitorMapper.selectByExample(example);
	}

	
	@Override
	public long countByExample(SysHealthMonitorExample example) {
		
		return sysHealthMonitorMapper.countByExample(example);
	}

	
	@Override
	public int deleteByExample(SysHealthMonitorExample example) {
		
		return sysHealthMonitorMapper.deleteByExample(example);
	}

	/**
	 * 多维度健康综合分析
	 * 评估维度：BMI、体脂率、肌肉率、心率、血压、血糖、运动负荷
	 * 每个维度独立评分(0-100)，加权汇总得出综合健康评分
	 */
	public SysHealthMonitor generateAnalysis(SysHealthMonitor h) {
		StringBuilder analysis = new StringBuilder();
		StringBuilder suggestions = new StringBuilder();

		// ── 1. BMI ──────────────────────────────────────────────
		double heightM = h.getHeight() / 100.0;
		double bmi = h.getWeight() / (heightM * heightM);
		int bmiScore;
		String bmiLevel;
		if (bmi < 18.5) {
			bmiScore = 60; bmiLevel = "偏轻";
		} else if (bmi < 24.0) {
			bmiScore = 100; bmiLevel = "正常";
		} else if (bmi < 28.0) {
			bmiScore = 70; bmiLevel = "超重";
		} else if (bmi < 32.0) {
			bmiScore = 50; bmiLevel = "轻度肥胖";
		} else {
			bmiScore = 30; bmiLevel = "重度肥胖";
		}
		analysis.append(String.format("【体重评估】BMI %.1f（%s）", bmi, bmiLevel));
		// 理想体重范围
		double idealMin = 18.5 * heightM * heightM;
		double idealMax = 23.9 * heightM * heightM;
		analysis.append(String.format("，理想体重区间 %.1f～%.1f kg\n", idealMin, idealMax));

		// ── 2. 体脂率 ────────────────────────────────────────────
		int fatScore = 80;
		if (h.getBodyFatRate() != null) {
			double fat = h.getBodyFatRate();
			// 参考标准（男性）：健康 10-20%，女性 18-28%，此处使用通用区间
			if (fat < 8) {
				fatScore = 55;
				analysis.append(String.format("【体脂率】%.1f%%（过低，可能影响激素分泌和免疫功能）\n", fat));
			} else if (fat <= 22) {
				fatScore = 100;
				analysis.append(String.format("【体脂率】%.1f%%（正常范围）\n", fat));
			} else if (fat <= 28) {
				fatScore = 70;
				analysis.append(String.format("【体脂率】%.1f%%（偏高，建议加强有氧训练）\n", fat));
			} else {
				fatScore = 45;
				analysis.append(String.format("【体脂率】%.1f%%（过高，存在代谢综合征风险）\n", fat));
			}
		}

		// ── 3. 肌肉率 ────────────────────────────────────────────
		int muscleScore = 80;
		if (h.getMuscleRate() != null) {
			double muscle = h.getMuscleRate();
			if (muscle < 30) {
				muscleScore = 55;
				analysis.append(String.format("【肌肉率】%.1f%%（偏低，建议增加抗阻训练）\n", muscle));
			} else if (muscle <= 45) {
				muscleScore = 100;
				analysis.append(String.format("【肌肉率】%.1f%%（良好）\n", muscle));
			} else {
				muscleScore = 90;
				analysis.append(String.format("【肌肉率】%.1f%%（优秀）\n", muscle));
			}
		}

		// ── 4. 心率 ──────────────────────────────────────────────
		int heartScore = 80;
		if (h.getHeartRate() != null) {
			int hr = h.getHeartRate();
			if (hr < 50) {
				heartScore = 60;
				analysis.append(String.format("【静息心率】%d 次/分（过低，建议就医排查心动过缓）\n", hr));
			} else if (hr <= 70) {
				heartScore = 100;
				analysis.append(String.format("【静息心率】%d 次/分（优秀，心肺功能良好）\n", hr));
			} else if (hr <= 100) {
				heartScore = 85;
				analysis.append(String.format("【静息心率】%d 次/分（正常）\n", hr));
			} else {
				heartScore = 50;
				analysis.append(String.format("【静息心率】%d 次/分（偏高，注意休息，排查甲亢等因素）\n", hr));
			}
		}

		// ── 5. 血压 ──────────────────────────────────────────────
		int bpScore = 80;
		if (h.getBloodPressure() != null && h.getBloodPressure().contains("/")) {
			try {
				String[] parts = h.getBloodPressure().split("/");
				int systolic  = Integer.parseInt(parts[0].trim());
				int diastolic = Integer.parseInt(parts[1].trim());
				if (systolic < 90 || diastolic < 60) {
					bpScore = 55;
					analysis.append(String.format("【血压】%s mmHg（偏低，注意防止体位性低血压）\n", h.getBloodPressure()));
				} else if (systolic <= 120 && diastolic <= 80) {
					bpScore = 100;
					analysis.append(String.format("【血压】%s mmHg（理想血压）\n", h.getBloodPressure()));
				} else if (systolic <= 139 || diastolic <= 89) {
					bpScore = 70;
					analysis.append(String.format("【血压】%s mmHg（正常偏高，需关注）\n", h.getBloodPressure()));
				} else {
					bpScore = 40;
					analysis.append(String.format("【血压】%s mmHg（高血压，建议就医）\n", h.getBloodPressure()));
				}
			} catch (Exception ignored) {}
		}

		// ── 6. 血糖 ──────────────────────────────────────────────
		int sugarScore = 80;
		if (h.getBloodSugar() != null) {
			double sugar = h.getBloodSugar();
			if (sugar < 3.9) {
				sugarScore = 50;
				analysis.append(String.format("【空腹血糖】%.1f mmol/L（低血糖，需及时补充糖分）\n", sugar));
			} else if (sugar <= 6.1) {
				sugarScore = 100;
				analysis.append(String.format("【空腹血糖】%.1f mmol/L（正常）\n", sugar));
			} else if (sugar <= 7.0) {
				sugarScore = 65;
				analysis.append(String.format("【空腹血糖】%.1f mmol/L（糖尿病前期，建议复查）\n", sugar));
			} else {
				sugarScore = 35;
				analysis.append(String.format("【空腹血糖】%.1f mmol/L（偏高，建议就医）\n", sugar));
			}
		}

		// ── 7. 运动负荷评估 ──────────────────────────────────────
		int exerciseScore = 80;
		if (h.getExerciseDuration() != null && h.getExerciseIntensity() != null) {
			int duration = h.getExerciseDuration();
			String intensity = h.getExerciseIntensity();
			// 运动负荷 = 时长 × 强度系数
			double intensityFactor = "高强度".equals(intensity) ? 3.0 : "中强度".equals(intensity) ? 2.0 : 1.0;
			double load = duration * intensityFactor;
			if (load < 30) {
				exerciseScore = 60;
				analysis.append(String.format("【运动负荷】%s×%d分钟（不足，建议增加运动量）\n", intensity, duration));
			} else if (load <= 150) {
				exerciseScore = 100;
				analysis.append(String.format("【运动负荷】%s×%d分钟（适宜，符合健康运动标准）\n", intensity, duration));
			} else if (load <= 300) {
				exerciseScore = 85;
				analysis.append(String.format("【运动负荷】%s×%d分钟（较高，注意充分恢复）\n", intensity, duration));
			} else {
				exerciseScore = 55;
				analysis.append(String.format("【运动负荷】%s×%d分钟（过高，存在过度训练风险）\n", intensity, duration));
			}
			// 卡路里合理性校验
			if (h.getCaloriesBurned() != null) {
				double expectedCal = duration * intensityFactor * 5;
				double actualCal = h.getCaloriesBurned();
				if (actualCal > expectedCal * 2) {
					analysis.append("【提示】消耗卡路里数据偏高，请确认数据准确性\n");
				}
			}
		}

		// ── 8. 综合健康评分（加权平均）────────────────────────────
		// 权重：BMI 25%、体脂 20%、肌肉 10%、心率 15%、血压 15%、血糖 10%、运动 5%
		double totalScore = bmiScore * 0.25 + fatScore * 0.20 + muscleScore * 0.10
				+ heartScore * 0.15 + bpScore * 0.15 + sugarScore * 0.10 + exerciseScore * 0.05;
		String scoreLevel;
		if (totalScore >= 90)      scoreLevel = "优秀 🏆";
		else if (totalScore >= 75) scoreLevel = "良好 ✅";
		else if (totalScore >= 60) scoreLevel = "一般 ⚠️";
		else                       scoreLevel = "需改善 ❗";
		analysis.append(String.format("\n【综合健康评分】%.1f 分 — %s\n", totalScore, scoreLevel));

		// ── 9. 个性化建议（按评分维度优先级排序）────────────────────
		int idx = 1;
		// 最低分维度优先给建议
		if (bmiScore < 70) {
			if (bmi < 18.5) {
				suggestions.append(idx++).append(". 体重偏轻：建议每日增加 300-500 kcal 热量摄入，以优质蛋白（鸡蛋、鱼肉、豆类）为主，配合力量训练增肌。\n");
			} else {
				suggestions.append(idx++).append(". 体重超标：建议每日热量缺口控制在 300-500 kcal，避免极端节食，优先减少精制碳水和含糖饮料。\n");
			}
		}
		if (fatScore < 70) {
			if (h.getBodyFatRate() != null && h.getBodyFatRate() > 22) {
				suggestions.append(idx++).append(". 体脂偏高：每周进行 3-5 次有氧运动（快走、游泳、骑行），每次 40-60 分钟，结合间歇训练提升燃脂效率。\n");
			} else {
				suggestions.append(idx++).append(". 体脂偏低：适当增加健康脂肪摄入（坚果、牛油果、橄榄油），避免过度有氧训练。\n");
			}
		}
		if (muscleScore < 70) {
			suggestions.append(idx++).append(". 肌肉量不足：每周进行 2-3 次抗阻训练（深蹲、硬拉、卧推），训练后 30 分钟内补充蛋白质（20-40g）。\n");
		}
		if (heartScore < 70) {
			if (h.getHeartRate() != null && h.getHeartRate() > 100) {
				suggestions.append(idx++).append(". 心率偏高：排查咖啡因摄入、睡眠质量、压力等因素；若持续偏高建议就医检查甲状腺功能。\n");
			} else {
				suggestions.append(idx++).append(". 心率偏低：如无运动员背景，建议就医排查心动过缓。\n");
			}
		}
		if (bpScore < 70) {
			suggestions.append(idx++).append(". 血压异常：减少钠盐摄入（每日 < 6g），增加钾的摄入（香蕉、菠菜），保持规律有氧运动，戒烟限酒。\n");
		}
		if (sugarScore < 70) {
			suggestions.append(idx++).append(". 血糖偏高：控制精制碳水摄入，增加膳食纤维（全谷物、蔬菜），餐后 30 分钟进行轻度步行有助于降低餐后血糖。\n");
		}
		if (exerciseScore < 70) {
			if (h.getExerciseDuration() != null && h.getExerciseDuration() < 30) {
				suggestions.append(idx++).append(". 运动量不足：WHO 建议成年人每周至少 150 分钟中等强度有氧运动，可从每天 20 分钟快走开始逐步增加。\n");
			} else {
				suggestions.append(idx++).append(". 运动负荷过高：注意训练后充分恢复，保证 7-9 小时睡眠，适当补充电解质，避免过度训练综合征。\n");
			}
		}
		// 通用建议
		suggestions.append(idx++).append(". 保持规律作息，每晚 22:00-23:00 入睡，保证 7-8 小时高质量睡眠。\n");
		suggestions.append(idx++).append(". 每日饮水 1500-2000 ml，运动后及时补充水分和电解质。\n");
		suggestions.append(idx).append(". 建议每 3 个月进行一次全面体检，持续追踪健康趋势变化。\n");

		h.setAnalysisResult(analysis.toString());
		h.setSuggestions(suggestions.toString());
		return h;
	}


}