package oop1;

public abstract class Shape implements Measurable, Comparable<Shape>{
	
//	public abstract int getArea();
//	public abstract int getPerimeter();
	
	private int height, width;
	
	public Shape() {
		height = 0;
		width = 0;
	}
	
	public Shape(int height, int width) {
		this.height = height;
		this.width = width;
	}
	
	public int getHeight() {
		return height;
	}
	
	public int getWidth() {
		return width;
	}
	
	public void setHeight(int ht) {
		height = ht;
	}
	
	public void setWeight(int width) {
		this.width = width;
	}
	
	@Override
	public boolean equals(Object o) {
		if(o instanceof Shape) {
			Shape s = (Shape)o;
			if(this.height == s.height && this.width == s.width) {
				return true;
			}
		}
		return false;
	}
	
	@Override
	public String toString() {
		return "Shape: height =" + height + ", width =" + width;
	}

}
