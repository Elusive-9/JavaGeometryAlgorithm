package mainCode;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

@SuppressWarnings("serial")
public class AppPanel extends JPanel {
	static int width = 0;
	static int height = 0;
	static float parameter = 30.0f;
	
	private static int halvedWidth = 0;
	private static int halvedHeight = 0;
	private static Point draggedPoint = null;
	private static ArrayList<Point> points;

	public AppPanel() {
		points = new ArrayList<Point>();
		this.setBackground(Color.gray.darker());
		handleMouseLogic();
	}

	private void handleMouseLogic() {
		addMouseListener(new MouseAdapter() {
			boolean isMouseHeld = false;

			@Override
			public void mousePressed(MouseEvent e) {
				if (SwingUtilities.isLeftMouseButton(e) && !SwingUtilities.isRightMouseButton(e)) {
					if (MenuPanel.togglePoint) {
						addPoint(e);
					} else {
						isMouseHeld = true;
						draggedPoint = findPointNear(e.getX(), e.getY());
						if (draggedPoint != null) {
							draggedPoint.setColor(Color.green.brighter());
						}

					}
					repaint();
				} else if (SwingUtilities.isRightMouseButton(e) && !SwingUtilities.isLeftMouseButton(e)) {
					if (MenuPanel.togglePoint) {
						removePoint(e);
					}
				}
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				if (SwingUtilities.isLeftMouseButton(e)) {
					if (!MenuPanel.togglePoint) {
						if (isMouseHeld) {
							if (draggedPoint != null) {
								draggedPoint.setColor(Color.red);
								draggedPoint = null;
								repaint();
							}
	
							isMouseHeld = false;
						}
					}
				}
			}
		});

		addMouseMotionListener(new MouseAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				if (draggedPoint != null) {
					draggedPoint.movePoint(e.getX(), e.getY());
					repaint();
				}
			}
		});
	}
	
	private static void printGrid(Graphics2D g2) {
		g2.setColor(Color.black.brighter());
		float step = 0.1f;

		for (float x = -10f; x <= 10f; x += step) {
			int screenX = Point.transformCoords(true, x);
			g2.drawLine(screenX, 0, screenX, height);
		}

		for (float y = -10f; y <= 10f; y += step) {
			int screenY = Point.transformCoords(false, y);
			g2.drawLine(0, screenY, width, screenY);
		}
	}

	private void addPoint(MouseEvent e) {
		Point resPoint = new Point(0, 0, Color.red);
		resPoint.movePoint(e.getX(), e.getY());
		points.add(resPoint);
	}

	private void removePoint(MouseEvent e) {
		if (points.size() > 0) {
			Point target = findPointNear(e.getX(), e.getY());

			if (target != null) {
				points.remove(target);
			}
			repaint();
		}
	}

	private static Point findPointNear(int mouseX, int mouseY) {
		for (Point point : AppPanel.points) {
			int xDiff = point.getX() - mouseX;
			int yDiff = point.getY() - mouseY;

			if (xDiff * xDiff + yDiff * yDiff <= Point.pointSize * Point.pointSize * 2) {
				return point;
			}
		}

		return null;
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		width = getWidth();
		halvedWidth = width / 2;
		height = getHeight();
		halvedHeight = height / 2;
		super.paintComponent(g);

		Graphics2D g2 = (Graphics2D) g;
		printGrid(g2);
		Point.g2 = g2;

		g2.setColor(Color.magenta);
		g2.setStroke(new BasicStroke(0.25f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		g2.drawLine(0, halvedHeight, width, halvedHeight);
		g2.drawLine(halvedWidth, 0, halvedWidth, height);

		g2.setColor(Color.orange);
		if (points.size() > 0) {
			if (points.size() > 1) {
				for (int i = 1; i < points.size(); i++) {
					g2.drawLine(points.get(i - 1).getX(), points.get(i - 1).getY(), points.get(i).getX(),
							points.get(i).getY());
				}
			}
			
			if (points.size() > 2) {
				for (int i = 0; i <= parameter; i++) {
					float t = i / (float) parameter;
					Point found = Point.findPointWithDeCasteljau(points, t);
					found.draw();
				}
			}
			
			for (Point point : points) {
				point.drawCoords();
			}
		}
	}
}