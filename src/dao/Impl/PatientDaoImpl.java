package dao.Impl;

import dao.GenericDaoService;
import db.Database;
import models.Department;
import models.Hospital;
import models.Patient;

public class PatientDaoImpl implements GenericDaoService<Patient> {

    @Override
    public String add(Long hospitalId, Patient patient) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(hospitalId)){
                    hospital.getPatients().add(patient);
                    return "Success added parient!!!";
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
                if (hospital.getPatients().removeIf(d -> d.getId().equals(id))) {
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
    public String updateById(Long id, Patient newPatient) {
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Patient p : hospital.getPatients()) {
                    if (p.getId().equals(id)){
                        p.setFirstName(newPatient.getFirstName());
                        p.setLastName(newPatient.getLastName());
                        p.setGender(newPatient.getGender());
                        p.setAge(newPatient.getAge());
                        return "Patient successfully updated!!";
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
