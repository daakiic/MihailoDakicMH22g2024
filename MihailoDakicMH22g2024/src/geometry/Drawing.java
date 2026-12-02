package geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Drawing extends JPanel {

	public static void main(String[] args) {
		Drawing drawing = new Drawing();

		JFrame frame = new JFrame();
		frame.setSize(1600, 1200);
		frame.setLocationRelativeTo(null);
		frame.setContentPane(drawing);
		frame.setVisible(true);
	}

	public void paint(Graphics g) {

		ArrayList<Shape> shapes = new ArrayList<Shape>();

		Point p = new Point(300, 300);
		Line l = new Line(new Point(600, 400), new Point(100, 200));
		Rectangle r = new Rectangle(new Point(270, 800), 540, 280);
		Circle c = new Circle(50, new Point(270, 800));
		Donut d = new Donut(new Point(850, 450), 250, 125);

//		g.setColor(Color.RED);
//		p.draw(g);
//		l.draw(g);
//		g.setColor(Color.BLACK);
//		r.draw(g);
//		c.draw(g);
//		g.setColor(Color.BLUE);
//		d.draw(g);

		shapes.add(p);
		shapes.add(l);
		shapes.add(r);
		shapes.add(c);
		shapes.add(d);

//		for (Shape s : shapes) {
//			s.draw(g);
////			ovde nisu dostupne metode poput area, distance... 
////			samo one koje su u shape
//		}
//		
//		g.setColor(Color.RED);
//		Iterator<Shape> it = shapes.iterator();
//		while(it.hasNext()) {
//			Shape selectedE1 = it.next();
//			selectedE1.moveBy(30, 30);
//			selectedE1.draw(g);
//		}
		
		
		shapes.get(2).draw(g); // treci element
		shapes.get(shapes.size()-1).draw(g); // poslednji element
		shapes.remove(1);
		shapes.get(1).draw(g);
		shapes.get(3).draw(g);
		Line ln = new Line(new Point(800, 200), new Point(600, 1000));
		shapes.add(3, ln);
		
		for (Shape s : shapes) {
		    if (s instanceof Circle) {
		        Circle krug = (Circle) s;
		        krug.draw(g);
		    }
		}
		
		for (Shape s : shapes) {
		    if (s instanceof Rectangle || s instanceof Circle || s instanceof Donut) {
		        Shape oblik = (Shape) s;
		        oblik.draw(g);
		    }
		}
		
		

	}
}
