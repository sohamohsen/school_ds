import com.research.excepion.BusinessRuleViolationException;
import com.research.model.Course;
import com.research.model.Grade;
import com.research.model.StatusEnums;
import com.research.repository.CourseRepository;
import com.research.repository.ExamRepository;
import com.research.repository.GradeRepository;
import com.research.repository.StudentRepository;
import com.research.service.GradeService;
import com.research.service.ValidationService;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

@Epic("School Management System")
@Feature("Grades")
@ExtendWith(MockitoExtension.class)
class GradeServiceTest {

    @Mock
    private GradeRepository gradeRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private ExamRepository examRepository;

    @Mock
    private ValidationService validationService;

    @InjectMocks
    private GradeService gradeService;

    @Test
    @DisplayName("❌ Cannot publish grade before exam completion")
    void shouldFailPublishingGradeBeforeExamCompletion() {
        Grade grade = new Grade();
        grade.setStatus(StatusEnums.GradeStatus.DRAFT);

        Course course = new Course();
        grade.setCourse(course);

        when(gradeRepository.findById(1)).thenReturn(grade);
        when(examRepository.findByCourseId(anyInt()))
                .thenReturn(List.of()); // no completed exam

        assertThrows(
                BusinessRuleViolationException.class,
                () -> gradeService.publishGrade(1)
        );
    }
}
