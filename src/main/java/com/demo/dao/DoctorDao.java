package com.demo.dao;

import java.util.List;
import com.demo.model.Doctor;

public interface DoctorDao {

    boolean addDoctor(Doctor doctor);

    Doctor getDoctorById(int id);

    List<Doctor> getAllDoctors();

    boolean updateDoctor(Doctor doctor);

    boolean deleteDoctor(int id);
}