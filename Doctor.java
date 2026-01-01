package Doctor;

public abstract class Doctor  implements DoctorInterface{
    private int appointmentId;
    private int consultationFee;
    private PatientInterface patient;




    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(int consultationFee) {
        this.consultationFee = consultationFee;
    }



    public void bookAppointment(){
        System.out.println("Appointment Booked"+patient.getSymptoms());
    }

    public PatientInterface getPatient() {
        return patient;
    }

    public void setPatient(PatientInterface patient) {
        this.patient = patient;
    }

}
