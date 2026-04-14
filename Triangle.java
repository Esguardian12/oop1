package oop1;

public class Triangle extends Shape{

	public Triangle() {
		super();
	}
	
	public Triangle(int h, int w) {
		super(w, h);
	}
	
	@Override
	public int getArea() {
		return (int) ((getHeight() * getWidth())/2.0); //truncating when casting but ok
	}
	
	@Override
	public int getPerimeter() {
		return (getHeight() + getWidth() + (int)calcHyp()); //a + b + c
		//w + h + hyp
	}
	
	private double calcHyp() {
		//h^2 + w^2 = c^2  return sqrt c
		return Math.sqrt(Math.pow(getHeight(),2) + Math.pow(getWidth(),2));
	}
	
	@Override
	public int compareTo(Shape o) {
		if(this.getPerimeter() < o.getPerimeter()) {
			return -1;
		}
		else if(this.getPerimeter() < o.getPerimeter()) {
			return 1;
		}
		return 0;
	}
	
	@Override
	public String toString() {
//		return "Triangle: base=" + getWidth()+ ", height =" + getHeight() + ","+ "hyp =" + calcHyp();
		return String.format("Triangle: base = 2%d, height = %2d, hyp = %.2f", getWidth(), getHeight(), calcHyp());
				
	}
	
}
