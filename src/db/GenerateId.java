package db;

public class GenerateId {
    public static Long hospitalId = 0L;
    public static Long departmentId = 0L;
    public static Long doctorId = 0L;
    public static Long patientId = 0L;

    public static Long genHospitalId () {
        return ++hospitalId;
    }
    public static Long genDepartmentId () {
        return ++departmentId;
    }
    public static Long genDoctorId () {
        return ++doctorId;
    }
    public static Long genPatientId () {
        return ++patientId;
    }
}
