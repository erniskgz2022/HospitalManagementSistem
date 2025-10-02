package service.Impl;

import dao.GenericDaoService;
import dao.Impl.DoctorDaoImpl;
import db.Database;
import models.Department;
import models.Doctor;
import models.Hospital;
import service.DoctorService;
import service.GenericService;

import java.util.ArrayList;
import java.util.List;

public class DoctorServiceImpl implements GenericService<Doctor>, DoctorService {
    private final GenericDaoService<Doctor> genericDoctorService = new DoctorDaoImpl();
    @Override
    public String add(Long hospitalId, Doctor doctor) {
        return genericDoctorService.add(hospitalId,doctor);
    }

    @Override
    public void remove(Long id) {
        genericDoctorService.remove(id);
    }

    @Override
    public String updateById(Long id, Doctor newDoctor) {
        return genericDoctorService.updateById(id,newDoctor);
    }

    @Override
    public Doctor findDoctorById(Long id) {
            for (Hospital hospital : Database.hospitals) {
                for (Doctor doctor : hospital.getDoctors()) {
                    if (doctor.getId().equals(id)){
                        return doctor;
                    }
                }
            }
            throw new RuntimeException("Not found With ID");

    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Department department : hospital.getDepartments()) {
                    if (department.getId().equals(departmentId)) {
                        List<Doctor> assignedDoctors = new ArrayList<>();
                        for (Long docId : doctorsId) {
                            for (Doctor doctor : hospital.getDoctors()) {
                                if (doctor.getId().equals(docId)) {
                                    department.getDoctors().add(doctor);
                                    assignedDoctors.add(doctor);
                                }
                            }
                        }
                        return "Doctors assigned to department " + department.getDepartmentName() + ": " + assignedDoctors;
                    }
                }
            }
            throw new RuntimeException("Department with ID " + departmentId + " not found!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long Hid) {
        try {
            for (Hospital h : Database.hospitals) {
                if (h.getId().equals(Hid)){
                    return h.getDoctors();
                }
            }
            throw new RuntimeException("Hospital with ID " + Hid + "not found!!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return new ArrayList<>();
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long Did) {
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Department d : hospital.getDepartments()) {
                    if (d.getId().equals(Did)){
                        return d.getDoctors();
                    }
                }
            }
            throw new RuntimeException("Department with ID " + Did + " not found!!!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return new ArrayList<>();
    }
}
