package Doctor;

public class GeneralDoctor extends Doctor implements GeneralDoctorInterface{


    public GeneralDoctor(int appointmentId,int consultationFee,PatientInterface patient){
        this.setConsultationFee(consultationFee);
        this.setAppointmentId(appointmentId);
        this.setPatient(patient);
    }



}
