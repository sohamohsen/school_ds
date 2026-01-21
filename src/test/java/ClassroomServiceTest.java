package com.research.service;

import com.research.model.Classroom;
import com.research.model.StatusEnums;
import com.research.repository.ClassroomRepository;
import com.research.excepion.ValidationException;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Epic("School Management System")
@Feature("Classroom Management")
@ExtendWith(MockitoExtension.class)
class ClassroomServiceTest {

    @Mock
    private ClassroomRepository classroomRepository;

    @Mock
    private ValidationService validationService;

    @InjectMocks
    private ClassroomService classroomService;

    @Test
    @Story("Add Classroom")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("✅ Add classroom successfully")
    void shouldAddClassroomSuccessfully() {
        Classroom saved = new Classroom();
        saved.setName("Lab A");
        saved.setCapacity(30);
        saved.setStatus(StatusEnums.ClassroomStatus.AVAILABLE);

        when(classroomRepository.save(any())).thenReturn(saved);

        Classroom result = classroomService.addClassroom("Lab A", 30);

        assertEquals("Lab A", result.getName());
        assertEquals(30, result.getCapacity());
        assertEquals(StatusEnums.ClassroomStatus.AVAILABLE, result.getStatus());

        verify(classroomRepository).save(any());
    }

    @Test
    @Story("Add Classroom")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("❌ Fail when capacity is invalid")
    void shouldFailWhenCapacityIsInvalid() {
        doThrow(new ValidationException("Capacity must be positive"))
                .when(validationService).validateCapacity(-5);

        assertThrows(ValidationException.class,
                () -> classroomService.addClassroom("Room X", -5));
    }
}
