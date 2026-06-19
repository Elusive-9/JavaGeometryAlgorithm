package mainCode;

import java.awt.Color;

import javax.swing.JToggleButton;
import javax.swing.plaf.basic.BasicButtonUI;

@SuppressWarnings("serial")
public class CustomeToggleButton extends JToggleButton {
	public CustomeToggleButton(String text) {
		super.setText(text);
		this.setUI(new BasicButtonUI());
		this.setBackground(Color.black);
		this.setForeground(Color.gray.brighter());
		this.setFocusPainted(false);
		this.setBorderPainted(false);
		this.setRolloverEnabled(true);
		this.setFont(CustomButton.BUTTONS_FONT);
	}
}