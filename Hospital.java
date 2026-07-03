import java.util.*;

public class Hospital {

    private ArrayList<Patient> patients=new ArrayList<>();
    private ArrayList<Staff> staffs=new ArrayList<>();
    private ArrayList<Admission> admissions=new ArrayList<>();

    private HashMap<String,Integer> wardBeds=new HashMap<>();

    public Hospital(){

        wardBeds.put("General",10);
        wardBeds.put("ICU",5);
        wardBeds.put("Emergency",8);
    }

    public void addPatient(Patient p){

        patients.add(p);
    }

    public void addStaff(Staff s){

        staffs.add(s);
    }

    public void admitPatient(Patient p,String ward){

        try{

            if(wardBeds.get(ward)==0){

                System.out.println("No Beds Available");
                return;
            }

            Admission ad=new Admission(p,ward);

            ad.admit();

            admissions.add(ad);

            wardBeds.put(ward,wardBeds.get(ward)-1);

            System.out.println("Patient Admitted");

        }

        catch(Exception e){

            System.out.println(e.getMessage());
        }

    }

    public void dischargePatient(int patientId){

        for(Admission a:admissions){

            if(a.getPatient().getPatientId()==patientId){

                try{

                    a.discharge();

                    wardBeds.put(a.getWard(),
                            wardBeds.get(a.getWard())+1);

                    System.out.println("Discharged");

                    return;

                }

                catch(Exception e){

                    System.out.println(e.getMessage());
                }
            }
        }

        System.out.println("Patient Not Found");
    }

    public void displayPatients(){

        for(Patient p:patients)
            System.out.println(p);
    }

    public void displayStaff(){

        for(Staff s:staffs)
            System.out.println(s);
    }

    public void showBeds(){

        System.out.println(wardBeds);
    }

    public ArrayList<Patient> getPatients(){

        return patients;
    }

    public ArrayList<Staff> getStaffs(){

        return staffs;
    }

    public HashMap<String,Integer> getWardBeds(){

        return new HashMap<>(wardBeds);
    }
}