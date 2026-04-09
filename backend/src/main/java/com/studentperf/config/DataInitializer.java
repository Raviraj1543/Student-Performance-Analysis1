package com.studentperf.config;

import com.studentperf.model.Performance;
import com.studentperf.model.Student;
import com.studentperf.model.StudentAssignment;
import com.studentperf.model.User;
import com.studentperf.repository.PerformanceRepository;
import com.studentperf.repository.StudentAssignmentRepository;
import com.studentperf.repository.StudentRepository;
import com.studentperf.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private StudentRepository studentRepository;
    @Autowired private PerformanceRepository performanceRepository;
    @Autowired private StudentAssignmentRepository studentAssignmentRepository;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            backfillExistingData();
            System.out.println("=== Database already initialized, skipping seed ===");
            return;
        }

        System.out.println("=== Seeding default data into MySQL ===");

        // ── ADMIN ──
        userRepository.save(new User("Admin User", "admin@school.edu", "admin123", "admin", null, null, "Administration"));

        // ── FACULTY ──
        userRepository.save(new User("Ms. Priya Sharma", "faculty@school.edu", "faculty123", "teacher", null, "FAC-001", "Science"));

        // ── 15 STUDENTS ──
        String[][] stuData = {
            {"STU1-001","Aarav Sharma","aarav@school.edu","001","A","94"},
            {"STU1-002","Priya Patel","priya@school.edu","002","A","97"},
            {"STU1-003","Rohan Gupta","rohan@school.edu","003","A","82"},
            {"STU1-004","Ananya Singh","ananya@school.edu","004","B","91"},
            {"STU1-005","Dev Mehta","dev@school.edu","005","B","78"},
            {"STU1-006","Kavya Reddy","kavya@school.edu","006","A","96"},
            {"STU1-007","Arjun Nair","arjun@school.edu","007","B","88"},
            {"STU1-008","Shreya Joshi","shreya@school.edu","008","A","93"},
            {"STU1-009","Vikram Kumar","vikram@school.edu","009","B","75"},
            {"STU1-010","Diya Iyer","diya@school.edu","010","A","98"},
            {"STU1-011","Rahul Verma","rahul@school.edu","011","B","85"},
            {"STU1-012","Meera Kapoor","meera@school.edu","012","A","92"},
            {"STU1-013","Sahil Chopra","sahil@school.edu","013","B","80"},
            {"STU1-014","Nisha Agarwal","nisha@school.edu","014","A","95"},
            {"STU1-015","Karan Malhotra","karan@school.edu","015","B","87"},
        };

        for (String[] s : stuData) {
            userRepository.save(new User(s[1], s[2], "student123", "student", s[0], null, "Science"));
            studentRepository.save(new Student(s[0], s[1], s[2], "10th", s[4], s[3], "Science", Integer.parseInt(s[5])));
        }

        // ── PERFORMANCE DATA (6 subjects × 15 students = 90 records) ──
        String[][] subjects = {
            {"Mathematics","s1"}, {"Physics","s2"}, {"Chemistry","s3"},
            {"English","s4"}, {"Computer Science","s5"}, {"History","s6"}
        };
        String[][] assignmentTemplates = {
            {"Mathematics", "Linear Equations Worksheet", "2026-03-05"},
            {"Mathematics", "Quadratic Functions Problem Set", "2026-03-15"},
            {"Mathematics", "Trigonometry Practice", "2026-02-20"},
            {"Physics", "Newtons Laws Lab Report", "2026-03-08"},
            {"Physics", "Wave Motion Assignment", "2026-03-18"},
            {"Physics", "Thermodynamics Quiz", "2026-02-18"},
            {"Chemistry", "Organic Chemistry Reactions", "2026-03-10"},
            {"Chemistry", "Periodic Table Analysis", "2026-03-20"},
            {"Chemistry", "Chemical Bonding Essay", "2026-02-22"},
            {"English", "Essay Modern Literature", "2026-03-12"},
            {"English", "Grammar and Composition", "2026-03-22"},
            {"English", "Poetry Analysis", "2026-02-19"},
            {"Computer Science", "Python Data Structures Project", "2026-03-14"},
            {"Computer Science", "Algorithm Design Assignment", "2026-03-25"},
            {"Computer Science", "Database Normalization", "2026-02-21"},
            {"History", "World War II Research Paper", "2026-03-16"},
            {"History", "Ancient Civilizations Report", "2026-03-28"},
            {"History", "Renaissance Period Essay", "2026-02-23"}
        };
        int[] assignmentCompletedCounts = {15, 18, 12, 16, 10, 17, 14, 17, 8, 18, 13, 16, 11, 17, 15};

        int[][][] marks = {
            // STU1-001: Aarav
            {{88,92,85,90,95},{76,82,79,85,92},{90,88,92,95,96},{85,80,88,82,93},{95,98,92,96,97},{72,78,75,80,90}},
            // STU1-002: Priya
            {{95,92,98,96,98},{88,90,92,94,96},{82,85,88,86,97},{92,95,90,94,98},{88,90,85,92,96},{90,88,92,95,97}},
            // STU1-003: Rohan
            {{65,70,68,72,80},{60,65,62,68,78},{72,68,75,70,85},{78,82,76,80,84},{70,75,72,78,82},{68,72,70,75,79}},
            // STU1-004: Ananya
            {{80,85,82,88,90},{85,88,90,92,93},{78,82,80,85,89},{88,85,90,92,92},{82,85,88,86,91},{85,88,82,90,90}},
            // STU1-005: Dev
            {{55,60,58,65,75},{50,55,52,58,72},{62,58,65,60,80},{70,68,72,75,82},{58,62,60,65,76},{55,60,58,62,74}},
            // STU1-006: Kavya
            {{92,95,90,94,97},{90,92,88,95,95},{95,92,98,96,98},{88,90,92,95,96},{90,92,95,98,97},{92,95,90,94,95}},
            // STU1-007: Arjun
            {{75,78,80,82,87},{72,75,78,80,85},{80,78,82,85,90},{82,85,80,88,89},{78,80,82,85,88},{75,78,80,82,86}},
            // STU1-008: Shreya
            {{82,85,88,90,94},{78,80,82,85,91},{85,88,90,92,95},{90,92,88,95,93},{85,88,90,92,94},{82,85,88,90,92}},
            // STU1-009: Vikram
            {{48,52,55,58,72},{45,50,48,52,70},{55,52,58,55,78},{62,65,60,68,76},{50,52,55,58,73},{48,52,50,55,71}},
            // STU1-010: Diya
            {{98,96,95,98,99},{95,92,98,96,97},{92,95,90,94,98},{96,98,95,98,98},{98,96,98,100,99},{95,92,98,96,97}},
            // STU1-011: Rahul
            {{70,72,75,78,84},{68,70,72,75,82},{75,72,78,80,87},{80,78,82,85,86},{72,75,78,80,85},{70,72,75,78,83}},
            // STU1-012: Meera
            {{85,88,82,90,93},{82,85,88,90,90},{88,90,85,92,94},{85,88,90,92,92},{88,90,92,95,93},{82,85,88,90,91}},
            // STU1-013: Sahil
            {{60,62,65,68,78},{55,58,60,62,76},{65,62,68,70,82},{72,75,70,78,81},{62,65,68,70,79},{58,62,60,65,77}},
            // STU1-014: Nisha
            {{90,92,88,94,96},{88,90,85,92,94},{92,90,95,92,97},{94,92,96,95,95},{90,92,88,94,96},{88,90,92,95,93}},
            // STU1-015: Karan
            {{78,80,76,82,86},{75,78,72,80,84},{80,78,82,85,89},{82,80,85,88,88},{78,80,82,85,87},{75,78,80,82,85}},
        };

        for (int i = 0; i < 15; i++) {
            String stuId = stuData[i][0];
            for (int j = 0; j < 6; j++) {
                performanceRepository.save(new Performance(
                    stuId, subjects[j][0], subjects[j][1],
                    marks[i][j][0], marks[i][j][1], marks[i][j][2], marks[i][j][3],
                    marks[i][j][4]
                ));
            }

            for (int j = 0; j < assignmentTemplates.length; j++) {
                boolean submitted = j < assignmentCompletedCounts[i];
                Integer score = submitted ? 60 + ((i * 11 + j * 7) % 40) : null;
                String submittedDate = submitted ? assignmentTemplates[j][2] : null;
                studentAssignmentRepository.save(new StudentAssignment(
                        stuId,
                        assignmentTemplates[j][0],
                        assignmentTemplates[j][1],
                        assignmentTemplates[j][2],
                        submitted,
                        submittedDate,
                        score
                ));
            }
        }

        backfillExistingData();
        System.out.println("=== Seeded: 1 Admin + 1 Faculty + 15 Students + 90 Performance Records ===");
    }

    private void backfillExistingData() {
        List<User> users = userRepository.findAll();
        List<Student> students = studentRepository.findAll();
        seedAssignmentsForExistingStudents();

        for (User user : users) {
            if (!"student".equals(user.getRole())) {
                continue;
            }

            Optional<Student> matchingStudent = students.stream()
                    .filter(student ->
                            (user.getStudentId() != null && user.getStudentId().equals(student.getStudentId())) ||
                            user.getEmail().equalsIgnoreCase(student.getEmail()))
                    .findFirst();

            boolean changed = false;

            if ((user.getStudentId() == null || user.getStudentId().isBlank()) && matchingStudent.isPresent()) {
                user.setStudentId(matchingStudent.get().getStudentId());
                changed = true;
            }

            if ((user.getDepartment() == null || user.getDepartment().isBlank())) {
                if (matchingStudent.isPresent() && matchingStudent.get().getDepartment() != null && !matchingStudent.get().getDepartment().isBlank()) {
                    user.setDepartment(matchingStudent.get().getDepartment());
                } else {
                    user.setDepartment("Science");
                }
                changed = true;
            }

            if (changed) {
                userRepository.save(user);
            }
        }

        for (Student student : students) {
            if (student.getDepartment() != null && !student.getDepartment().isBlank()) {
                // continue checking assignment/cgpa backfill below
            }

            Optional<User> matchingUser = users.stream()
                    .filter(user -> "student".equals(user.getRole()))
                    .filter(user ->
                            (student.getStudentId() != null && student.getStudentId().equals(user.getStudentId())) ||
                            student.getEmail().equalsIgnoreCase(user.getEmail()))
                    .findFirst();

            if (student.getDepartment() == null || student.getDepartment().isBlank()) {
                student.setDepartment(
                        matchingUser.map(User::getDepartment)
                                .filter(value -> value != null && !value.isBlank())
                                .orElse("Science")
                );
            }

            student.setAssignmentsTotal((int) studentAssignmentRepository.countByStudentId(student.getStudentId()));
            student.setAssignmentsCompleted((int) studentAssignmentRepository.countByStudentIdAndSubmittedTrue(student.getStudentId()));
            student.setCgpa(calculateCgpa(student.getStudentId()));
            studentRepository.save(student);
        }
    }

    private void seedAssignmentsForExistingStudents() {
        String[][] assignmentTemplates = {
            {"Mathematics", "Linear Equations Worksheet", "2026-03-05"},
            {"Mathematics", "Quadratic Functions Problem Set", "2026-03-15"},
            {"Mathematics", "Trigonometry Practice", "2026-02-20"},
            {"Physics", "Newtons Laws Lab Report", "2026-03-08"},
            {"Physics", "Wave Motion Assignment", "2026-03-18"},
            {"Physics", "Thermodynamics Quiz", "2026-02-18"},
            {"Chemistry", "Organic Chemistry Reactions", "2026-03-10"},
            {"Chemistry", "Periodic Table Analysis", "2026-03-20"},
            {"Chemistry", "Chemical Bonding Essay", "2026-02-22"},
            {"English", "Essay Modern Literature", "2026-03-12"},
            {"English", "Grammar and Composition", "2026-03-22"},
            {"English", "Poetry Analysis", "2026-02-19"},
            {"Computer Science", "Python Data Structures Project", "2026-03-14"},
            {"Computer Science", "Algorithm Design Assignment", "2026-03-25"},
            {"Computer Science", "Database Normalization", "2026-02-21"},
            {"History", "World War II Research Paper", "2026-03-16"},
            {"History", "Ancient Civilizations Report", "2026-03-28"},
            {"History", "Renaissance Period Essay", "2026-02-23"}
        };
        int[] assignmentCompletedCounts = {15, 18, 12, 16, 10, 17, 14, 17, 8, 18, 13, 16, 11, 17, 15};

        for (int i = 1; i <= 15; i++) {
            String studentId = String.format("STU1-%03d", i);
            if (studentAssignmentRepository.countByStudentId(studentId) > 0) {
                continue;
            }

            int completedCount = assignmentCompletedCounts[i - 1];
            for (int j = 0; j < assignmentTemplates.length; j++) {
                boolean submitted = j < completedCount;
                Integer score = submitted ? 60 + (((i - 1) * 11 + j * 7) % 40) : null;
                String submittedDate = submitted ? assignmentTemplates[j][2] : null;
                studentAssignmentRepository.save(new StudentAssignment(
                        studentId,
                        assignmentTemplates[j][0],
                        assignmentTemplates[j][1],
                        assignmentTemplates[j][2],
                        submitted,
                        submittedDate,
                        score
                ));
            }
        }
    }

    private double calculateCgpa(String studentId) {
        List<Performance> records = performanceRepository.findByStudentId(studentId);
        if (records.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;
        for (Performance performance : records) {
            double average = (performance.getTerm1() + performance.getTerm2() + performance.getTerm3() + performance.getTerm4()) / 4.0;
            total += toGradePoint(average);
        }

        return Math.round((total / records.size()) * 100.0) / 100.0;
    }

    private double toGradePoint(double score) {
        if (score >= 90) return 10.0;
        if (score >= 80) return 9.0;
        if (score >= 70) return 8.0;
        if (score >= 60) return 7.0;
        if (score >= 50) return 6.0;
        if (score >= 40) return 5.0;
        return 0.0;
    }
}
