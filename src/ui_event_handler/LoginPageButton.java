package ui_event_handler;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginPageButton extends MouseAdapter{
	public void mousePressed(MouseEvent e) {
		Component c=(Component)e.getSource();
		Font f=new Font("Arial",Font.BOLD,16);
		c.setFont(f);
		c.setForeground(Color.BLUE);
	}
	public void mouseReleased(MouseEvent e) {
		Component c=(Component)e.getSource();
		c.setForeground(Color.cyan);
	}
}
