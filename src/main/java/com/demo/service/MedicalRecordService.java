
package com.demo.service;

import java.util.List;
import com.demo.model.MedicalRecord;

public interface MedicalRecordService {

    boolean addMedicalRecord(MedicalRecord record);

    MedicalRecord getMedicalRecordById(int id);

    List<MedicalRecord> getAllMedicalRecords();

    List<MedicalRecord> getMedicalRecordsByPatientId(int patientId);

    boolean updateMedicalRecord(MedicalRecord record);

    boolean deleteMedicalRecord(int id);
}
