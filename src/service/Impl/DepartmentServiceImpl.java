package service.Impl;

import dao.GenericDaoService;
import dao.Impl.DepartmentDaoImpl;
import db.Database;
import models.Department;
import models.Hospital;
import service.DepartmentService;
import service.GenericService;

import java.util.ArrayList;
import java.util.List;

public class DepartmentServiceImpl implements GenericService<Department>, DepartmentService {
    private final GenericDaoService<Department> genericDepartService = new DepartmentDaoImpl();
    @Override
    public String add(Long hospitalId, Department department) {
        return genericDepartService.add(hospitalId,department);
    }

    @Override
    public void remove(Long id) {
        genericDepartService.remove(id);
    }

    @Override
    public String updateById(Long id, Department newDepartment) {
        return genericDepartService.updateById(id,newDepartment);
    }

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(id)) {
                    return hospital.getDepartments();
                }
            }
            throw new RuntimeException("Hospital with ID " + id + " not found!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return new ArrayList<>();
    }

    @Override
    public Department findDepartmentByName(String name) {
        for (Hospital hospital : Database.hospitals) {
            for (Department department : hospital.getDepartments()) {
                if (department.getDepartmentName().equals(name)){
                    return department;
                }
            }
        }
        throw new RuntimeException("Department with name '" + name + "' not found!");
    }
}
