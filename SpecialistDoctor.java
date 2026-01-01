package Doctor;

public class SpecialistDoctor extends Doctor implements SpecialistDoctorInterface{


    public SpecialistDoctor(int appointmentId,int consultationFee,PatientInterface patient){
        this.setConsultationFee(consultationFee);
        this.setAppointmentId(appointmentId);
        this.setPatient(patient);
    }




}
