// package com.mycompany.quanlyhosobenhnhan.DAO.pharmacy;

// import java.sql.ResultSet;
// import java.sql.SQLException;
// import java.util.List;

// import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
// import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceiptDetail;

// public class ImportReceiptDetailDAO extends BaseDAO<ImportReceiptDetail> {

//     @Override
//     protected ImportReceiptDetail mapResultSet(ResultSet rs) throws SQLException {
//         ImportReceiptDetail detail = new ImportReceiptDetail();
//         detail.setId(rs.getInt("id"));
//         detail.setImportReceiptId(rs.getInt("import_receipt_id"));
//         detail.setMedicineId(rs.getInt("medicine_id"));
//         detail.setBatchNumber(rs.getString("batch_number"));
//         detail.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
//         detail.setQuantity(rs.getInt("quantity"));
//         detail.setImportPrice(rs.getBigDecimal("import_price"));
//         return detail;
//     }

//     public boolean insert(ImportReceiptDetail detail) {
//         String sql = """
//                     INSERT INTO import_receipt_details (import_receipt_id, medicine_id, batch_number, expiry_date, quantity, import_price)
//                     VALUES (?, ?, ?, ?, ?, ?)
//                 """;
//         return executeUpdate(
//                 sql,
//                 detail.getImportReceiptId(),
//                 detail.getMedicineId(),
//                 detail.getBatchNumber(),
//                 detail.getExpiryDate(),
//                 detail.getQuantity(),
//                 detail.getImportPrice());
//     }

//     public boolean deleteById(int id) {
//         return executeUpdate(
//                 "DELETE FROM import_receipt_details WHERE id=?",
//                 id);
//     }

//     public boolean deleteByImportReceiptId(int importReceiptId) {
//         return executeUpdate(
//                 "DELETE FROM import_receipt_details WHERE import_receipt_id=?",
//                 importReceiptId);
//     }

//     public ImportReceiptDetail findById(int id) {
//         return executeQuerySingle(
//                 "SELECT * FROM import_receipt_details WHERE id=?",
//                 id);
//     }

//     public List<ImportReceiptDetail> findAll() {
//         return executeQuery(
//                 "SELECT * FROM import_receipt_details");
//     }

//     public List<ImportReceiptDetail> findByImportReceiptId(int importReceiptId) {
//         return executeQuery(
//                 "SELECT * FROM import_receipt_details WHERE import_receipt_id=?",
//                 importReceiptId);
//     }

//     public List<ImportReceiptDetail> findByMedicineId(int medicineId) {
//         return executeQuery(
//                 "SELECT * FROM import_receipt_details WHERE medicine_id=?",
//                 medicineId);
//     }
// }
