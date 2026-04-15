package com.wxh.aiplatformbackend.vo;

public class ClassStatisticsVO {

    private Integer totalStudentCount;
    private Integer totalAiUsageCount;
    private Integer totalSubmissionCount;
    private Double avgAiUsage;
    private Integer avgSubmission;

    public Integer getTotalStudentCount() {
        return totalStudentCount;
    }

    public void setTotalStudentCount(Integer totalStudentCount) {
        this.totalStudentCount = totalStudentCount;
    }

    public Integer getTotalAiUsageCount() {
        return totalAiUsageCount;
    }

    public void setTotalAiUsageCount(Integer totalAiUsageCount) {
        this.totalAiUsageCount = totalAiUsageCount;
    }

    public Integer getTotalSubmissionCount() {
        return totalSubmissionCount;
    }

    public void setTotalSubmissionCount(Integer totalSubmissionCount) {
        this.totalSubmissionCount = totalSubmissionCount;
    }

    public Double getAvgAiUsage() {
        return avgAiUsage;
    }

    public void setAvgAiUsage(Double avgAiUsage) {
        this.avgAiUsage = avgAiUsage;
    }

    public Integer getAvgSubmission() {
        return avgSubmission;
    }

    public void setAvgSubmission(Integer avgSubmission) {
        this.avgSubmission = avgSubmission;
    }
}