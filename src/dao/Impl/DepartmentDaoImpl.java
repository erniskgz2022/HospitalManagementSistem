package dao.Impl;

import dao.GenericDaoService;
import db.Database;
import models.Department;
import models.Hospital;

import java.util.ArrayList;
import java.util.List;

public class DepartmentDaoImpl implements GenericDaoService<Department> {

    @Override
    public String add(Long hospitalId, Department department) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(hospitalId)){
                    hospital.getDepartments().add(department);
                    return "Success added!!";
                }
            }
            throw new RuntimeException("Not found with ID");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void remove(Long id) {
        try {
            boolean removed = false;
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getDepartments().removeIf(d -> d.getId().equals(id))) {
                    removed = true;
                    break;
                }
            }
            if (!removed) {
                throw new RuntimeException("Not found with ID");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String updateById(Long id, Department newDepartment) {
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Department d : hospital.getDepartments()) {
                    if (d.getId().equals(id)){
                        d.setDepartmentName(newDepartment.getDepartmentName());
                        return "Department successfully updated!!";
                    }
                }
            }
            throw new RuntimeException("Not found with ID");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }
}
