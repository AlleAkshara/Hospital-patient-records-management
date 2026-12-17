
package com.demo.service;

import java.util.List;

import com.demo.dao.MedicalRecordDao;
import com.demo.dao.MedicalRecordDaoImpl;
import com.demo.model.MedicalRecord;

public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordDao medicalRecordDao;

    public MedicalRecordServiceImpl() {
        this.medicalRecordDao = new MedicalRecordDaoImpl();
    }

    @Override
    public boolean addMedicalRecord(MedicalRecord record) {

        if (record == null) {
            throw new IllegalArgumentException(
                    "Medical record cannot be null");
        }

        if (record.getPatientId() <= 0
                || record.getDoctorId() <= 0) {
            throw new IllegalArgumentException(
                    "Valid patient ID and doctor ID are required");
        }

        if (record.getDiagnosis() == null
                || record.getDiagnosis().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Diagnosis is required");
        }

        return medicalRecordDao.addMedicalRecord(record);
    }

    @Override
    public MedicalRecord getMedicalRecordById(int id) {
        return medicalRecordDao.getMedicalRecordById(id);
    }

    @Override
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordDao.getAllMedicalRecords();
    }

    @Override
    public List<MedicalRecord> getMedicalRecordsByPatientId(int patientId) {
        return medicalRecordDao.getMedicalRecordsByPatientId(patientId);
    }

    @Override
    public boolean updateMedicalRecord(MedicalRecord record) {
        return medicalRecordDao.updateMedicalRecord(record);
    }

    @Override
    public boolean deleteMedicalRecord(int id) {
        return medicalRecordDao.deleteMedicalRecord(id);
    }
}
