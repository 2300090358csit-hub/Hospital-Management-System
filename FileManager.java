import java.io.*;

public class FileManager {

    public static void savePatients(Hospital hospital){

        try{

            ObjectOutputStream out=
                    new ObjectOutputStream(
                    new FileOutputStream("patients.txt"));

            out.writeObject(hospital.getPatients());

            out.close();

            System.out.println("Saved Successfully");

        }

        catch(Exception e){

            System.out.println(e);
        }

    }

}