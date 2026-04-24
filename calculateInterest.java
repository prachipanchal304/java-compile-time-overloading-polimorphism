import java.util.Scanner;
class Bank{
	void calculateInterest(double principal,double rate,double time){
		double si=(principal*rate*time)/100;
		System.out.println("simple Interest:"+si);
	}
	void calculateInterest(double principal,double rate,double time,int n){
		double ci=principal*Math.pow((1 +rate/(100*n)),n* time)-principal;
		System.out.println("compound Interest:"+ci);
	}
}
public class calculateInterest{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		Bank b=new Bank();

		System.out.println("Enter principal:");
		double p=sc.nextDouble();

		System.out.println("Enter rate:");
		double r=sc.nextDouble();

		System.out.println("Enter time:");
		double t=sc.nextDouble();

		System.out.println("Enter Number of times compounded per year:");
		int n=sc.nextInt();

		b.calculateInterest(p,r,t);
		b.calculateInterest(p,r,t,n);
	}
}