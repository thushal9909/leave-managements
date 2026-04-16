package com.leave;

public class LeaveService {
    public boolean approveLeave(LeaveRequest request) {
        if (request.getDays() > 0 && request.getDays() <= 10) {
            request.setApproved(true);
            return true;
        }
        return false;
    }
}