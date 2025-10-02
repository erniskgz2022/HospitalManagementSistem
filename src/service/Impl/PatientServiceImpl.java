package service.Impl;

import dao.GenericDaoService;
import dao.Impl.PatientDaoImpl;
import db.Database;
import models.Hospital;
import models.Patient;
import service.GenericService;
import service.PatientService;

import java.util.*;

public class PatientServiceImpl implements GenericService<Patient>, PatientService {
    private final GenericDaoService<Patient> patientGnrService = new PatientDaoImpl();
    @Override
    public String add(Long hospitalId, Patient patient) {
        return patientGnrService.add(hospitalId,patient);
    }

    @Override
    public void remove(Long id) {
        patientGnrService.remove(id);
    }

    @Override
    public String updateById(Long id, Patient newPatient) {
        return patientGnrService.updateById(id,newPatient);
    }

    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(id)) {
                    hospital.getPatients().addAll(patients);
                    return "Successfully added patients to hospital " + hospital.getHospitalName();
                }
            }
            throw new RuntimeException("Hospital with ID " + id + " not found!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;

    }

    @Override
    public Patient getPatientById(Long pId) {
        for (Hospital h : Database.hospitals) {
            for (Patient patient : h.getPatients()) {
                if (patient.getId().equals(pId)){
                    return patient;
                }
            }
        }
        throw new RuntimeException("Not found With ID!!");
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        Map<Integer, Patient> result = new HashMap<>();
        for (Hospital hospital : Database.hospitals) {
            for (Patient patient : hospital.getPatients()) {
               result.put(patient.getAge(),patient);
            }
        }
        return result;
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        List<Patient> allPatients = new ArrayList<>();
        for (Hospital hospital : Database.hospitals) {
            allPatients.addAll(hospital.getPatients());
        }
        if (ascOrDesc.equalsIgnoreCase("asc")) {
            allPatients.sort(Comparator.comparing(Patient::getAge));
        } else {
            allPatients.sort(Comparator.comparing(Patient::getAge).reversed());
        }
        return allPatients;
    }
}
