package prototype;

import java.awt.Color;
import java.awt.Graphics;

import mvc.Point;
import mvc.Shape;

//2. način prototype obrasca
public class LineDeep extends Shape {
	private Point startPoint = new Point();
	private Point endPoint = new Point();
	private Color color;
	
	public LineDeep() {
		
	}
	
	
	public LineDeep(Point startPoint, Point endPoint, Color color) {
		this.startPoint = startPoint;
		this.endPoint = endPoint;
		this.color = color;
	}

	public void draw(Graphics g) {
		g.drawLine(startPoint.getX(), startPoint.getY(), endPoint.getX(), endPoint.getY());
		g.setColor(color);
		
	}


	public Point getStartPoint() {
		return startPoint;
	}


	public void setStartPoint(Point startPoint) {
		this.startPoint = startPoint;
	}


	public Point getEndPoint() {
		return endPoint;
	}


	public void setEndPoint(Point endPoint) {
		this.endPoint = endPoint;
	}


	public Color getColor() {
		return color;
	}


	public void setColor(Color color) {
		this.color = color;
	}
	
	public LineDeep clone() {
		LineDeep line = new LineDeep();
		
		line.getStartPoint().setX(this.getStartPoint().getX());
		line.getStartPoint().setY(this.getStartPoint().getY());
		
		line.getEndPoint().setX(this.getEndPoint().getX());
		line.getEndPoint().setY(this.getEndPoint().getY());
		
		line.setColor(this.getColor());
		
		return line;
		
	}


	@Override
	public String toString() {
		return "LineDeep [startPoint=" + startPoint + ", endPoint=" + endPoint + ", color=" + color + "]";
	}
	
	
	
}
