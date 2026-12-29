package com.codomax;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;

@SpringBootApplication
public class HospitalManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(HospitalManagementApplication.class, args);
    }

    @Bean
    public SecurityFilterChain security(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();
    }

    @Entity
    @Table(name = "patients")
    public static class Patient {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @NotBlank private String name;
        private int age;
        private String disease;
        private String phone;
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }
        public String getDisease() { return disease; }
        public void setDisease(String disease) { this.disease = disease; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
    }

    @Entity
    @Table(name = "doctors")
    public static class Doctor {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @NotBlank private String name;
        private String specialization;
        private String phone;
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getSpecialization() { return specialization; }
        public void setSpecialization(String s) { this.specialization = s; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
    }

    @Entity
    @Table(name = "appointments")
    public static class Appointment {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private Long patientId;
        private Long doctorId;
        private String date;
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Long getPatientId() { return patientId; }
        public void setPatientId(Long patientId) { this.patientId = patientId; }
        public Long getDoctorId() { return doctorId; }
        public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }
    }

    public interface PatientRepository extends JpaRepository<Patient, Long> {}
    public interface DoctorRepository extends JpaRepository<Doctor, Long> {}
    public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}

    @RestController
    @RequestMapping("/api")
    public static class HospitalController {
        private final PatientRepository patients;
        private final DoctorRepository doctors;
        private final AppointmentRepository appointments;

        public HospitalController(PatientRepository p, DoctorRepository d, AppointmentRepository a) {
            this.patients = p; this.doctors = d; this.appointments = a;
        }

        @GetMapping("/patients")
        public List<Patient> getPatients() { return patients.findAll(); }

        @PostMapping("/patients")
        public Patient addPatient(@RequestBody Patient p) { return patients.save(p); }

        @PutMapping("/patients/{id}")
        public Patient updatePatient(@PathVariable Long id, @RequestBody Patient p) {
            p.setId(id); return patients.save(p);
        }

        @DeleteMapping("/patients/{id}")
        public String deletePatient(@PathVariable Long id) {
            patients.deleteById(id); return "Patient deleted";
        }

        @GetMapping("/doctors")
        public List<Doctor> getDoctors() { return doctors.findAll(); }

        @PostMapping("/doctors")
        public Doctor addDoctor(@RequestBody Doctor d) { return doctors.save(d); }

        @GetMapping("/appointments")
        public List<Appointment> getAppointments() { return appointments.findAll(); }

        @PostMapping("/appointments")
        public Appointment bookAppointment(@RequestBody Appointment a) {
            return appointments.save(a);
        }
    }
}