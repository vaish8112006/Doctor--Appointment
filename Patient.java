package Doctor;

public class Patient implements PatientInterface{
    private String symptoms;
    private String doctorType;

    private DoctorInterface generalDoctor;
    private DoctorInterface specialistDoctor;

    public Patient(){

    }
    public Patient(String symptoms,String doctorType){
        this.symptoms=symptoms;
        this.doctorType=doctorType;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getDoctorType() {
        return doctorType;
    }

    public void setDoctorType(String doctorType) {
        this.doctorType = doctorType;
    }


    public DoctorInterface getGeneralDoctor() {
        return generalDoctor;
    }

    public void setGeneralDoctor(DoctorInterface generalDoctor) {
        this.generalDoctor = generalDoctor;
    }

    public DoctorInterface getSpecialistDoctor() {
        return specialistDoctor;
    }

    public void setSpecialistDoctor(DoctorInterface specialist) {
        this.specialistDoctor = specialist;
    }
}
