package com.demo.service;

import java.util.List;

import com.demo.model.Doctor;

public interface DoctorService {

    boolean addDoctor(Doctor doctor);

    List<Doctor> getAllDoctors();

    Doctor getDoctorById(int id);

    boolean updateDoctor(Doctor doctor);

    boolean deleteDoctor(int id);
}
