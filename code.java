import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

class Doctor{
    private int id;
    private String name, roomNumber, schedule; 
    private boolean isAvailable = true;
    
    Doctor(int id, String name, String roomNumber, String schedule){
        this.id = id;
        this.name = name;
        this.roomNumber = roomNumber;
        this.schedule = schedule;
    }
    
    public String getName(){
        return name;
    }
    public String getSchedule(){
        return schedule;
    }
    public boolean getAvailability(){
        return isAvailable;
    }
    public void setAvailability(boolean a){
        isAvailable = a;
    }
    public void update(String name, String roomNumber, String schedule){
        this.name = name;
        this.roomNumber = roomNumber;
        this.schedule = schedule;
    }
    public void displayDetails(){
        System.out.println("Doctor ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Room number: " + roomNumber);
        System.out.println("Schedule: " + schedule);
        if(isAvailable){
            System.out.println("Status: available");
        } else {
            System.out.println("Status: not available");
        }
    }
    @Override
    public String toString(){
        return String.format("[ID: " + id + "] Dr. " + name + " (" + schedule + ")");
    }
}
class Patient{
    private int id;
    private String name;
    private int age;
    private char gender;
    private String contactNumber;
    
    Patient(int id, String name, int age, char gender, String contactNumber){
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
    }
    
    public String getName(){
        return name;
    }
    public void update(String name, int age, char sex, String contactNumber){
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
    }
    public void displayDetails(){
        System.out.println("Patient ID: " + id); 
        System.out.println("Name: " + name);  
        System.out.println("Age: " + age);  
        System.out.println("Gender: " + gender);  
        System.out.println("Contact Number: " + contactNumber);  
    }
    @Override 
    public String toString(){
        return String.format("[ID: " + id + "] " + name);
    }
}
class Appointment{
    private LocalDate date = LocalDate.now();
    private Doctor doctor;
    private Patient patient;
    
    Appointment(Doctor doctor, Patient patient){
        this.doctor = doctor;
        this.patient = patient;
    }
    
    public Doctor getDoctor(){
        return doctor;
    }
    public void displayAppointments(){
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Patient: " + patient.getName());
        System.out.println("Date: " + date + " (" + doctor.getSchedule() + ")");
    }
}
class Hospital{
    private HashMap<Integer, Doctor> doctors = new HashMap<>();
    private HashMap<Integer, Patient> patients = new HashMap<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();
    
    public HashMap<Integer, Doctor> doctorList(){
        return doctors;
    }
    public HashMap<Integer, Patient> patientList(){
        return patients;
    }
    public ArrayList<Appointment> appointmentList(){
        return appointments;
    }
}

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hospital hospital = new Hospital();
        
        int hmsOperation;
        do{
            openingMessage();
            hmsOperation = askOperation(scanner);
            switch(hmsOperation){
                case 1 -> managePatients(scanner, hospital); 
                case 2 -> manageDoctors(scanner, hospital);
                case 3 -> manageAppointments(scanner, hospital);
                case 4 -> System.out.println("--- Wishing you good health! ---");
                default -> System.out.println("[Invalid operation]\n");
            }
        } while (hmsOperation != 4);
        scanner.close();
    }
    public static void openingMessage(){
        System.out.println("----------------------------------");
        System.out.println("    Hospital Management System");
        System.out.println("----------------------------------");
        System.out.println("1. Manage Patients");
        System.out.println("2. Manage Doctors");
        System.out.println("3. Manage Appointments");
        System.out.println("4. Exit");
    }
    public static int askOperation(Scanner scanner){
        System.out.print("Enter operation: ");
        int operation = scanner.nextInt();
        scanner.nextLine();
        return operation;
    }
    public static void managePatients(Scanner scanner, Hospital hospital){
        PatientManager patientManager = new PatientManager(hospital, scanner);
        int operation;
        do{
            System.out.println("\n-----------------------");
            System.out.println("    Manage Patients");
            System.out.println("-----------------------");
            System.out.println("1. Add patient");
            System.out.println("2. Search patient");
            System.out.println("3. Update patient");
            System.out.println("4. Remove patient");
            System.out.println("5. View patients");
            System.out.println("6. Back");
            operation = askOperation(scanner);
            switch(operation){
                case 1 -> patientManager.addPatient();
                case 2 -> patientManager.searchPatient();
                case 3 -> patientManager.updatePatient();
                case 4 -> patientManager.removePatient();
                case 5 -> patientManager.displayPatientList();
                case 6 -> System.out.println();
                default -> System.out.println("[Invalid operation]");
            }
        } while(operation != 6);
    }
    public static void manageDoctors(Scanner scanner, Hospital hospital){
        DoctorManager doctorManager = new DoctorManager(hospital, scanner);
        int operation;
        do{
            System.out.println("\n---------------------");
            System.out.println("    MANAGE DOCTORS");
            System.out.println("---------------------");
            System.out.println("1. Add doctor");
            System.out.println("2. Search doctor");
            System.out.println("3. Update doctor");
            System.out.println("4. Remove doctor");
            System.out.println("5. View doctors");
            System.out.println("6. Back");
            operation = askOperation(scanner);
            
            switch(operation){
                case 1 -> doctorManager.addDoctor();
                case 2 -> doctorManager.searchDoctor();
                case 3 -> doctorManager.updateDoctor();
                case 4 -> doctorManager.removeDoctor();
                case 5 -> doctorManager.displayDoctorList();
                case 6 -> System.out.println();
                default -> System.out.println("[Invalid operation]");
            }
        } while(operation != 6);
    }
    public static void manageAppointments(Scanner scanner, Hospital hospital){
        AppointmentManager aptManager = new AppointmentManager(hospital, scanner);
        int operation;
        do{
            System.out.println("\n---------------------------");
            System.out.println("    MANAGE APPOINTMENTS");
            System.out.println("---------------------------");
            System.out.println("1. Make an Appointment");
            System.out.println("2. Cancel Appointment");
            System.out.println("3. Available Schedule");
            System.out.println("4. View Appointments");
            System.out.println("5. Back");
            operation = askOperation(scanner);
            
            switch(operation){
                case 1 -> aptManager.makeAppointment();
                case 2 -> aptManager.cancelAppointment();
                case 3 -> aptManager.availableSchedule();
                case 4 -> aptManager.viewAppointments();
                case 5 -> System.out.println();
                default -> System.out.println("[Invalid operation]");
            }
        } while(operation != 5);
        
    }
}

