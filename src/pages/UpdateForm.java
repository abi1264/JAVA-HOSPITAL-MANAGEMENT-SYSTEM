package pages;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import database_part.DataBase_Connection;

public class UpdateForm extends JFrame {
    Connection conn;
    String email;
    JTextField dateField;
    JTextField departmentField;
    JTextField doctorField;
    JTextArea symptomField;
    JButton updateBtn;
    //The Constructor receives prefilled data
    public UpdateForm(String email, String dbDate, String dbDepartment, String dbDoctor, String dbSymptom) {
        this.email = email;
        setTitle("Update Appointment");
        setSize(900,750);
        setLayout(new FlowLayout(FlowLayout.CENTER));
        setLocation(300,40);
        dateField = new JTextField(dbDate);
        departmentField = new JTextField(dbDepartment);
        doctorField = new JTextField(dbDoctor);
        symptomField = new JTextArea(dbSymptom);
        symptomField.setPreferredSize(new Dimension(200, 100));
        dateField.setEditable(false);
        departmentField.setEditable(false);
        doctorField.setEditable(false);
        updateBtn = new JButton("Update");
        add(new JLabel("Date:"));
        add(dateField);
        add(new JLabel("Department:"));
        add(departmentField);
        add(new JLabel("Doctor:"));
        add(doctorField);
        add(new JLabel("Symptom:"));
        add(symptomField);
        add(updateBtn);
        try {
            conn = new DataBase_Connection().getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        updateBtn.addActionListener(e -> updateData());
        setVisible(true);
    }
    //UPDATE latest record
    void updateData() {
        try {
            String sql = "UPDATE appointment SET symptom=? " +
                         "WHERE id = (SELECT * FROM (SELECT MAX(id) FROM appointment WHERE user_email=?) AS temp)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, symptomField.getText());
            ps.setString(2, email);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Updated Successfully");
            this.dispose(); // close form after update
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}