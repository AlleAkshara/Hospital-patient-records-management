package com.demo.service;

import java.util.List;

import com.demo.dao.DoctorDao;
import com.demo.dao.DoctorDaoImpl;
import com.demo.model.Doctor;

public class DoctorServiceImpl implements DoctorService {

    private final DoctorDao doctorDao;

    public DoctorServiceImpl() {
    	this.doctorDao = new DoctorDaoImpl();
    }

    @Override
    public boolean addDoctor(Doctor doctor) {

        if (doctor == null ||
            doctor.getFullname() == null ||
            doctor.getFullname().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Doctor name is required"
            );
        }

        return doctorDao.addDoctor(doctor);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorDao.getAllDoctors();
    }

    @Override
    public Doctor getDoctorById(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Invalid doctor ID"
            );
        }

        return doctorDao.getDoctorById(id);
    }

    @Override
    public boolean updateDoctor(Doctor doctor) {

        if (doctor == null || doctor.getId() <= 0) {
            throw new IllegalArgumentException(
                "Invalid doctor details"
            );
        }

        return doctorDao.updateDoctor(doctor);
    }

    @Override
    public boolean deleteDoctor(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Invalid doctor ID"
            );
        }

        return doctorDao.deleteDoctor(id);
    }
}
