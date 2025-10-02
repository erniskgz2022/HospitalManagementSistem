import enums.Gender;
import models.Department;
import models.Doctor;
import models.Hospital;
import models.Patient;
import service.*;
import service.Impl.DepartmentServiceImpl;
import service.Impl.DoctorServiceImpl;
import service.Impl.HospitalServiceImpl;
import service.Impl.PatientServiceImpl;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalService hospitalService = new HospitalServiceImpl();
        DepartmentService departmentService = new DepartmentServiceImpl();
        DoctorService doctorService = new DoctorServiceImpl();
        PatientService patientService = new PatientServiceImpl();
        GenericService<Department> departmentGenericService = new DepartmentServiceImpl();
        GenericService<Doctor> doctorGenericService = new DoctorServiceImpl();
        GenericService<Patient> patientGenericService = new PatientServiceImpl();

        while (true){
            System.out.println("""
                    ~~~~~~~~~~Main Menu~~~~~~~~~~
                    1 - Hospital
                    2 - Department
                    3 - Doctor
                    4 - Patient
                    0 - Exit
                    """);

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1 -> {
                    boolean inHospitalMenu = true;
                    while (inHospitalMenu){
                        System.out.println("""
                                =======Welcome to Hospital Menu======
                                1 - Add Hospital
                                2 - Find Hospital By ID
                                3 - Get All Hospitals
                                4 - Get All Patient From Hospital
                                5 - Get All Hospital By Address
                                6 - Delete Hospital By ID
                                0 - Back
                                """);

                        int hos = sc.nextInt();
                        sc.nextLine();

                        switch (hos){
                            case 1 -> {
                                System.out.print("Write Hospital Name: ");
                                String hName = sc.nextLine();
                                System.out.print("Write Address: ");
                                String address = sc.nextLine();
                                Hospital hospital = new Hospital(hName,address);
                                System.out.println(hospitalService.addHospital(hospital));
                            }
                            case 2 -> {
                                System.out.print("Write ID: ");
                                Long hId = sc.nextLong();
                                System.out.println(hospitalService.findHospitalById(hId));
                            }
                            case 3 -> {
                                System.out.println(hospitalService.getAllHospital());
                            }
                            case 4 -> {
                                System.out.print("Write ID: ");
                                Long hId = sc.nextLong();
                                System.out.println(hospitalService.getAllPatientFromHospital(hId));
                            }
                            case 5 -> {
                                System.out.print("Write Address: ");
                                String adr = sc.nextLine();
                                System.out.println(hospitalService.getAllHospitalByAddress(adr));
                            }
                            case 6 -> {
                                System.out.print("Write ID: ");
                                Long dId = sc.nextLong();
                                System.out.println(hospitalService.deleteHospitalById(dId));
                            }
                            case 0 -> {
                                System.out.println("You are returning to the main menu..");
                                inHospitalMenu = false;
                            }

                        }
                    }
                }
                case 2 -> {
                    boolean inDepartMenu = true;
                    while (inDepartMenu) {
                        System.out.println("""
                                ~~~~~~Welcome to Department Menu~~~~~~~
                                1 - Add Department
                                2 - Get All Department By Hospital
                                3 - Find Department By Name
                                4 - Update Department
                                5 - Delete Department
                                0 - Back
                                """);

                            int depart = sc.nextInt();
                            sc.nextLine();

                            switch (depart){
                                case 1 -> {
                                    System.out.print("Write Hospital ID: ");
                                    Long hId = sc.nextLong();
                                    sc.nextLine();
                                    System.out.print("Write Department Name: ");
                                    String dName = sc.nextLine();
                                    Department department = new Department(dName);
                                    departmentGenericService.add(hId,department);
                                    System.out.println("Success added ");
                                }
                                case 2 -> {
                                    System.out.print("Write Hospital ID: ");
                                    Long hId = sc.nextLong();
                                    System.out.println(departmentService.getAllDepartmentByHospital(hId));
                                }
                                case 3 -> {
                                    System.out.print("Write depart Name: ");
                                    String dName = sc.nextLine();
                                    System.out.println(departmentService.findDepartmentByName(dName));
                                }
                                case 4 -> {
                                    System.out.print("Write ID: ");
                                    Long dId = sc.nextLong();
                                    sc.nextLine();
                                    System.out.print("New Depart Name: ");
                                    String newN = sc.nextLine();
                                    Department newDep = new Department(newN);
                                    departmentGenericService.updateById(dId,newDep);
                                    System.out.println("Department successfully updated!!");
                                }
                                case 5 -> {
                                    System.out.print("Write ID: ");
                                    Long dId = sc.nextLong();
                                    departmentGenericService.remove(dId);
                                    System.out.println("Success Deleted");
                                }
                                case 0 -> {
                                    System.out.println("You are returning to the main menu..");
                                    inDepartMenu = false;
                                }
                            }

                    }
                }
                case 3 -> {
                    boolean inDoctorMenu = true;
                    while (inDoctorMenu){
                        System.out.println("""
                                ~~~~~~Welcome to Doctor Menu~~~~~
                                1 - Add Doctor
                                2 - Find Doctor By ID
                                3 - Assign Doctor To Department
                                4 - Get All Doctor By Hospital ID
                                5 - Get All Doctor By Department ID
                                6 - Update By ID
                                7 - Delete By ID
                                0 - Back
                                """);

                        int doc = sc.nextInt();
                        sc.nextLine();
                        switch (doc){
                            case 1 -> {
                                System.out.print("Write Hospital ID: ");
                                Long hId = sc.nextLong();
                                sc.nextLine();
                                System.out.print("Write first Name: ");
                                String fName = sc.nextLine();
                                System.out.print("Write Last Name: ");
                                String lName = sc.nextLine();
                                System.out.print("Write Gender(MALE/FEMALE): ");
                                Gender gender = Gender.valueOf(sc.nextLine());
                                System.out.print("Write experience year: ");
                                int exp = sc.nextInt();
                                sc.nextLine();
                                Doctor doctor = new Doctor(fName,lName,gender,exp);
                                doctorGenericService.add(hId,doctor);
                                System.out.println("Success added doctor!!!");
                            }
                            case 2 -> {
                                System.out.print("Write ID: ");
                                Long dId = sc.nextLong();
                                System.out.println(doctorService.findDoctorById(dId));
                            }
                            case 3 -> {
                                System.out.print("Write Depart ID: ");
                                Long dId = sc.nextLong();
                                sc.nextLine();
                                System.out.print("Write Doctor ID: ");
                                Long id = sc.nextLong();
                                System.out.println(doctorService.assignDoctorToDepartment(dId, Collections.singletonList(id)));
                                System.out.println("Success assign ");
                            }
                            case 4 -> {
                                System.out.print("Write Hospital ID: ");
                                Long hId = sc.nextLong();
                                System.out.println(doctorService.getAllDoctorsByHospitalId(hId));
                            }
                            case 5 -> {
                                System.out.print("Write Department ID: ");
                                Long hId = sc.nextLong();
                                System.out.println(doctorService.getAllDoctorsByDepartmentId(hId));
                            }
                            case 6 -> {
                                System.out.print("Write ID: ");
                                Long dId = sc.nextLong();
                                sc.nextLine();
                                System.out.print("New First Name: ");
                                String fName = sc.nextLine();
                                System.out.print("New Last Name: ");
                                String lName = sc.nextLine();
                                System.out.print("New Gender (MALE/FEMALE): ");
                                Gender gender = Gender.valueOf(sc.nextLine());
                                System.out.print("New Experience year: ");
                                int exp = sc.nextInt();

                                Doctor newDoctor = new Doctor(fName, lName, gender, exp);
                                System.out.println(doctorGenericService.updateById(dId, newDoctor));
                            }

                            case 7 -> {
                                System.out.print("Write ID: ");
                                Long dId = sc.nextLong();
                                doctorGenericService.remove(dId);
                            }
                            case 0 -> {
                                System.out.println("You are returning to the main menu..");
                                inDoctorMenu = false;
                            }
                        }
                    }
                }
                case 4 -> {
                    boolean inPatientMenu = true;
                    while (inPatientMenu){
                        System.out.println("""
                                ~~~~~~Welcome to Patient Menu~~~~~
                                1 - Add Patient
                                2 - Add Patients To Hospital
                                3 - Get Patient By ID
                                4 - Get Patient By Age
                                5 - Sort Patient By Age
                                6 - Update By ID
                                7 - Delete By ID
                                8 - Back
                                """);

                        int pat = sc.nextInt();
                        sc.nextLine();
                        switch (pat){
                            case 1 -> {
                                System.out.print("Write Hospital ID: ");
                                Long hId = sc.nextLong();
                                sc.nextLine();
                                System.out.print("Write first Name: ");
                                String fName = sc.nextLine();
                                System.out.print("Write Last Name: ");
                                String lName = sc.nextLine();
                                System.out.print("Write Age: ");
                                int age = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Write Gender(MALE/FEMALE): ");
                                Gender gender = Gender.valueOf(sc.nextLine());
                                Patient patient = new Patient(fName,lName,age,gender);
                                patientGenericService.add(hId,patient);
                                System.out.println("Success added patient!!");
                            }
                            case 2 -> {
                                System.out.print("Write Hospital ID: ");
                                Long dId = sc.nextLong();
                                sc.nextLine();
                                List<Patient> patients = new ArrayList<>();
                                System.out.print("Now many patients to add?: ");
                                int n = sc.nextInt();
                                sc.nextLine();

                                for (int i = 0; i < n; i++) {
                                    System.out.println("Enter patient " + (i + 1) + " info:");
                                    System.out.print("First Name: ");
                                    String fName = sc.nextLine();
                                    System.out.print("Last Name: ");
                                    String lName = sc.nextLine();
                                    System.out.print("Age: ");
                                    int age = sc.nextInt();
                                    sc.nextLine();
                                    System.out.print("Gender (MALE/FEMALE): ");
                                    Gender gender = Gender.valueOf(sc.nextLine().toUpperCase());
                                    patients.add(new Patient(fName, lName, age, gender));
                                }

                                System.out.println(patientService.addPatientsToHospital(dId, patients));
                            }
                            case 3 -> {
                                System.out.print("Write ID: ");
                                Long dId = sc.nextLong();
                                System.out.println(patientService.getPatientById(dId));
                            }

                            case 4 -> {
                                Map<Integer, Patient> patientsByAge = patientService.getPatientByAge();
                                if (patientsByAge.isEmpty()) {
                                    System.out.println("No patients found!");
                                } else {
                                    for (Map.Entry<Integer, Patient> entry : patientsByAge.entrySet()) {
                                        System.out.println("Age: " + entry.getKey() + " -> " + entry.getValue());
                                    }
                                }
                            }

                            case 5 -> {
                                System.out.print("Sort Patients By Age (asc/desc): ");
                                String order = sc.nextLine();
                                System.out.println(patientService.sortPatientsByAge(order));
                            }
                            case 6 -> {
                                System.out.print("Write ID: ");
                                Long dId =sc.nextLong();
                                sc.nextLine();
                                System.out.print("New First Name: ");
                                String fName = sc.nextLine();
                                System.out.print("New Last Name: ");
                                String lName = sc.nextLine();
                                System.out.print("New Age: ");
                                int age = sc.nextInt();
                                sc.nextLine();
                                System.out.print("New Gender (MALE/FEMALE): ");
                                Gender gender = Gender.valueOf(sc.nextLine());
                                Patient newPatient = new Patient(fName,lName,age,gender);
                                System.out.println(patientGenericService.updateById(dId, newPatient));
                                System.out.println("Success updated!");
                            }
                            case 7 -> {
                                System.out.print("Write ID: ");
                                Long dId = sc.nextLong();
                                patientGenericService.remove(dId);
                            }
                            case 0 -> {
                                System.out.println("You are returning to the main menu..");
                                inPatientMenu = false;
                            }
                        }
                    }
                }
            }
        }
    }
}