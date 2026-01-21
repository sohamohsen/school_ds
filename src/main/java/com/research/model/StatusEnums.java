package com.research.model;

public class StatusEnums {

    public enum StaffRole {
        ADMIN, TEACHER
    }

    public enum StudentStatus {
        ACTIVE, SUSPENDED
    }

    public enum CourseStatus {
        OPEN, CLOSED
    }

    public enum ClassroomStatus {
        AVAILABLE, OCCUPIED
    }

    public enum EnrollmentStatus {
        PENDING, APPROVED, REJECTED
    }

    public enum ExamStatus {
        SCHEDULED, COMPLETED, CANCELED
    }

    public enum GradeStatus {
        DRAFT, PUBLISHED
    }

    public enum GradeLetter {
        A(90, 100), B(80, 89), C(70, 79), D(60, 69), F(0, 59);

        private final int minScore;
        private final int maxScore;

        GradeLetter(int minScore, int maxScore) {
            this.minScore = minScore;
            this.maxScore = maxScore;
        }

        public static GradeLetter fromScore(double score) {
            if (score >= 90) return A;
            if (score >= 80) return B;
            if (score >= 70) return C;
            if (score >= 60) return D;
            return F;
        }

        public int getMinScore() {
            return minScore;
        }

        public int getMaxScore() {
            return maxScore;
        }
    }
}