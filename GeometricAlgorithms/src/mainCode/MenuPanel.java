package mainCode;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;

@SuppressWarnings("serial")
public class MenuPanel extends JPanel {
	static boolean togglePoint = true;
	
	static final Font LABELS_FONT = new Font("Arial", Font.PLAIN, 26);
	
	private static JLabel zoomLbl = new JLabel(String.format("ZOOM %.2fx", Point.zoom * 2.0f));
	private static JLabel addPointLbl = new JLabel("POINTS");
	private static JLabel stepsLbl = new JLabel(String.format("STEPS %.0f", AppPanel.parameter));
	
	private static JSlider parameterSlider = new JSlider(2, 300, (int)AppPanel.parameter);
	
	private static CustomButton zoomInBtn = new CustomButton("ZOOM-IN");
	private static CustomButton zoomOutBtn = new CustomButton("ZOOM-OUT");
	
	private static CustomeToggleButton addPointBtn = new CustomeToggleButton("ADD | REMOVE");
	
	public MenuPanel() {
		this.setLayout(new GridBagLayout());
		this.setBackground(Color.darkGray);
		
		setLabelStyle(zoomLbl);
		setLabelStyle(addPointLbl);
		setLabelStyle(stepsLbl);
		setSliderStyle(parameterSlider);
		setButtonSize(zoomInBtn);
		setButtonSize(zoomOutBtn);
		setButtonSize(addPointBtn);
		handleButtonsLogic();
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.gridy = 0;
		this.add(stepsLbl, gbc);
		gbc.gridy = 1;
		this.add(parameterSlider, gbc);
		gbc.gridy = 2;
		this.add(addPointLbl, gbc);
		gbc.gridy = 3;
		this.add(addPointBtn, gbc);
		gbc.gridy = 4;
		this.add(zoomLbl, gbc);
		gbc.gridy = 5;
		this.add(zoomInBtn, gbc);
		gbc.gridy = 6;
		this.add(zoomOutBtn, gbc);
	}
	
	@SuppressWarnings("unused")
	private static void handleButtonsLogic() {
		addPointBtn.addActionListener(e -> {
		    if (addPointBtn.isSelected()) {
		        addPointBtn.setText("MOVE");
		        togglePoint = false;
		    } else {
		        addPointBtn.setText("ADD | REMOVE");
		        togglePoint = true;
		    }
		});
		
		zoomInBtn.addActionListener(e -> {
	        Point.zoomScreen(true);
	        zoomLbl.setText(String.format("ZOOM %.2fx", Point.zoom * 2.0f));
	        AppFrame.panel.repaint();
	    });
		
		zoomOutBtn.addActionListener(e -> {
	        Point.zoomScreen(false);
	        zoomLbl.setText(String.format("ZOOM %.2fx", Point.zoom * 2.0f));
	        AppFrame.panel.repaint();
	    });
		
		parameterSlider.addChangeListener(e -> {
		    AppPanel.parameter = parameterSlider.getValue();
		    stepsLbl.setText(String.format("STEPS %.0f", AppPanel.parameter));
		    AppFrame.panel.repaint();
		});
	}
	
	private static void setLabelStyle(JLabel lbl) {
		lbl.setFont(LABELS_FONT);
		lbl.setForeground(Color.gray.brighter());
		lbl.setBackground(Color.gray.darker());
		lbl.setOpaque(true);
		lbl.setPreferredSize(new Dimension(200, 40));
		lbl.setMaximumSize(new Dimension(200, 40));
		lbl.setMinimumSize(new Dimension(200, 40));
	}
	
	private static void setButtonSize(CustomButton button) {
		button.setPreferredSize(new Dimension(200, 40));
		button.setMaximumSize(new Dimension(200, 40));
		button.setMinimumSize(new Dimension(200, 40));
	}
	
	private static void setButtonSize(CustomeToggleButton button) {
		button.setPreferredSize(new Dimension(200, 40));
		button.setMaximumSize(new Dimension(200, 40));
		button.setMinimumSize(new Dimension(200, 40));
	}
	
	private static void setSliderStyle(JSlider slider) {
		slider.setPreferredSize(new Dimension(200, 40));
		slider.setMaximumSize(new Dimension(200, 40));
		slider.setMinimumSize(new Dimension(200, 40));
		slider.setBackground(Color.darkGray);
	}
}