package com.fc.test.model.auto;

import java.io.Serializable;
import java.util.Date;

public class SysHealthMonitor implements Serializable {
    private Long id;

    private Long userId;

    private String userName;

    private Double height;

    private Double weight;

    private Double bodyFatRate;

    private Double muscleRate;

    private Integer heartRate;

    private String bloodPressure;

    private Double bloodSugar;

    private String exerciseType;

    private Integer exerciseDuration;

    private String exerciseIntensity;

    private Double caloriesBurned;

    private String feelings;

    private String analysisResult;

    private String suggestions;

    private Date createDate;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName == null ? null : userName.trim();
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getBodyFatRate() {
        return bodyFatRate;
    }

    public void setBodyFatRate(Double bodyFatRate) {
        this.bodyFatRate = bodyFatRate;
    }

    public Double getMuscleRate() {
        return muscleRate;
    }

    public void setMuscleRate(Double muscleRate) {
        this.muscleRate = muscleRate;
    }

    public Integer getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(Integer heartRate) {
        this.heartRate = heartRate;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public void setBloodPressure(String bloodPressure) {
        this.bloodPressure = bloodPressure == null ? null : bloodPressure.trim();
    }

    public Double getBloodSugar() {
        return bloodSugar;
    }

    public void setBloodSugar(Double bloodSugar) {
        this.bloodSugar = bloodSugar;
    }

    public String getExerciseType() {
        return exerciseType;
    }

    public void setExerciseType(String exerciseType) {
        this.exerciseType = exerciseType == null ? null : exerciseType.trim();
    }

    public Integer getExerciseDuration() {
        return exerciseDuration;
    }

    public void setExerciseDuration(Integer exerciseDuration) {
        this.exerciseDuration = exerciseDuration;
    }

    public String getExerciseIntensity() {
        return exerciseIntensity;
    }

    public void setExerciseIntensity(String exerciseIntensity) {
        this.exerciseIntensity = exerciseIntensity == null ? null : exerciseIntensity.trim();
    }

    public Double getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(Double caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public String getFeelings() {
        return feelings;
    }

    public void setFeelings(String feelings) {
        this.feelings = feelings == null ? null : feelings.trim();
    }

    public String getAnalysisResult() {
        return analysisResult;
    }

    public void setAnalysisResult(String analysisResult) {
        this.analysisResult = analysisResult == null ? null : analysisResult.trim();
    }

    public String getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(String suggestions) {
        this.suggestions = suggestions == null ? null : suggestions.trim();
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        SysHealthMonitor other = (SysHealthMonitor) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getUserId() == null ? other.getUserId() == null : this.getUserId().equals(other.getUserId()))
            && (this.getUserName() == null ? other.getUserName() == null : this.getUserName().equals(other.getUserName()))
            && (this.getHeight() == null ? other.getHeight() == null : this.getHeight().equals(other.getHeight()))
            && (this.getWeight() == null ? other.getWeight() == null : this.getWeight().equals(other.getWeight()))
            && (this.getBodyFatRate() == null ? other.getBodyFatRate() == null : this.getBodyFatRate().equals(other.getBodyFatRate()))
            && (this.getMuscleRate() == null ? other.getMuscleRate() == null : this.getMuscleRate().equals(other.getMuscleRate()))
            && (this.getHeartRate() == null ? other.getHeartRate() == null : this.getHeartRate().equals(other.getHeartRate()))
            && (this.getBloodPressure() == null ? other.getBloodPressure() == null : this.getBloodPressure().equals(other.getBloodPressure()))
            && (this.getBloodSugar() == null ? other.getBloodSugar() == null : this.getBloodSugar().equals(other.getBloodSugar()))
            && (this.getExerciseType() == null ? other.getExerciseType() == null : this.getExerciseType().equals(other.getExerciseType()))
            && (this.getExerciseDuration() == null ? other.getExerciseDuration() == null : this.getExerciseDuration().equals(other.getExerciseDuration()))
            && (this.getExerciseIntensity() == null ? other.getExerciseIntensity() == null : this.getExerciseIntensity().equals(other.getExerciseIntensity()))
            && (this.getCaloriesBurned() == null ? other.getCaloriesBurned() == null : this.getCaloriesBurned().equals(other.getCaloriesBurned()))
            && (this.getFeelings() == null ? other.getFeelings() == null : this.getFeelings().equals(other.getFeelings()))
            && (this.getAnalysisResult() == null ? other.getAnalysisResult() == null : this.getAnalysisResult().equals(other.getAnalysisResult()))
            && (this.getSuggestions() == null ? other.getSuggestions() == null : this.getSuggestions().equals(other.getSuggestions()))
            && (this.getCreateDate() == null ? other.getCreateDate() == null : this.getCreateDate().equals(other.getCreateDate()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getUserId() == null) ? 0 : getUserId().hashCode());
        result = prime * result + ((getUserName() == null) ? 0 : getUserName().hashCode());
        result = prime * result + ((getHeight() == null) ? 0 : getHeight().hashCode());
        result = prime * result + ((getWeight() == null) ? 0 : getWeight().hashCode());
        result = prime * result + ((getBodyFatRate() == null) ? 0 : getBodyFatRate().hashCode());
        result = prime * result + ((getMuscleRate() == null) ? 0 : getMuscleRate().hashCode());
        result = prime * result + ((getHeartRate() == null) ? 0 : getHeartRate().hashCode());
        result = prime * result + ((getBloodPressure() == null) ? 0 : getBloodPressure().hashCode());
        result = prime * result + ((getBloodSugar() == null) ? 0 : getBloodSugar().hashCode());
        result = prime * result + ((getExerciseType() == null) ? 0 : getExerciseType().hashCode());
        result = prime * result + ((getExerciseDuration() == null) ? 0 : getExerciseDuration().hashCode());
        result = prime * result + ((getExerciseIntensity() == null) ? 0 : getExerciseIntensity().hashCode());
        result = prime * result + ((getCaloriesBurned() == null) ? 0 : getCaloriesBurned().hashCode());
        result = prime * result + ((getFeelings() == null) ? 0 : getFeelings().hashCode());
        result = prime * result + ((getAnalysisResult() == null) ? 0 : getAnalysisResult().hashCode());
        result = prime * result + ((getSuggestions() == null) ? 0 : getSuggestions().hashCode());
        result = prime * result + ((getCreateDate() == null) ? 0 : getCreateDate().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", userId=").append(userId);
        sb.append(", userName=").append(userName);
        sb.append(", height=").append(height);
        sb.append(", weight=").append(weight);
        sb.append(", bodyFatRate=").append(bodyFatRate);
        sb.append(", muscleRate=").append(muscleRate);
        sb.append(", heartRate=").append(heartRate);
        sb.append(", bloodPressure=").append(bloodPressure);
        sb.append(", bloodSugar=").append(bloodSugar);
        sb.append(", exerciseType=").append(exerciseType);
        sb.append(", exerciseDuration=").append(exerciseDuration);
        sb.append(", exerciseIntensity=").append(exerciseIntensity);
        sb.append(", caloriesBurned=").append(caloriesBurned);
        sb.append(", feelings=").append(feelings);
        sb.append(", analysisResult=").append(analysisResult);
        sb.append(", suggestions=").append(suggestions);
        sb.append(", createDate=").append(createDate);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}