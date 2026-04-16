package com.leave;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LeaveServiceTest {
    LeaveService service = new LeaveService();

    @Test
    void testApproval() {
        LeaveRequest request = new LeaveRequest("Alice", 5);
        assertTrue(service.approveLeave(request));
    }

    @Test
    void testRejection() {
        LeaveRequest request = new LeaveRequest("Bob", 15);
        assertFalse(service.approveLeave(request));
    }
}