package task_2.leave.Service;

import task_2.leave.Entity.*;
import task_2.leave.Repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    @Autowired
    private LeaveRequestRepository leaveRepo;

    @Autowired
    private EmployeeRepository empRepo;

    // 🔥 APPLY LEAVE
    public LeaveRequest applyLeave(LeaveRequest request) {

        // ✅ Rule 1: Employee must exist
        Employee emp = empRepo.findById(request.getAppliedBy().getId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // ✅ Rule 2: End date after start date
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("End date must be after start date");
        }

        // ✅ Rule 3: Overlapping leave
        List<LeaveRequest> overlaps =
                leaveRepo.findByAppliedByIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        emp.getId(), request.getEndDate(), request.getStartDate());

        if (!overlaps.isEmpty()) {
            throw new RuntimeException("Leave dates overlap with existing leave");
        }

        // ✅ Default status
        request.setStatus(LeaveStatus.PENDING);
        request.setAppliedBy(emp);

        return leaveRepo.save(request);
    }

    // 🔥 APPROVE / REJECT LEAVE
    public LeaveRequest updateLeaveStatus(Long leaveId, Long managerId, LeaveStatus status) {

        // ✅ Get leave
        LeaveRequest leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        // ✅ Get manager
        Employee manager = empRepo.findById(managerId)
                .orElseThrow(() -> new RuntimeException("Manager not found"));

        // ✅ Rule: Only MANAGER can approve
        if (!"MANAGER".equalsIgnoreCase(manager.getRole())) {
            throw new RuntimeException("Only manager can approve/reject leave");
        }

        // ❌ Manager cannot approve own leave
        if (leave.getAppliedBy().getId().equals(managerId)) {
            throw new RuntimeException("Manager cannot approve own leave");
        }

        // ✅ Update status
        leave.setStatus(status);

        return leaveRepo.save(leave);
    }

    public List<LeaveRequest> getLeaveHistory(Long empId) {

        // Check employee exists
        if (!empRepo.existsById(empId)) {
            throw new RuntimeException("Employee not found");
        }

        return leaveRepo.findByAppliedById(empId);
    }

}