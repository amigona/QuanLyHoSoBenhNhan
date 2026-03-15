package com.mycompany.quanlyhosobenhnhan.DAO.medical;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordDiagnosis;

public class MedicalRecordDiagnosisDAO extends BaseDAO<MedicalRecordDiagnosis> {

    @Override
    protected MedicalRecordDiagnosis mapResultSet(ResultSet rs) throws SQLException {
        MedicalRecordDiagnosis diagnosis = new MedicalRecordDiagnosis();
        diagnosis.setId(rs.getInt("id"));
        diagnosis.setMedicalRecordId(rs.getInt("medical_record_id"));
        diagnosis.setDiagnosis(rs.getString("diagnosis"));
        return diagnosis;
    }

    public boolean insert(MedicalRecordDiagnosis diagnosis) {
        String sql = """
                    INSERT INTO medical_record_diagnoses (medical_record_id, diagnosis)
                    VALUES (?, ?)
                """;
        return executeUpdate(
                sql,
                diagnosis.getMedicalRecordId(),
                diagnosis.getDiagnosis());
    }

    public boolean update(MedicalRecordDiagnosis diagnosis) {
        String sql = """
                    UPDATE medical_record_diagnoses
                    SET diagnosis=?
                    WHERE id=?
                """;
        return executeUpdate(
                sql,
                diagnosis.getDiagnosis(),
                diagnosis.getId());
    }

    public boolean deleteById(int id) {
        return executeUpdate(
                "DELETE FROM medical_record_diagnoses WHERE id=?",
                id);
    }

    public boolean deleteByMedicalRecordId(int medicalRecordId) {
        return executeUpdate(
                "DELETE FROM medical_record_diagnoses WHERE medical_record_id=?",
                medicalRecordId);
    }

    public MedicalRecordDiagnosis findById(int id) {
        return executeQuerySingle(
                "SELECT * FROM medical_record_diagnoses WHERE id=?",
                id);
    }

    public List<MedicalRecordDiagnosis> findAll() {
        return executeQuery(
                "SELECT * FROM medical_record_diagnoses");
    }

    public List<MedicalRecordDiagnosis> findByMedicalRecordId(int medicalRecordId) {
        return executeQuery(
                "SELECT * FROM medical_record_diagnoses WHERE medical_record_id=?",
                medicalRecordId);
    }

    public boolean insertBatch(int medicalRecordId, List<String> diagnoses) {
        boolean success = true;
        for (String diagnosis : diagnoses) {
            MedicalRecordDiagnosis d = new MedicalRecordDiagnosis(medicalRecordId, diagnosis);
            if (!insert(d)) {
                success = false;
            }
        }
        return success;
    }
}
