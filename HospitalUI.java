import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Map;

public class HospitalUI extends JFrame {

    private final Hospital hospital;
    private final JTextArea outputArea;
    private final JLabel statusLabel;

    public HospitalUI(Hospital hospital) {
        this.hospital = hospital;

        setTitle("Hospital Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        outputArea.setBackground(new Color(255, 255, 250));
        outputArea.setBorder(BorderFactory.createLineBorder(new Color(200, 206, 214)));
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);

        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        statusLabel.setForeground(new Color(80, 90, 110));

        JPanel content = new JPanel(new BorderLayout(16, 16));
        content.setBorder(new EmptyBorder(14, 14, 14, 14));
        content.setBackground(new Color(245, 248, 252));
        setContentPane(content);

        content.add(createHeaderPanel(), BorderLayout.NORTH);
        content.add(createCenterPanel(), BorderLayout.CENTER);
        content.add(createFooterPanel(), BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout(8, 8));
        header.setOpaque(false);

        JLabel title = new JLabel("Hospital Management System");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        title.setForeground(new Color(35, 47, 72));

        JLabel subtitle = new JLabel("A clean and easy-to-use hospital administration UI");
        subtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        subtitle.setForeground(new Color(95, 105, 125));

        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        header.setBorder(new EmptyBorder(0, 0, 6, 0));

        return header;
    }

    private JPanel createCenterPanel() {
        JPanel center = new JPanel(new BorderLayout(14, 14));
        center.setOpaque(false);

        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setBackground(new Color(236, 241, 246));
        leftPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 206, 214)),
                new EmptyBorder(12, 12, 12, 12)));

        JLabel actionsLabel = new JLabel("Actions");
        actionsLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        actionsLabel.setForeground(new Color(34, 49, 75));
        leftPanel.add(actionsLabel, BorderLayout.NORTH);
        leftPanel.add(createButtonPanel(), BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setOpaque(false);

        JLabel outputLabel = new JLabel("Activity Log");
        outputLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        outputLabel.setForeground(new Color(34, 49, 75));

        JScrollPane logScroll = new JScrollPane(outputArea);
        logScroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(200, 206, 214)), "Recent Activity"),
                new EmptyBorder(6, 6, 6, 6)));
        logScroll.setBackground(new Color(255, 255, 250));

        rightPanel.add(outputLabel, BorderLayout.NORTH);
        rightPanel.add(logScroll, BorderLayout.CENTER);

        center.add(leftPanel, BorderLayout.WEST);
        center.add(rightPanel, BorderLayout.CENTER);
        return center;
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(6, 0, 0, 0));

        footer.add(statusLabel, BorderLayout.WEST);
        return footer;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 10, 10));

        panel.add(createButton("Add Patient", this::addPatient));
        panel.add(createButton("Add Staff", this::addStaff));
        panel.add(createButton("Admit Patient", this::admitPatient));
        panel.add(createButton("Discharge Patient", this::dischargePatient));
        panel.add(createButton("Display Patients", this::displayPatients));
        panel.add(createButton("Display Staff", this::displayStaff));
        panel.add(createButton("Show Beds", this::showBeds));
        panel.add(createButton("Save", this::saveData));

        return panel;
    }

    private JButton createButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        button.setBackground(new Color(64, 120, 242));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(56, 102, 215)),
                new EmptyBorder(8, 12, 8, 12)));
        button.addActionListener(e -> action.run());
        return button;
    }

    private void addPatient() {
        try {
            Integer id = promptInt("Patient ID:");
            if (id == null) return;

            String name = promptText("Name:");
            if (name == null) return;

            Integer age = promptInt("Age:");
            if (age == null) return;

            String disease = promptText("Disease:");
            if (disease == null) return;

            hospital.addPatient(new Patient(id, name, age, disease));
            appendOutput("Patient added: " + name);
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void addStaff() {
        Integer id = promptInt("Staff ID:");
        if (id == null) return;

        String name = promptText("Name:");
        if (name == null) return;

        String role = promptText("Role:");
        if (role == null) return;

        hospital.addStaff(new Staff(id, name, role));
        appendOutput("Staff added: " + name + " (" + role + ")");
    }

    private void admitPatient() {
        try {
            Integer id = promptInt("Patient ID:");
            if (id == null) return;

            String name = promptText("Name:");
            if (name == null) return;

            Integer age = promptInt("Age:");
            if (age == null) return;

            String disease = promptText("Disease:");
            if (disease == null) return;

            String ward = promptText("Ward (General, ICU, Emergency):");
            if (ward == null) return;

            Patient patient = new Patient(id, name, age, disease);
            hospital.addPatient(patient);
            hospital.admitPatient(patient, ward);
            appendOutput("Admit request sent for: " + name + " to " + ward);
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void dischargePatient() {
        Integer id = promptInt("Patient ID:");
        if (id == null) return;

        hospital.dischargePatient(id);
        appendOutput("Discharge attempted for patient ID: " + id);
    }

    private void displayPatients() {
        StringBuilder builder = new StringBuilder();
        builder.append("Patients:\n");
        if (hospital.getPatients().isEmpty()) {
            builder.append("(none)\n");
        } else {
            hospital.getPatients().forEach(p -> builder.append(p).append("\n"));
        }
        appendOutput(builder.toString());
    }

    private void displayStaff() {
        StringBuilder builder = new StringBuilder();
        builder.append("Staff:\n");
        if (hospital.getStaffs().isEmpty()) {
            builder.append("(none)\n");
        } else {
            hospital.getStaffs().forEach(s -> builder.append(s).append("\n"));
        }
        appendOutput(builder.toString());
    }

    private void showBeds() {
        StringBuilder builder = new StringBuilder();
        builder.append("Ward Beds:\n");
        for (Map.Entry<String, Integer> entry : hospital.getWardBeds().entrySet()) {
            builder.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        appendOutput(builder.toString());
    }

    private void saveData() {
        FileManager.savePatients(hospital);
        appendOutput("Patients saved.");
    }

    private Integer promptInt(String prompt) {
        String result = JOptionPane.showInputDialog(this, prompt);
        if (result == null || result.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(result.trim());
        } catch (NumberFormatException ex) {
            showError("Please enter a valid integer.");
            return null;
        }
    }

    private String promptText(String prompt) {
        String result = JOptionPane.showInputDialog(this, prompt);
        if (result == null || result.trim().isEmpty()) {
            return null;
        }
        return result.trim();
    }

    private void appendOutput(String text) {
        outputArea.append(text + "\n\n");
        outputArea.setCaretPosition(outputArea.getDocument().getLength());
        statusLabel.setText("Last action: " + text.replaceAll("\n", " ").trim());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
