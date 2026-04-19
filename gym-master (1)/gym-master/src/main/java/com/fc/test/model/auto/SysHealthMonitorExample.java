package com.fc.test.model.auto;

import java.util.ArrayList;
import java.util.List;

public class SysHealthMonitorExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public SysHealthMonitorExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andIdIsNull() {
            addCriterion("id is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("id is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(Long value) {
            addCriterion("id =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Long value) {
            addCriterion("id <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Long value) {
            addCriterion("id >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Long value) {
            addCriterion("id >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Long value) {
            addCriterion("id <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Long value) {
            addCriterion("id <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Long> values) {
            addCriterion("id in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Long> values) {
            addCriterion("id not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Long value1, Long value2) {
            addCriterion("id between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Long value1, Long value2) {
            addCriterion("id not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andUserIdIsNull() {
            addCriterion("user_id is null");
            return (Criteria) this;
        }

        public Criteria andUserIdIsNotNull() {
            addCriterion("user_id is not null");
            return (Criteria) this;
        }

        public Criteria andUserIdEqualTo(Long value) {
            addCriterion("user_id =", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdNotEqualTo(Long value) {
            addCriterion("user_id <>", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdGreaterThan(Long value) {
            addCriterion("user_id >", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdGreaterThanOrEqualTo(Long value) {
            addCriterion("user_id >=", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdLessThan(Long value) {
            addCriterion("user_id <", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdLessThanOrEqualTo(Long value) {
            addCriterion("user_id <=", value, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdIn(List<Long> values) {
            addCriterion("user_id in", values, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdNotIn(List<Long> values) {
            addCriterion("user_id not in", values, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdBetween(Long value1, Long value2) {
            addCriterion("user_id between", value1, value2, "userId");
            return (Criteria) this;
        }

        public Criteria andUserIdNotBetween(Long value1, Long value2) {
            addCriterion("user_id not between", value1, value2, "userId");
            return (Criteria) this;
        }

        public Criteria andUserNameIsNull() {
            addCriterion("user_name is null");
            return (Criteria) this;
        }

        public Criteria andUserNameIsNotNull() {
            addCriterion("user_name is not null");
            return (Criteria) this;
        }

        public Criteria andUserNameEqualTo(String value) {
            addCriterion("user_name =", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameNotEqualTo(String value) {
            addCriterion("user_name <>", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameGreaterThan(String value) {
            addCriterion("user_name >", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameGreaterThanOrEqualTo(String value) {
            addCriterion("user_name >=", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameLessThan(String value) {
            addCriterion("user_name <", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameLessThanOrEqualTo(String value) {
            addCriterion("user_name <=", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameLike(String value) {
            addCriterion("user_name like", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameNotLike(String value) {
            addCriterion("user_name not like", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameIn(List<String> values) {
            addCriterion("user_name in", values, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameNotIn(List<String> values) {
            addCriterion("user_name not in", values, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameBetween(String value1, String value2) {
            addCriterion("user_name between", value1, value2, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameNotBetween(String value1, String value2) {
            addCriterion("user_name not between", value1, value2, "userName");
            return (Criteria) this;
        }

        public Criteria andHeightIsNull() {
            addCriterion("height is null");
            return (Criteria) this;
        }

        public Criteria andHeightIsNotNull() {
            addCriterion("height is not null");
            return (Criteria) this;
        }

        public Criteria andHeightEqualTo(Double value) {
            addCriterion("height =", value, "height");
            return (Criteria) this;
        }

        public Criteria andHeightNotEqualTo(Double value) {
            addCriterion("height <>", value, "height");
            return (Criteria) this;
        }

        public Criteria andHeightGreaterThan(Double value) {
            addCriterion("height >", value, "height");
            return (Criteria) this;
        }

        public Criteria andHeightGreaterThanOrEqualTo(Double value) {
            addCriterion("height >=", value, "height");
            return (Criteria) this;
        }

        public Criteria andHeightLessThan(Double value) {
            addCriterion("height <", value, "height");
            return (Criteria) this;
        }

        public Criteria andHeightLessThanOrEqualTo(Double value) {
            addCriterion("height <=", value, "height");
            return (Criteria) this;
        }

        public Criteria andHeightIn(List<Double> values) {
            addCriterion("height in", values, "height");
            return (Criteria) this;
        }

        public Criteria andHeightNotIn(List<Double> values) {
            addCriterion("height not in", values, "height");
            return (Criteria) this;
        }

        public Criteria andHeightBetween(Double value1, Double value2) {
            addCriterion("height between", value1, value2, "height");
            return (Criteria) this;
        }

        public Criteria andHeightNotBetween(Double value1, Double value2) {
            addCriterion("height not between", value1, value2, "height");
            return (Criteria) this;
        }

        public Criteria andWeightIsNull() {
            addCriterion("weight is null");
            return (Criteria) this;
        }

        public Criteria andWeightIsNotNull() {
            addCriterion("weight is not null");
            return (Criteria) this;
        }

        public Criteria andWeightEqualTo(Double value) {
            addCriterion("weight =", value, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightNotEqualTo(Double value) {
            addCriterion("weight <>", value, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightGreaterThan(Double value) {
            addCriterion("weight >", value, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightGreaterThanOrEqualTo(Double value) {
            addCriterion("weight >=", value, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightLessThan(Double value) {
            addCriterion("weight <", value, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightLessThanOrEqualTo(Double value) {
            addCriterion("weight <=", value, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightIn(List<Double> values) {
            addCriterion("weight in", values, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightNotIn(List<Double> values) {
            addCriterion("weight not in", values, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightBetween(Double value1, Double value2) {
            addCriterion("weight between", value1, value2, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightNotBetween(Double value1, Double value2) {
            addCriterion("weight not between", value1, value2, "weight");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateIsNull() {
            addCriterion("body_fat_rate is null");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateIsNotNull() {
            addCriterion("body_fat_rate is not null");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateEqualTo(Double value) {
            addCriterion("body_fat_rate =", value, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateNotEqualTo(Double value) {
            addCriterion("body_fat_rate <>", value, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateGreaterThan(Double value) {
            addCriterion("body_fat_rate >", value, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateGreaterThanOrEqualTo(Double value) {
            addCriterion("body_fat_rate >=", value, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateLessThan(Double value) {
            addCriterion("body_fat_rate <", value, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateLessThanOrEqualTo(Double value) {
            addCriterion("body_fat_rate <=", value, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateIn(List<Double> values) {
            addCriterion("body_fat_rate in", values, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateNotIn(List<Double> values) {
            addCriterion("body_fat_rate not in", values, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateBetween(Double value1, Double value2) {
            addCriterion("body_fat_rate between", value1, value2, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andBodyFatRateNotBetween(Double value1, Double value2) {
            addCriterion("body_fat_rate not between", value1, value2, "bodyFatRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateIsNull() {
            addCriterion("muscle_rate is null");
            return (Criteria) this;
        }

        public Criteria andMuscleRateIsNotNull() {
            addCriterion("muscle_rate is not null");
            return (Criteria) this;
        }

        public Criteria andMuscleRateEqualTo(Double value) {
            addCriterion("muscle_rate =", value, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateNotEqualTo(Double value) {
            addCriterion("muscle_rate <>", value, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateGreaterThan(Double value) {
            addCriterion("muscle_rate >", value, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateGreaterThanOrEqualTo(Double value) {
            addCriterion("muscle_rate >=", value, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateLessThan(Double value) {
            addCriterion("muscle_rate <", value, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateLessThanOrEqualTo(Double value) {
            addCriterion("muscle_rate <=", value, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateIn(List<Double> values) {
            addCriterion("muscle_rate in", values, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateNotIn(List<Double> values) {
            addCriterion("muscle_rate not in", values, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateBetween(Double value1, Double value2) {
            addCriterion("muscle_rate between", value1, value2, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andMuscleRateNotBetween(Double value1, Double value2) {
            addCriterion("muscle_rate not between", value1, value2, "muscleRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateIsNull() {
            addCriterion("heart_rate is null");
            return (Criteria) this;
        }

        public Criteria andHeartRateIsNotNull() {
            addCriterion("heart_rate is not null");
            return (Criteria) this;
        }

        public Criteria andHeartRateEqualTo(Integer value) {
            addCriterion("heart_rate =", value, "heartRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateNotEqualTo(Integer value) {
            addCriterion("heart_rate <>", value, "heartRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateGreaterThan(Integer value) {
            addCriterion("heart_rate >", value, "heartRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateGreaterThanOrEqualTo(Integer value) {
            addCriterion("heart_rate >=", value, "heartRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateLessThan(Integer value) {
            addCriterion("heart_rate <", value, "heartRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateLessThanOrEqualTo(Integer value) {
            addCriterion("heart_rate <=", value, "heartRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateIn(List<Integer> values) {
            addCriterion("heart_rate in", values, "heartRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateNotIn(List<Integer> values) {
            addCriterion("heart_rate not in", values, "heartRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateBetween(Integer value1, Integer value2) {
            addCriterion("heart_rate between", value1, value2, "heartRate");
            return (Criteria) this;
        }

        public Criteria andHeartRateNotBetween(Integer value1, Integer value2) {
            addCriterion("heart_rate not between", value1, value2, "heartRate");
            return (Criteria) this;
        }

        public Criteria andBloodPressureIsNull() {
            addCriterion("blood_pressure is null");
            return (Criteria) this;
        }

        public Criteria andBloodPressureIsNotNull() {
            addCriterion("blood_pressure is not null");
            return (Criteria) this;
        }

        public Criteria andBloodPressureEqualTo(String value) {
            addCriterion("blood_pressure =", value, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureNotEqualTo(String value) {
            addCriterion("blood_pressure <>", value, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureGreaterThan(String value) {
            addCriterion("blood_pressure >", value, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureGreaterThanOrEqualTo(String value) {
            addCriterion("blood_pressure >=", value, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureLessThan(String value) {
            addCriterion("blood_pressure <", value, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureLessThanOrEqualTo(String value) {
            addCriterion("blood_pressure <=", value, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureLike(String value) {
            addCriterion("blood_pressure like", value, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureNotLike(String value) {
            addCriterion("blood_pressure not like", value, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureIn(List<String> values) {
            addCriterion("blood_pressure in", values, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureNotIn(List<String> values) {
            addCriterion("blood_pressure not in", values, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureBetween(String value1, String value2) {
            addCriterion("blood_pressure between", value1, value2, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodPressureNotBetween(String value1, String value2) {
            addCriterion("blood_pressure not between", value1, value2, "bloodPressure");
            return (Criteria) this;
        }

        public Criteria andBloodSugarIsNull() {
            addCriterion("blood_sugar is null");
            return (Criteria) this;
        }

        public Criteria andBloodSugarIsNotNull() {
            addCriterion("blood_sugar is not null");
            return (Criteria) this;
        }

        public Criteria andBloodSugarEqualTo(Double value) {
            addCriterion("blood_sugar =", value, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andBloodSugarNotEqualTo(Double value) {
            addCriterion("blood_sugar <>", value, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andBloodSugarGreaterThan(Double value) {
            addCriterion("blood_sugar >", value, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andBloodSugarGreaterThanOrEqualTo(Double value) {
            addCriterion("blood_sugar >=", value, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andBloodSugarLessThan(Double value) {
            addCriterion("blood_sugar <", value, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andBloodSugarLessThanOrEqualTo(Double value) {
            addCriterion("blood_sugar <=", value, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andBloodSugarIn(List<Double> values) {
            addCriterion("blood_sugar in", values, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andBloodSugarNotIn(List<Double> values) {
            addCriterion("blood_sugar not in", values, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andBloodSugarBetween(Double value1, Double value2) {
            addCriterion("blood_sugar between", value1, value2, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andBloodSugarNotBetween(Double value1, Double value2) {
            addCriterion("blood_sugar not between", value1, value2, "bloodSugar");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeIsNull() {
            addCriterion("exercise_type is null");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeIsNotNull() {
            addCriterion("exercise_type is not null");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeEqualTo(String value) {
            addCriterion("exercise_type =", value, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeNotEqualTo(String value) {
            addCriterion("exercise_type <>", value, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeGreaterThan(String value) {
            addCriterion("exercise_type >", value, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeGreaterThanOrEqualTo(String value) {
            addCriterion("exercise_type >=", value, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeLessThan(String value) {
            addCriterion("exercise_type <", value, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeLessThanOrEqualTo(String value) {
            addCriterion("exercise_type <=", value, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeLike(String value) {
            addCriterion("exercise_type like", value, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeNotLike(String value) {
            addCriterion("exercise_type not like", value, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeIn(List<String> values) {
            addCriterion("exercise_type in", values, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeNotIn(List<String> values) {
            addCriterion("exercise_type not in", values, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeBetween(String value1, String value2) {
            addCriterion("exercise_type between", value1, value2, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseTypeNotBetween(String value1, String value2) {
            addCriterion("exercise_type not between", value1, value2, "exerciseType");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationIsNull() {
            addCriterion("exercise_duration is null");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationIsNotNull() {
            addCriterion("exercise_duration is not null");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationEqualTo(Integer value) {
            addCriterion("exercise_duration =", value, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationNotEqualTo(Integer value) {
            addCriterion("exercise_duration <>", value, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationGreaterThan(Integer value) {
            addCriterion("exercise_duration >", value, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationGreaterThanOrEqualTo(Integer value) {
            addCriterion("exercise_duration >=", value, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationLessThan(Integer value) {
            addCriterion("exercise_duration <", value, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationLessThanOrEqualTo(Integer value) {
            addCriterion("exercise_duration <=", value, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationIn(List<Integer> values) {
            addCriterion("exercise_duration in", values, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationNotIn(List<Integer> values) {
            addCriterion("exercise_duration not in", values, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationBetween(Integer value1, Integer value2) {
            addCriterion("exercise_duration between", value1, value2, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseDurationNotBetween(Integer value1, Integer value2) {
            addCriterion("exercise_duration not between", value1, value2, "exerciseDuration");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityIsNull() {
            addCriterion("exercise_intensity is null");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityIsNotNull() {
            addCriterion("exercise_intensity is not null");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityEqualTo(String value) {
            addCriterion("exercise_intensity =", value, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityNotEqualTo(String value) {
            addCriterion("exercise_intensity <>", value, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityGreaterThan(String value) {
            addCriterion("exercise_intensity >", value, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityGreaterThanOrEqualTo(String value) {
            addCriterion("exercise_intensity >=", value, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityLessThan(String value) {
            addCriterion("exercise_intensity <", value, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityLessThanOrEqualTo(String value) {
            addCriterion("exercise_intensity <=", value, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityLike(String value) {
            addCriterion("exercise_intensity like", value, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityNotLike(String value) {
            addCriterion("exercise_intensity not like", value, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityIn(List<String> values) {
            addCriterion("exercise_intensity in", values, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityNotIn(List<String> values) {
            addCriterion("exercise_intensity not in", values, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityBetween(String value1, String value2) {
            addCriterion("exercise_intensity between", value1, value2, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andExerciseIntensityNotBetween(String value1, String value2) {
            addCriterion("exercise_intensity not between", value1, value2, "exerciseIntensity");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedIsNull() {
            addCriterion("calories_burned is null");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedIsNotNull() {
            addCriterion("calories_burned is not null");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedEqualTo(Double value) {
            addCriterion("calories_burned =", value, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedNotEqualTo(Double value) {
            addCriterion("calories_burned <>", value, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedGreaterThan(Double value) {
            addCriterion("calories_burned >", value, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedGreaterThanOrEqualTo(Double value) {
            addCriterion("calories_burned >=", value, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedLessThan(Double value) {
            addCriterion("calories_burned <", value, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedLessThanOrEqualTo(Double value) {
            addCriterion("calories_burned <=", value, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedIn(List<Double> values) {
            addCriterion("calories_burned in", values, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedNotIn(List<Double> values) {
            addCriterion("calories_burned not in", values, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedBetween(Double value1, Double value2) {
            addCriterion("calories_burned between", value1, value2, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andCaloriesBurnedNotBetween(Double value1, Double value2) {
            addCriterion("calories_burned not between", value1, value2, "caloriesBurned");
            return (Criteria) this;
        }

        public Criteria andFeelingsIsNull() {
            addCriterion("feelings is null");
            return (Criteria) this;
        }

        public Criteria andFeelingsIsNotNull() {
            addCriterion("feelings is not null");
            return (Criteria) this;
        }

        public Criteria andFeelingsEqualTo(String value) {
            addCriterion("feelings =", value, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsNotEqualTo(String value) {
            addCriterion("feelings <>", value, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsGreaterThan(String value) {
            addCriterion("feelings >", value, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsGreaterThanOrEqualTo(String value) {
            addCriterion("feelings >=", value, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsLessThan(String value) {
            addCriterion("feelings <", value, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsLessThanOrEqualTo(String value) {
            addCriterion("feelings <=", value, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsLike(String value) {
            addCriterion("feelings like", value, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsNotLike(String value) {
            addCriterion("feelings not like", value, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsIn(List<String> values) {
            addCriterion("feelings in", values, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsNotIn(List<String> values) {
            addCriterion("feelings not in", values, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsBetween(String value1, String value2) {
            addCriterion("feelings between", value1, value2, "feelings");
            return (Criteria) this;
        }

        public Criteria andFeelingsNotBetween(String value1, String value2) {
            addCriterion("feelings not between", value1, value2, "feelings");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultIsNull() {
            addCriterion("analysis_result is null");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultIsNotNull() {
            addCriterion("analysis_result is not null");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultEqualTo(String value) {
            addCriterion("analysis_result =", value, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultNotEqualTo(String value) {
            addCriterion("analysis_result <>", value, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultGreaterThan(String value) {
            addCriterion("analysis_result >", value, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultGreaterThanOrEqualTo(String value) {
            addCriterion("analysis_result >=", value, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultLessThan(String value) {
            addCriterion("analysis_result <", value, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultLessThanOrEqualTo(String value) {
            addCriterion("analysis_result <=", value, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultLike(String value) {
            addCriterion("analysis_result like", value, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultNotLike(String value) {
            addCriterion("analysis_result not like", value, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultIn(List<String> values) {
            addCriterion("analysis_result in", values, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultNotIn(List<String> values) {
            addCriterion("analysis_result not in", values, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultBetween(String value1, String value2) {
            addCriterion("analysis_result between", value1, value2, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andAnalysisResultNotBetween(String value1, String value2) {
            addCriterion("analysis_result not between", value1, value2, "analysisResult");
            return (Criteria) this;
        }

        public Criteria andSuggestionsIsNull() {
            addCriterion("suggestions is null");
            return (Criteria) this;
        }

        public Criteria andSuggestionsIsNotNull() {
            addCriterion("suggestions is not null");
            return (Criteria) this;
        }

        public Criteria andSuggestionsEqualTo(String value) {
            addCriterion("suggestions =", value, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsNotEqualTo(String value) {
            addCriterion("suggestions <>", value, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsGreaterThan(String value) {
            addCriterion("suggestions >", value, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsGreaterThanOrEqualTo(String value) {
            addCriterion("suggestions >=", value, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsLessThan(String value) {
            addCriterion("suggestions <", value, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsLessThanOrEqualTo(String value) {
            addCriterion("suggestions <=", value, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsLike(String value) {
            addCriterion("suggestions like", value, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsNotLike(String value) {
            addCriterion("suggestions not like", value, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsIn(List<String> values) {
            addCriterion("suggestions in", values, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsNotIn(List<String> values) {
            addCriterion("suggestions not in", values, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsBetween(String value1, String value2) {
            addCriterion("suggestions between", value1, value2, "suggestions");
            return (Criteria) this;
        }

        public Criteria andSuggestionsNotBetween(String value1, String value2) {
            addCriterion("suggestions not between", value1, value2, "suggestions");
            return (Criteria) this;
        }

        public Criteria andCreateDateIsNull() {
            addCriterion("create_date is null");
            return (Criteria) this;
        }

        public Criteria andCreateDateIsNotNull() {
            addCriterion("create_date is not null");
            return (Criteria) this;
        }

        public Criteria andCreateDateEqualTo(java.util.Date value) {
            addCriterion("create_date =", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateNotEqualTo(java.util.Date value) {
            addCriterion("create_date <>", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateGreaterThan(java.util.Date value) {
            addCriterion("create_date >", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateGreaterThanOrEqualTo(java.util.Date value) {
            addCriterion("create_date >=", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateLessThan(java.util.Date value) {
            addCriterion("create_date <", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateLessThanOrEqualTo(java.util.Date value) {
            addCriterion("create_date <=", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateIn(List<java.util.Date> values) {
            addCriterion("create_date in", values, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateNotIn(List<java.util.Date> values) {
            addCriterion("create_date not in", values, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateBetween(java.util.Date value1, java.util.Date value2) {
            addCriterion("create_date between", value1, value2, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateNotBetween(java.util.Date value1, java.util.Date value2) {
            addCriterion("create_date not between", value1, value2, "createDate");
            return (Criteria) this;
        }
    }

    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}