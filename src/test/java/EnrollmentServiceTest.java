import com.research.excepion.BusinessRuleViolationException;
import com.research.model.Course;
import com.research.model.Enrollment;
import com.research.model.StatusEnums;
import com.research.model.Student;
import com.research.repository.CourseRepository;
import com.research.repository.EnrollmentRepository;
import com.research.repository.StudentRepository;
import com.research.service.EnrollmentService;
import com.research.service.ValidationService;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@Epic("School Management System")
@Feature("Enrollment")
@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private ValidationService validationService;

    @InjectMocks
    private EnrollmentService enrollmentService;

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("❌ Fail when course capacity is full")
    void shouldFailWhenCourseIsFull() {
        Student student = new Student();
        student.setStatus(StatusEnums.StudentStatus.ACTIVE);

        Course course = new Course();
        course.setStatus(StatusEnums.CourseStatus.OPEN);
        course.setMaxStudents(1);

        when(studentRepository.findById(1)).thenReturn(student);
        when(courseRepository.findById(1)).thenReturn(course);
        when(enrollmentRepository.findApprovedEnrollmentsByCourse(1))
                .thenReturn(List.of(new Enrollment()));

        assertThrows(
                BusinessRuleViolationException.class,
                () -> enrollmentService.enrollStudent(1, 1)
        );
    }
}
