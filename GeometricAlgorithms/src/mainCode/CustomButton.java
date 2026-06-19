package mainCode;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.plaf.basic.BasicButtonUI;

@SuppressWarnings("serial")
public class CustomButton extends JButton {
	static final Font BUTTONS_FONT = new Font("Arial", Font.PLAIN, 20);
	
	@SuppressWarnings("unused")
	public CustomButton(String text) {
		super.setText(text);
		this.setUI(new BasicButtonUI());
		this.setBackground(Color.black);
		this.setForeground(Color.gray);
		this.setFocusPainted(false);
		this.setBorderPainted(false);
		this.setRolloverEnabled(true);
		this.setFont(BUTTONS_FONT);
		this.getModel().addChangeListener(e -> {
		    if (this.getModel().isPressed()) {
		    	this.setBackground(Color.gray.darker());
		    } else if (this.getModel().isRollover()) {
		    	this.setBackground(Color.gray.brighter());
		    } else {
		    	this.setBackground(Color.black);
		    }
		});
	}
}