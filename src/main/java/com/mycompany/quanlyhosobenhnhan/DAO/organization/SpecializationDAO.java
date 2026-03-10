package com.mycompany.quanlyhosobenhnhan.DAO.organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.BaseDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Specialization;
import com.mycompany.quanlyhosobenhnhan.enums.SpecializationStatus;

public class SpecializationDAO extends BaseDAO<Specialization> {

    @Override
    protected Specialization mapResultSet(ResultSet rs) throws SQLException {

        Specialization specialization = new Specialization();

        specialization.setId(rs.getInt("id"));
        specialization.setDepartmentId(rs.getInt("department_id"));
        specialization.setCode(rs.getString("code"));
        specialization.setName(rs.getString("name"));
        specialization.setDescription(rs.getString("description"));
        specialization.setStatus(
                SpecializationStatus.fromValue(rs.getInt("status"))
        );

        return specialization;
    }

    public boolean insert(Specialization specialization) {

        String sql = """
            INSERT INTO specializations
            (department_id, code, name, description, status)
            VALUES (?, ?, ?, ?, ?)
        """;

        return executeUpdate(
                sql,
                specialization.getDepartmentId(),
                specialization.getCode(),
                specialization.getName(),
                specialization.getDescription(),
                specialization.getStatus().getValue()
        );
    }

    public boolean update(Specialization specialization) {

        String sql = """
            UPDATE specializations
            SET department_id=?,
                code=?,
                name=?,
                description=?,
                status=?,
                updated_at = GETDATE()
            WHERE id=? AND deleted_at IS NULL
        """;

        return executeUpdate(
                sql,
                specialization.getDepartmentId(),
                specialization.getCode(),
                specialization.getName(),
                specialization.getDescription(),
                specialization.getStatus().getValue(),
                specialization.getId()
        );
    }

    public boolean deleteById(int id) {

        String sql = """
            UPDATE specializations
            SET deleted_at = GETDATE()
            WHERE id=?
        """;

        return executeUpdate(sql, id);
    }

    public Specialization findById(int id) {

        String sql = """
            SELECT *
            FROM specializations
            WHERE id=? AND deleted_at IS NULL
        """;

        return executeQuerySingle(sql, id);
    }

    public List<Specialization> findAll() {

        String sql = """
            SELECT *
            FROM specializations
            WHERE deleted_at IS NULL
        """;

        return executeQuery(sql);
    }
}