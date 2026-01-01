package Doctor;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Patient patient1=new Patient();
      Scanner sc=new Scanner(System.in);
       System.out.println("Enter Symptoms for Patient 1");
       String inputSymptoms=sc.nextLine();
        System.out.println("Enter DoctorType for Patient 1");
        String inputDoctorType=sc.nextLine();

        patient1.setSymptoms(inputSymptoms);
        patient1.setDoctorType(inputDoctorType);

        Patient patient2=new Patient();
        Scanner sc2=new Scanner(System.in);
        System.out.println("Enter symptoms for Patient 2");
        String inputSymptoms2=sc.nextLine();
        System.out.println("Enter DoctorType for Patient 2");
        String inputDoctorType2=sc.nextLine();

        patient2.setSymptoms(inputSymptoms2);
        patient2.setDoctorType(inputDoctorType2);

        if(patient1.getDoctorType()=="GeneralDoctor"){
            GeneralDoctorInterface generalDoctor=new GeneralDoctor(123,200,patient1);
            patient1.setGeneralDoctor(generalDoctor);
            generalDoctor.bookAppointment();
            System.out.println(patient1.getGeneralDoctor().getConsultationFee());
            System.out.println(patient1.getGeneralDoctor().getAppointmentId());
        }
        else{
            SpecialistDoctorInterface specialistDoctor=new SpecialistDoctor(123,200,patient2);
            patient2.setSpecialistDoctor(specialistDoctor);
            specialistDoctor.bookAppointment();
            System.out.println(patient1.getGeneralDoctor().getConsultationFee());
        }

        if(patient2.getDoctorType()=="SpecialistDoctor"){
            DoctorInterface specialistDoctor=new SpecialistDoctor(123,200,patient2);
            patient2.setSpecialistDoctor(specialistDoctor);
            specialistDoctor.bookAppointment();
            System.out.println(patient1.getGeneralDoctor().getAppointmentId());
            System.out.println(patient1.getGeneralDoctor().getConsultationFee());
        }
        else{
            SpecialistDoctorInterface specialistDoctor=new SpecialistDoctor(123,200,patient1);
            patient2.setSpecialistDoctor(specialistDoctor);
            specialistDoctor.bookAppointment();
            System.out.println(patient1.getGeneralDoctor().getConsultationFee());
        }


    }
}

