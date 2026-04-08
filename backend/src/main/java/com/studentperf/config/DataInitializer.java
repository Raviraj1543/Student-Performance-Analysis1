package com.studentperf.config;

import com.studentperf.model.Performance;
import com.studentperf.model.Student;
import com.studentperf.model.User;
import com.studentperf.repository.PerformanceRepository;
import com.studentperf.repository.StudentRepository;
import com.studentperf.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private StudentRepository studentRepository;
    @Autowired private PerformanceRepository performanceRepository;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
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
            userRepository.save(new User(s[1], s[2], "student123", "student", s[0], null, null));
            studentRepository.save(new Student(s[0], s[1], s[2], "10th", s[4], s[3], Integer.parseInt(s[5])));
        }

        // ── PERFORMANCE DATA (6 subjects × 15 students = 90 records) ──
        String[][] subjects = {
            {"Mathematics","s1"}, {"Physics","s2"}, {"Chemistry","s3"},
            {"English","s4"}, {"Computer Science","s5"}, {"History","s6"}
        };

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
        }

        System.out.println("=== Seeded: 1 Admin + 1 Faculty + 15 Students + 90 Performance Records ===");
    }
}