abstract class AskInput{
    public String askName(Scanner scanner){
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        return name;
    }
    public int askAge(Scanner scanner){
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        return age;
    }
    public char askGender(Scanner scanner){
        System.out.print("Enter gender (M/F): ");
        char gender = scanner.next().toUpperCase().charAt(0);
        scanner.nextLine();
        return gender;
    }
    public String askCN(Scanner scanner){
        System.out.print("Enter contact number: ");
        String contactNumber = scanner.nextLine();
        return contactNumber;
    }
    public int askId(Scanner scanner){
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        return id;
    }
    public String askRoomNumber(Scanner scanner){
        System.out.print("Enter room number: ");
        String rm = scanner.nextLine();
        return rm;
    }
    public String pickDoctorSchedule(Scanner scanner){
        System.out.println("- SCHEDULE -");
        System.out.println("1. 8-11 am");
        System.out.println("2. 11-2 pm");
        System.out.println("3. 2-5 am");
        System.out.println("4. 5-8 pm");
        
        String sched = null;
        while(sched == null){
            System.out.print("Pick a schedule: ");
            int time = scanner.nextInt();
            scanner.nextLine();
            switch (time){
                case 1 -> sched = "8-11 am";
                case 2 -> sched = "11-2 pm";
                case 3 -> sched = "2-5 pm";
                case 4 -> sched = "5-8 pm";
                default -> System.out.println("[Invalid schedule]");
            }
        }
        return sched;
    }
    public int pickAppointment(Scanner scanner){
        System.out.print("Pick an appointment: ");
        int appointment = scanner.nextInt();
        scanner.nextLine();
        return appointment;
    }
}
class PatientManager extends AskInput{
    private Hospital hospital;
    private Scanner scanner;
    private static int patientID = 101;
    
    PatientManager(Hospital hospital, Scanner scanner){
        this.hospital = hospital;
        this.scanner = scanner;
    }
    
