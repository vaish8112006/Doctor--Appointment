package Doctor;

public interface DoctorInterface {
    public int getAppointmentId();

    public void setAppointmentId(int appointmentId);

    public int getConsultationFee();

    public void setConsultationFee(int consultationFee);


    public void bookAppointment();

    public PatientInterface getPatient();

    public void setPatient(PatientInterface patient);
}
