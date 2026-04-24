import java.util.Scanner;
class Area{
	//Rectangle
	void calculateArea(double length,double width){
		System.out.println("Area of Rectangle:"+(length*width));
	}
	//Square
	void calculateArea(double side){
		System.out.println("Area of Square:"+(side*side));
	}
	//circle
	void calculateArea(double radius,boolean isCircle){
		System.out.println("Area of circle:"+(3.14*radius*radius));
	}
}
public class calculateArea{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		Area a=new Area();

		System.out.println("Enter length and width:");
		double l=sc.nextDouble();
		double w=sc.nextDouble();

		System.out.println("Enter side:");
		double s=sc.nextDouble();

		System.out.println("Enter radius:");
		double r=sc.nextDouble();

		a.calculateArea(l,w);
		a.calculateArea(s);
		a.calculateArea(r,true);
	}
}