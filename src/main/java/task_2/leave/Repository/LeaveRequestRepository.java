package task_2.leave.Repository;

import task_2.leave.Entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    // 🔥 For overlap check
    List<LeaveRequest> findByAppliedByIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long empId, LocalDate endDate, LocalDate startDate);

    List<LeaveRequest> findByAppliedById(Long empId);
}