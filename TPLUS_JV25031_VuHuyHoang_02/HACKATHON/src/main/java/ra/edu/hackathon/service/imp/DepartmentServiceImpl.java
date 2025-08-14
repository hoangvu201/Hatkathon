package ra.edu.hackathon.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.hackathon.model.Department;
import ra.edu.hackathon.repository.DepartmentRepository;
import ra.edu.hackathon.service.DepartmentService;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    @Override
    public boolean save(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public boolean delete(Department department) {
        return departmentRepository.delete(department);
    }

    @Override
    public boolean update(Department department) {
        return departmentRepository.update(department);
    }

    @Override
    public List<Department> findByDepartmentName(String departmentName) {
        return departmentRepository.findByDepartmentName(departmentName);
    }

    @Override
    public Department findById(int id) {
        return departmentRepository.findById(id);
    }

    @Override
    public boolean checkDepartmentName(String departmentName) {
        return  departmentRepository.checkDepartmentName(departmentName);
    }
}
