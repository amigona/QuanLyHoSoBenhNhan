// package com.mycompany.quanlyhosobenhnhan.DAO;

// import com.mycompany.quanlyhosobenhnhan.Entity.core.Patient;

// import java.sql.Connection;
// import java.sql.ResultSet;
// import java.sql.SQLException;
// import java.util.ArrayList;
// import java.util.List;

// public class PatientDAO extends BaseDAO {

//     // ===============================
//     // THÊM BỆNH NHÂN
//     // ===============================
//     public boolean insert(Patient patient) {
//         String sql = """
//                     INSERT INTO patient (name, gender, dob, phone, address, status)
//                     VALUES (?, ?, ?, ?, ?, ?)
//                 """;

//         return executeUpdate(
//                 sql,
//                 patient.getName(),
//                 patient.getGender(),
//                 patient.getDob(),
//                 patient.getPhone(),
//                 patient.getAddress(),
//                 patient.getStatus());
//     }

//     // ===============================
//     // CẬP NHẬT BỆNH NHÂN
//     // ===============================
//     public boolean update(Patient patient) {
//         String sql = """
//                     UPDATE patient
//                     SET name = ?, gender = ?, dob = ?, phone = ?, address = ?, status = ?
//                     WHERE id = ?
//                 """;

//         return executeUpdate(
//                 sql,
//                 patient.getName(),
//                 patient.getGender(),
//                 patient.getDob(),
//                 patient.getPhone(),
//                 patient.getAddress(),
//                 patient.getStatus(),
//                 patient.getId());
//     }

//     // ===============================
//     // XÓA LOGIC (SOFT DELETE)
//     // ===============================
//     public boolean delete(int id) {
//         String sql = "UPDATE patient SET is_deleted = 1 WHERE id = ?";
//         return executeUpdate(sql, id);
//     }

//     // ===============================
//     // TÌM THEO ID
//     // ===============================
//     public Patient findById(int id) {
//         String sql = "SELECT * FROM patient WHERE id = ? AND is_deleted = 0";

//         try (Connection conn = getConnection();
//                 ResultSet rs = executeQuery(conn, sql, id)) {

//             if (rs.next()) {
//                 return mapRow(rs);
//             }

//         } catch (SQLException e) {
//             e.printStackTrace();
//         }

//         return null;
//     }

//     // ===============================
//     // LẤY DANH SÁCH BỆNH NHÂN
//     // ===============================
//     public List<Patient> findAll() {
//         List<Patient> list = new ArrayList<>();
//         String sql = "SELECT * FROM patient WHERE is_deleted = 0";

//         try (Connection conn = getConnection();
//                 ResultSet rs = executeQuery(conn, sql)) {

//             while (rs.next()) {
//                 list.add(mapRow(rs));
//             }

//         } catch (SQLException e) {
//             e.printStackTrace();
//         }

//         return list;
//     }

//     // ===============================
//     // MAP RESULTSET → ENTITY
//     // ===============================
//     private Patient mapRow(ResultSet rs) throws SQLException {
//         Patient patient = new Patient();

//         patient.setId(rs.getInt("id"));
//         patient.setName(rs.getString("name"));
//         patient.setGender(rs.getString("gender"));
//         patient.setDob(rs.getDate("dob").toLocalDate());
//         patient.setPhone(rs.getString("phone"));
//         patient.setAddress(rs.getString("address"));
//         patient.setStatus(rs.getString("status"));

//         return patient;
//     }
// }
