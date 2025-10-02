package dao.Impl;

import dao.GenericDaoService;
import db.Database;
import models.Department;
import models.Doctor;
import models.Hospital;

public class DoctorDaoImpl implements GenericDaoService<Doctor> {

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(hospitalId)){
                    hospital.getDoctors().add(doctor);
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
                if (hospital.getDoctors().removeIf(d -> d.getId().equals(id))) {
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
    public String updateById(Long id, Doctor newDoctor) {
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Doctor doctor1 : hospital.getDoctors()) {
                    if (doctor1.getId().equals(id)){
                        doctor1.setFirstName(newDoctor.getFirstName());
                        doctor1.setLastName(newDoctor.getLastName());
                        doctor1.setGender(newDoctor.getGender());
                        doctor1.setExperienceYear(newDoctor.getExperienceYear());
                        return "Doctor successfully updated!!";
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
