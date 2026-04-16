package com.leave;

public class LeaveRequest {
    private String name;
    private int days;
    private boolean approved;

    public LeaveRequest(String name, int days) {
        this.name = name;
        this.days = days;
    }

    public int getDays() { return days; }
    public void setApproved(boolean approved) { this.approved = approved; }
    public boolean isApproved() { return approved; }
}