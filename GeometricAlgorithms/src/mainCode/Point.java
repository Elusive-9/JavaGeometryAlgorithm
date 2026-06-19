package mainCode;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;

public class Point {
	static Graphics2D g2;
	static float zoom = 0.3f;
	static int pointSize = 20;
	
	private float x, y;
	private Color color = Color.gray;
	
	public Point(float x, float y) {
		this.x = x;
		this.y = y;
	}

	public Point(float x, float y, Color color) {
		this.x = x;
		this.y = y;
		this.color = color;
	}
	
	static Point findPointWithDeCasteljau(ArrayList<Point> points, float parameter) {
		ArrayList<Point> resultsArray = new ArrayList<>(points);
		float diffParam = 1.0f - parameter;
		
		while (resultsArray.size() > 1) {
			ArrayList<Point> tempArray = new ArrayList<>();
			
			for (int i = 1; i < resultsArray.size(); i++) {
				float calcX = resultsArray.get(i - 1).x * diffParam + resultsArray.get(i).x * parameter;
				float calcY = resultsArray.get(i - 1).y * diffParam + resultsArray.get(i).y * parameter;
				
				tempArray.add(new Point(calcX, calcY, Color.yellow));
			}
			
			resultsArray = tempArray;
		}
		
		return resultsArray.get(0);
	}
	
	static int transformCoords(boolean transformX, float coords) {
		int transformed = 0;
		
		if (transformX) {
			int centerX = AppPanel.width / 2;
			transformed = (int) (centerX + coords * centerX * zoom);
		} else {
			int centerY = AppPanel.height / 2;
			transformed = (int) (centerY - coords * centerY * zoom);
		}
		
		return transformed;
	}
	
	int getX() {
		return transformCoords(true, this.x);
	}

	int getY() {
		return transformCoords(false, this.y);
	}

	void movePoint(int x, int y) {
		this.x = (x - AppPanel.width / 2f) / (AppPanel.width / 2f) / Point.zoom;
        this.y = -( y - AppPanel.height / 2f) / (AppPanel.height / 2f) / Point.zoom;
	}
	
	static void zoomScreen(boolean in) {
		if (in) {
			if (zoom < 1.0f) {
				zoom += 0.1f;
			}
		} else {
			if (zoom > 0.2f) {
				zoom -= 0.1f;
			}
		}
	}

	public void setColor(Color color) {
		this.color = color;
	}
	
	void drawCoords() {
		pointSize = Math.min((int)(20 / Point.zoom), 10);
		g2.setColor(color);
		g2.fillOval(getX() - pointSize / 2, getY() - pointSize / 2, pointSize, pointSize);
		g2.setFont(new Font(Font.MONOSPACED, Font.BOLD, pointSize * 2));
		g2.setColor(Color.white);
		g2.drawString(String.format("[%.0f:%.0f]", this.x * 10.0f, this.y * 10.0f), this.getX() + 10, this.getY() + 5);
	}
	
	void draw() {
		pointSize = Math.min((int)(20 / Point.zoom), 10);
		g2.setColor(color);
		g2.fillOval(getX() - pointSize / 2, getY() - pointSize / 2, pointSize, pointSize);
	}
}