import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args){
        Hospital hospital = new Hospital();

        SwingUtilities.invokeLater(() -> {
            HospitalUI ui = new HospitalUI(hospital);
            ui.setVisible(true);
        });
    }
}