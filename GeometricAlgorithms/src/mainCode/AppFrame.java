package mainCode;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class AppFrame extends JFrame {
	static AppPanel panel;
	static MenuPanel menuPanel;
	
	private static JPanel wrapper = new JPanel(new BorderLayout());
	private static final String APP_TITLE = "De Casteljau's algorithm [version 0.1.2]";

	public AppFrame() {
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		panel = new AppPanel();
		menuPanel = new MenuPanel();
		
		this.setTitle(APP_TITLE);
		this.setSize(screenSize.getSize().width, screenSize.getSize().height);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setResizable(true);
		this.setLocationRelativeTo(null);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setLayout(new BorderLayout());
		wrapper.setLayout(new BorderLayout());
		wrapper.add(menuPanel, BorderLayout.NORTH);
		wrapper.setBackground(Color.darkGray);
		wrapper.setPreferredSize(new Dimension(200, AppPanel.height));
		this.add(wrapper, BorderLayout.WEST);
		this.add(panel, BorderLayout.CENTER);
		this.setVisible(true);
	}
}