package service;

import java.sql.*;
import java.util.*;
import model.Department;
import util.DBConnectionUtil;
import exception.DepartmentNotFoundException;

public class DepartmentService implements dao.DepartmentDAO {
    private Connection conn = DBConnectionUtil.getConnection();

    public void addDepartment(Department dept) {
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO department (deptId, deptName, location) VALUES (?, ?, ?)");
            ps.setInt(1, dept.getDeptId());
            ps.setString(2, dept.getDeptName());
            ps.setString(3, dept.getLocation());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Department getDepartmentById(int id) throws DepartmentNotFoundException {
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM department WHERE deptId = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Department(rs.getInt(1), rs.getString(2), rs.getString(3));
            } else {
                throw new DepartmentNotFoundException("Department with ID " + id + " not found.");
            }
        } catch (SQLException e) {
            throw new DepartmentNotFoundException("Error accessing the database.");
        }
    }

    public List<Department> getAllDepartments() {
        List<Department> list = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM department");
            while (rs.next()) {
                list.add(new Department(rs.getInt(1), rs.getString(2), rs.getString(3)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void updateDepartment(Department dept) throws DepartmentNotFoundException {
        try {
            PreparedStatement ps = conn.prepareStatement("UPDATE department SET deptName=?, location=? WHERE deptId=?");
            ps.setString(1, dept.getDeptName());
            ps.setString(2, dept.getLocation());
            ps.setInt(3, dept.getDeptId());
            int updated = ps.executeUpdate();
            if (updated == 0) {
                throw new DepartmentNotFoundException("Department with ID " + dept.getDeptId() + " not found.");
            }
        } catch (SQLException e) {
            throw new DepartmentNotFoundException("Error while updating department.");
        }
    }

    public void deleteDepartment(int id) throws DepartmentNotFoundException {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM department WHERE deptId=?");
            ps.setInt(1, id);
            int deleted = ps.executeUpdate();
            if (deleted == 0) {
                throw new DepartmentNotFoundException("Department with ID " + id + " not found.");
            }
        } catch (SQLException e) {
            throw new DepartmentNotFoundException("Error while deleting department.");
        }
    }
}