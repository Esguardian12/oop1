package oop1;

public class Tester {

	public static void main(String[] args) {
//		Shape s = new Shape();
		Rectangle r = new Rectangle();
		Rectangle r1 = new Rectangle(3, 5);
		Rectangle r2 = new Rectangle(2, 4);
		Rectangle r3 = new Rectangle(5, 7);
		Rectangle r4 = new Rectangle(3, 5);
		
		Triangle tr = new Triangle();
		Triangle tr1 = new Triangle(3, 5);
		Triangle tr2 = new Triangle(2, 4);
		Triangle tr3 = new Triangle(15, 17);
		
		Shape [] shapes = {r, r1, r2, r3, tr, tr1, tr2,tr3};
		
		for(int i = 0; i < shapes.length; i++) {
			System.out.println("\nThe height is " + shapes[i].getHeight() + " the width is "
					+ shapes[i].getWidth());
			System.out.println("\n" + shapes[i].toString());
			System.out.println("The area = " + shapes[i].getArea());
			System.out.println("The perimeter = " + shapes[i].getPerimeter());
		} 
		
		System.out.println("r1 vs tr2 " + r1.compareTo(tr2));
		System.out.println("r1 vs r2 " + r1.compareTo(r2));
		System.out.println("r1 vs r4 " + r1.compareTo(r4));
		
		System.out.println("tr2 vs r1 " + tr2.compareTo(r1));
		
	}

}
