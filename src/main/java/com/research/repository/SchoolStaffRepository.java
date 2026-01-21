package com.research.repository;

import com.research.model.SchoolStaff;
import com.research.model.StatusEnums;

import java.util.List;
import java.util.stream.Collectors;

public class SchoolStaffRepository extends BaseRepository<SchoolStaff> {

    @Override
    protected String getEntityName() {
        return "SchoolStaff";
    }

    public List<SchoolStaff> findByRole(StatusEnums.StaffRole role) {
        return findAll().stream()
                .filter(staff -> staff.getRole() == role)
                .collect(Collectors.toList());
    }

    public List<SchoolStaff> findTeachers() {
        return findByRole(StatusEnums.StaffRole.TEACHER);
    }

    public boolean emailExists(String email) {
        return findAll().stream()
                .anyMatch(staff -> staff.getEmail().equalsIgnoreCase(email));
    }
}