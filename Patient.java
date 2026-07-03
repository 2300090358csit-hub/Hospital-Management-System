import java.io.Serializable;

public class Patient implements Serializable {

    private int patientId;
    private String name;
    private int age;
    private String disease;

    public Patient(int patientId,String name,int age,String disease){

        if(age<=0)
            throw new IllegalArgumentException("Invalid Age");

        this.patientId=patientId;
        this.name=name;
        this.age=age;
        this.disease=disease;
    }

    public int getPatientId(){
        return patientId;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getDisease(){
        return disease;
    }

    @Override
    public String toString(){

        return patientId+" "
                +name+" "
                +age+" "
                +disease;
    }

}