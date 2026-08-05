package com.erp.school_erp.dto;

public class DashboardDTO {

    private long totalStudents;
    private long totalTeachers;
    private long totalParents;
    private long totalClasses;
    private long todaysAttendance;
    private long feeCollectionSummary;
    private long pendingFees;

    public DashboardDTO() {
    }

    public DashboardDTO(long totalStudents,
                        long totalTeachers,
                        long totalParents,
                        long totalClasses,
                        long todaysAttendance,
                        long feeCollectionSummary,
                        long pendingFees) {

        this.totalStudents = totalStudents;
        this.totalTeachers = totalTeachers;
        this.totalParents = totalParents;
        this.totalClasses = totalClasses;
        this.todaysAttendance = todaysAttendance;
        this.feeCollectionSummary = feeCollectionSummary;
        this.pendingFees = pendingFees;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalTeachers() {
        return totalTeachers;
    }

    public void setTotalTeachers(long totalTeachers) {
        this.totalTeachers = totalTeachers;
    }

    public long getTotalParents() {
        return totalParents;
    }

    public void setTotalParents(long totalParents) {
        this.totalParents = totalParents;
    }

    public long getTotalClasses() {
        return totalClasses;
    }

    public void setTotalClasses(long totalClasses) {
        this.totalClasses = totalClasses;
    }

    public long getTodaysAttendance() {
        return todaysAttendance;
    }

    public void setTodaysAttendance(long todaysAttendance) {
        this.todaysAttendance = todaysAttendance;
    }

    public long getFeeCollectionSummary() {
        return feeCollectionSummary;
    }

    public void setFeeCollectionSummary(long feeCollectionSummary) {
        this.feeCollectionSummary = feeCollectionSummary;
    }

    public long getPendingFees() {
        return pendingFees;
    }

    public void setPendingFees(long pendingFees) {
        this.pendingFees = pendingFees;
    }

}