package task_2.leave.Controller;

import java.util.List;
import task_2.leave.Entity.LeaveRequest;
import task_2.leave.Entity.LeaveStatus;
import task_2.leave.Service.LeaveService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService service;

    // 🔥 Apply Leave
    @PostMapping("/apply")
    public LeaveRequest applyLeave(@RequestBody LeaveRequest request) {
        return service.applyLeave(request);
    }

    // 🔥 Approve / Reject Leave
    @PutMapping("/status")
    public LeaveRequest updateStatus(@RequestParam Long leaveId,
                                     @RequestParam Long managerId,
                                     @RequestParam LeaveStatus status) {
        return service.updateLeaveStatus(leaveId, managerId, status);
    }

    @GetMapping("/history/{empId}")
    public List<LeaveRequest> getHistory(@PathVariable Long empId) {
        return service.getLeaveHistory(empId);
    }

}