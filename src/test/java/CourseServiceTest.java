import com.research.excepion.BusinessRuleViolationException;
import com.research.model.Course;
import com.research.model.SchoolStaff;
import com.research.model.StatusEnums;
import com.research.repository.CourseRepository;
import com.research.repository.SchoolStaffRepository;
import com.research.service.CourseService;
import com.research.service.ValidationService;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@Epic("School Management System")
@Feature("Course Management")
@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private SchoolStaffRepository staffRepository;

    @Mock
    private ValidationService validationService;

    @InjectMocks
    private CourseService courseService;

    @Test
    @DisplayName("❌ Assign teacher fails if staff is not a teacher")
    void shouldFailWhenAssigningNonTeacher() {
        SchoolStaff staff = new SchoolStaff();
        staff.setRole(StatusEnums.StaffRole.ADMIN);

        when(courseRepository.findById(1)).thenReturn(new Course());
        when(staffRepository.findById(2)).thenReturn(staff);

        assertThrows(
                BusinessRuleViolationException.class,
                () -> courseService.assignTeacher(1, 2)
        );
    }
}
