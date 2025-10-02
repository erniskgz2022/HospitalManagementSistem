package service.Impl;

import db.Database;
import models.Hospital;
import models.Patient;
import service.GenericService;
import service.HospitalService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HospitalServiceImpl implements HospitalService {
    @Override
    public String addHospital(Hospital hospital) {
        Database.hospitals.add(hospital);
        return "Success added hospital!!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(id)){
                    return  hospital;
                }
            }
            throw new RuntimeException("Not found with ID hos");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Hospital> getAllHospital() {
        return Database.hospitals;
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(id)){
                    return hospital.getPatients();
                }
            }
            throw new RuntimeException("Not found with ID ");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return new ArrayList<>();
    }

    @Override
    public String deleteHospitalById(Long id) {
            try {
                for (Hospital hospital : Database.hospitals) {
                    if (hospital.getId().equals(id)){
                        Database.hospitals.remove(hospital);
                        return "Success deleted Hos!!";
                    }
                }
            }catch (Exception e) {
                System.out.println(e.getMessage());
            }
            return null;
//        boolean removed = Database.hospitals.removeIf(h -> h.getId().equals(id));
//        if (!removed) {
//            throw new RuntimeException("Not found with ID hos");
//        }
//        return "Successfully deleted hospital with id: " + id;
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> result = new HashMap<>();
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getAddress().trim().equalsIgnoreCase(address.trim())) {
                    result.put(hospital.getHospitalName(), hospital);
                }
            }
            if (result.isEmpty()) {
                throw new RuntimeException("No hospitals found at address: " + address);
            }
        return result;
    }
}
