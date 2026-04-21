package ui_event_handler;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JTextArea;
import javax.swing.JTextField;

public class BookAppointmentSymptom extends KeyAdapter {
	public void keyTyped(KeyEvent e) {
		    JTextArea area = (JTextArea) e.getSource();
		    if (area.getText().length() >= 200) {
		        e.consume();  // it stops after typing 20 characters
		        System.out.println("Character limit reached");
        }
	}
}
