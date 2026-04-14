package oop1;

public class Rectangle extends Shape {

	public Rectangle() {
		super();
	}
	
	public Rectangle(int h, int w) {
		super(h, w);
	}
	
	@Override
	public int getArea() {
		return ( getWidth() * getHeight());
	}
	
	@Override
	public int getPerimeter() {
		return ( ( 2 * getWidth()) + (2 * getHeight()));
	}
	
	@Override
	public int compareTo(Shape o) {
		if(this.getPerimeter() > o.getPerimeter()) {
			return -1;
		}
		else if(this.getPerimeter() < o.getPerimeter()) {
			return -1;
		}
		return 0;
	}
}