    public void addPatient(){
        System.out.println("\n--- ADD PATIENT ---");
        System.out.println("ID: " + patientID);
        String name = askName(scanner);
        int age = askAge(scanner);
        char gender = askGender(scanner);
        String contactNumber = askCN(scanner);
        
        hospital.patientList().put(patientID, new Patient(patientID++, name, age, gender, contactNumber));
        System.out.println("[Patient added successfully]");
    }
    public void searchPatient(){
        if(hospital.patientList().isEmpty()){
            System.out.println("[Action unavailable: the patient list is empty]");
            return;
        }
        System.out.println("\n--- SEARCH PATIENT ---");
        while(true){
            Integer id = askId(scanner);
            if(hospital.patientList().containsKey(id)){
                System.out.println("--- Patient Record ---");
                hospital.patientList().get(id).displayDetails();
                break;
            } else {
                System.out.println("[Patient ID not found]");
            }
        }
    }
    public void updatePatient(){
        if(hospital.patientList().isEmpty()){
            System.out.println("[Action unavailable: the patient list is empty]");
            return;
        }        
        System.out.println("\n--- UPDATE PATIENT ---");
        while(true){
            Integer id = askId(scanner);
            if(hospital.patientList().containsKey(id)){
                String name = askName(scanner);
                int age = askAge(scanner);
                char gender = askGender(scanner);
                String contactNumber = askCN(scanner);
            
                hospital.patientList().get(id).update(name, age, gender, contactNumber);
                System.out.println("[Patient updated Successfully]");
                break;
            } else {
                System.out.println("[Patient ID not found]");
            }
        }
    }
    public void removePatient(){
        if(hospital.patientList().isEmpty()){
            System.out.println("[Action unavailable: the patient list is empty]");
            return;
        }
        System.out.println("\n--- REMOVE PATIENT ---");
        while(true){
            Integer id = askId(scanner);
            if(hospital.patientList().containsKey(id)){
                hospital.patientList().remove(id);
                System.out.println("[Patient removed successfully]");
                break;
            } else {
                System.out.println("[Patient ID not found]");
            }
        }
    }
    public void displayPatientList(){
        if(hospital.patientList().isEmpty()){
            System.out.println("[Action unavailable: the patient list is empty]");
            return;
        }
        int patientCount = 1;
        System.out.println("\n--- VIEW PATIENTS ---");
        for(Patient patient : hospital.patientList().values()){
            System.out.println("+ Patient " + patientCount);
            patientCount++;
            patient.displayDetails();
        }
    }
}
class DoctorManager extends AskInput{
    private Hospital hospital;
    private Scanner scanner;
    private static int doctorID = 201;
    
    DoctorManager(Hospital hospital, Scanner scanner){
        this.hospital = hospital;
        this.scanner = scanner;
    }
    
    public void addDoctor(){
        System.out.println("\n--- ADD DOCTOR ---");
        System.out.println("ID: " + doctorID);
        String name = askName(scanner);
        String roomNumber = askRoomNumber(scanner);
        String schedule = pickDoctorSchedule(scanner);
        
        hospital.doctorList().put(doctorID, new Doctor(doctorID++, name, roomNumber, schedule));
        System.out.println("[Doctor added successfully]");
    }
    public void searchDoctor(){
        if(hospital.doctorList().isEmpty()){
            System.out.println("[Action unavailable: the doctor list is empty]");
            return;
        }
        System.out.println("\n--- SEARCH DOCTOR ---");
        while(true){
            Integer id = askId(scanner);
            if(hospital.doctorList().containsKey(id)){
                System.out.println("--- Doctor Information ---");
                hospital.doctorList().get(id).displayDetails();
                break;
            } else {
                System.out.println("[Doctor ID not found]");
            }
        }
    }
    public void updateDoctor(){
        if(hospital.doctorList().isEmpty()){
            System.out.println("[Action unavailable: the doctor list is empty]");
            return;
        }
        System.out.println("\n--- UPDATE DOCTOR ---");
        while(true){
            Integer id = askId(scanner);
            if(hospital.doctorList().containsKey(id)){
                String name = askName(scanner);
                String roomNumber = askRoomNumber(scanner);
                String schedule = pickDoctorSchedule(scanner);
                hospital.doctorList().get(id).update(name, roomNumber, schedule);
                System.out.println("[Doctor updated successfully]");
                break;
            } else {
                System.out.println("[Doctor ID not found]");
            }
        }
    }
    public void removeDoctor(){
        if(hospital.doctorList().isEmpty()){
            System.out.println("[Action unavailable: the doctor list is empty]");
            return;
        }
        System.out.println("\n--- REMOVE DOCTOR ---");
        while(true){
            Integer id = askId(scanner);
            if(hospital.doctorList().containsKey(id)){
                hospital.doctorList().remove(id);
                System.out.println("[Doctor removed Successfully]");
                break;
            } else {
                System.out.println("[Doctor ID not found]");
            }
        }
    }
    public void displayDoctorList(){
        if(hospital.doctorList().isEmpty()){
            System.out.println("[Action unavailable: the doctor list is empty]");
            return;
        }
        int doctorCount = 1;
        System.out.println("\n--- VIEW DOCTORS ---");
        for(Doctor doctor : hospital.doctorList().values()){
            System.out.println("+ Doctor " + doctorCount);
            doctorCount++;
            doctor.displayDetails();
        }
    }
}
class AppointmentManager extends AskInput{
    private Scanner scanner;
    private Hospital hospital;

