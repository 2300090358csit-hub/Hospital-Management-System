public class Admission {

    private Patient patient;
    private String ward;
    private boolean admitted;

    public Admission(Patient patient,String ward){

        this.patient=patient;
        this.ward=ward;
        admitted=false;
    }

    public void admit() throws InvalidAdmissionException{

        if(admitted)
            throw new InvalidAdmissionException("Patient Already Admitted");

        admitted=true;
    }

    public void discharge() throws InvalidAdmissionException{

        if(!admitted)
            throw new InvalidAdmissionException("Patient Not Admitted");

        admitted=false;
    }

    public boolean isAdmitted(){
        return admitted;
    }

    public String getWard(){
        return ward;
    }

    public Patient getPatient(){
        return patient;
    }
}