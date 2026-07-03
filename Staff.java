import java.io.Serializable;

public class Staff implements Serializable{

    private int staffId;
    private String name;
    private String role;

    public Staff(int staffId,String name,String role){

        this.staffId=staffId;
        this.name=name;
        this.role=role;
    }

    @Override
    public String toString(){

        return staffId+" "
                +name+" "
                +role;
    }
}