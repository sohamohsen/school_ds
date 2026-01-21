package com.research.repository;

import com.research.model.Classroom;
import com.research.model.StatusEnums;

import java.util.List;
import java.util.stream.Collectors;

public class ClassroomRepository extends BaseRepository<Classroom> {

    @Override
    protected String getEntityName() {
        return "Classroom";
    }

    public List<Classroom> findByStatus(StatusEnums.ClassroomStatus status) {
        return findAll().stream()
                .filter(classroom -> classroom.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Classroom> findAvailableClassrooms() {
        return findByStatus(StatusEnums.ClassroomStatus.AVAILABLE);
    }

    public List<Classroom> findClassroomsWithCapacity(int minCapacity) {
        return findAll().stream()
                .filter(classroom -> classroom.getCapacity() >= minCapacity)
                .collect(Collectors.toList());
    }
}