    AppointmentManager(Hospital hospital, Scanner scanner){
        this.scanner = scanner;
        this.hospital = hospital;
    }
    
    public void makeAppointment(){
        boolean anyAvailableDoctor = false;
        for (Doctor doctor : hospital.doctorList().values()) {
            if (doctor.getAvailability()) {
                anyAvailableDoctor = true;
                break;
            }
        }
        if (hospital.patientList().isEmpty() && hospital.doctorList().isEmpty()) {
            System.out.println("[Patient list and Doctor list are empty]");
            return;
        } 
        if (hospital.doctorList().isEmpty() || !anyAvailableDoctor) {
            System.out.println("[No available Doctor]");
            return;
        }
        if (hospital.patientList().isEmpty()) {
            System.out.println("[No available Patient]");
            return;
        } 
        
        System.out.println("\n--- MAKE AN APPOINTMENT ---");
        Patient chosenPatient;
        System.out.println("+ Patient List");
        for (Patient patient : hospital.patientList().values()) {
            System.out.println(patient);
        }
        while (true) {
            int patientId = askId(scanner);
            if (hospital.patientList().containsKey(patientId)) {
                chosenPatient = hospital.patientList().get(patientId);
                break;
            } else {
                System.out.println("[Patient ID not found]");
            }
        }

        Doctor chosenDoctor;
        System.out.println("+ Available Schedule");
        for (Doctor doctor : hospital.doctorList().values()) {
            if (doctor.getAvailability()) {
                System.out.println(doctor);
            }
        }
        while (true) {
            int doctorId = askId(scanner);
            if (hospital.doctorList().containsKey(doctorId)) {
                chosenDoctor = hospital.doctorList().get(doctorId);
                if (chosenDoctor.getAvailability()) {
                    chosenDoctor.setAvailability(false);
                    break;
                } else {
                    System.out.println("[Doctor " + chosenDoctor.getName() + " is not available]");
                }
            } else {
                System.out.println("[Doctor ID not found]");
            }
        }
        hospital.appointmentList().add(new Appointment(chosenDoctor, chosenPatient));
        System.out.println("[Appointment added successfully]");
    }
    public void cancelAppointment(){
        if(hospital.appointmentList().isEmpty()){
            System.out.println("[No appointment at the moment]");
            return;
        }
        System.out.println("\n--- CANCEL APPOINTMENT ---");
        int aptCounter = 1;
        for(Appointment appointment : hospital.appointmentList()){
            System.out.println("Appointment " + aptCounter++);
             appointment.displayAppointments();
        }
        while(true){
            int cancelApt = pickAppointment(scanner);
            if(cancelApt > 0 && cancelApt <= hospital.appointmentList().size()){
                Appointment apt = hospital.appointmentList().get(cancelApt - 1);
                apt.getDoctor().setAvailability(true);
                hospital.appointmentList().remove(cancelApt - 1);
                System.out.println("[Appointment cancelled successfully]");
                break;
            } else {
                System.out.println("[Appointment not found]");
            }
        }
        
    }
    public void availableSchedule(){
        boolean anyAvailable = false;
        for (Doctor doctor : hospital.doctorList().values()) {
            if (doctor.getAvailability()) {
                anyAvailable = true;
                break; 
            }
        }
        
        if (!anyAvailable){
            System.out.println("[No available schedule]");
            return;
        }
        
        System.out.println("\n--- AVAILABLE SCHEDULE ---");
        for (Doctor doctor : hospital.doctorList().values()) {
            if (doctor.getAvailability()) {
                System.out.println(doctor);
            }
        }
    }
    public void viewAppointments(){
        if(hospital.appointmentList().isEmpty()){
            System.out.println("[No appointment at the moment]");
            return;
        }
        System.out.println("\n--- VIEW APPOINTMENTS ---");
        int counter = 1;
        for(Appointment appointment : hospital.appointmentList()){
            System.out.println("+ Appointment " + counter++);
            appointment.displayAppointments();
        }
    }
}


