package prototype;

import java.awt.Color;

import mvc.Point;

public class TestPrototype {

	public static void main(String[] args) {
		Point p1 = new Point(10,10, Color.BLACK);
		Point p2 = new Point(20,20, Color.BLACK);
		
		LineShallow line = new LineShallow(p1, p2, Color.BLACK);
		LineShallow lineClone = line.clone(); //--> ta metoda ne postoji
		
		System.out.println(line);
		
		LineDeep line2 = new LineDeep(p1, p2, Color.BLACK);
		LineDeep lineDeep = line2.clone();
		
		System.out.println(lineDeep);

	}

}
