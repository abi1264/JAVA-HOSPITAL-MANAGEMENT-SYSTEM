package ui_event_handler;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UserDashBoardEvent1 extends MouseAdapter {
	public void mouseEntered(MouseEvent e) {
		Component c=(Component)e.getSource();
		c.setForeground(Color.RED);
	}
	public void mouseExited(MouseEvent e) {
		Component c=(Component)e.getSource();
		c.setForeground(Color.BLUE);
	}
}


