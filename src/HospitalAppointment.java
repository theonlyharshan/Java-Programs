class HospitalAppointment {

    
    int patientId;
    String patientName;
    String doctorName;
    String appointmentDate;
    double consultationFee;

    
    HospitalAppointment() {
        patientId = 0;
        patientName = "Unknown";
        doctorName = "Not Assigned";
        appointmentDate = "Not Scheduled";
        consultationFee = 0.0;
    }

   
    HospitalAppointment(int id, String pName, String dName,
                        String date, double fee) {
        patientId = id;
        patientName = pName;
        doctorName = dName;
        appointmentDate = date;
        consultationFee = fee;
    }

    
    void displayDetails() {
        System.out.println("Patient ID       : " + patientId);
        System.out.println("Patient Name     : " + patientName);
        System.out.println("Doctor Name      : " + doctorName);
        System.out.println("Appointment Date : " + appointmentDate);
        System.out.println("Consultation Fee : Rs. " + consultationFee);
        
    }

    public static void main(String[] args) {

        
        HospitalAppointment appointment1 = new HospitalAppointment();

        
        HospitalAppointment appointment2 =
            new HospitalAppointment(101, "Harshan", "Dr. Kumar",
                                    "12-08-2026", 500.00);

       
        System.out.println("Default Constructor:");
        appointment1.displayDetails();

        System.out.println("Parameterized Constructor:");
        appointment2.displayDetails();
    }
}
