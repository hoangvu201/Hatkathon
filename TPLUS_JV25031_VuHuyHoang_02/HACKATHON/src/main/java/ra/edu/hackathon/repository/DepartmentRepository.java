package ra.edu.hackathon.repository;

import ra.edu.hackathon.model.Department;

import java.util.List;

public interface DepartmentRepository {
    List<Department> findAll();

    boolean save(Department department);

    boolean delete(Department department);

    boolean update(Department department);

    List<Department> findByDepartmentName(String departmentName);

    Department findById(int id);

    boolean checkDepartmentName(String departmentName);
}
