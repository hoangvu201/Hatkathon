package ra.edu.hackathon.repository.imp;

import org.springframework.stereotype.Repository;
import ra.edu.hackathon.db.DBUtility;
import ra.edu.hackathon.model.Department;
import ra.edu.hackathon.repository.DepartmentRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DepartmentRepositoryImpl implements DepartmentRepository {
    @Override
    public List<Department> findAll() {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Department> list = new ArrayList<>();

        conn = DBUtility.openConnection();
        try {
            pstmt = conn.prepareStatement("select * from department");
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Department d = new Department();
                d.setDepartmentId(rs.getInt("department_id"));
                d.setDepartmentName(rs.getString("department_name"));
                d.setDescription(rs.getString("description"));
                d.setStatus(rs.getBoolean("status"));
                list.add(d);
            }

        }catch (Exception e){
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(conn);
        }

        return list;
    }

    @Override
    public boolean save(Department department) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        conn = DBUtility.openConnection();
        try {
            pstmt = conn.prepareStatement("insert into department(department_name,description) values(?,?)");
            pstmt.setString(1, department.getDepartmentName());
            pstmt.setString(2, department.getDescription());
            int rs = pstmt.executeUpdate();
            return rs > 0;
        }catch (Exception e){
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(conn);
        }
    }

    @Override
    public boolean delete(Department department) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        conn = DBUtility.openConnection();

        try {
            pstmt = conn.prepareStatement("delete from department where department_id = ?");
            pstmt.setInt(1, department.getDepartmentId());
            int rs = pstmt.executeUpdate();
            return rs > 0;
        }catch (Exception e){
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(conn);
        }
    }

    @Override
    public boolean update(Department department) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        conn = DBUtility.openConnection();
        try {
            pstmt = conn.prepareStatement("update department set department_name=?,description=?,status=? where department_id = ?");
            pstmt.setInt(1, department.getDepartmentId());
            int rs = pstmt.executeUpdate();
            return rs > 0;
        }catch (Exception e){
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(conn);
        }
    }

    @Override
    public List<Department> findByDepartmentName(String departmentName) {
        List<Department> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        conn = DBUtility.openConnection();
        try {
            pstmt = conn.prepareStatement("select * from department where department_name=?");
            pstmt.setString(1, departmentName);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Department d = new Department();
                d.setDepartmentId(rs.getInt("department_id"));
                d.setDepartmentName(rs.getString("department_name"));
                d.setDescription(rs.getString("description"));
                d.setStatus(rs.getBoolean("status"));
                list.add(d);
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(conn);
        }

        return list;
    }

    @Override
    public boolean checkDepartmentName(String departmentName) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Department d = null;

        conn = DBUtility.openConnection();
        try {
            pstmt = conn.prepareStatement("select * from department where department_name=?");
            pstmt.setString(1, departmentName);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return true;
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(conn);
        }
        return false;
    }

    @Override
    public Department findById(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Department d = null;
        conn = DBUtility.openConnection();
        try {
            pstmt = conn.prepareStatement("select * from department where department_id=?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                d = new Department();
                d.setDepartmentId(rs.getInt("department_id"));
                d.setDepartmentName(rs.getString("department_name"));
                d.setDescription(rs.getString("description"));
                d.setStatus(rs.getBoolean("status"));
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(conn);
        }
        return d;
    }
}
