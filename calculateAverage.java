import java.util.Scanner;
class Student{
	void calculateAverage(int m1,int m2){
		System.out.println("Average:"+((m1+m2)/2.0));
	}
	void calculateAverage(int m1,int m2,int m3){
		System.out.println("Average:"+((m1+m2+m3)/3.0));
	}
	void calculateAverage(int m1,int m2,int m3,int m4){
		System.out.println("Average:"+((m1+m2+m3+m4)/4.0));
	}
}
public class calculateAverage{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		Student s=new Student();

		System.out.println("Enter 4 subject marks:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();

		s.calculateAverage(a,b);
		s.calculateAverage(a,b,c);
		s.calculateAverage(a,b,c,d);
	}
}