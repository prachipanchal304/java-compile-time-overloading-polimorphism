import java.util.Scanner;
class Employee{
	void calculateSalary(double basic){
		System.out.println("Salary:"+basic);
	}
	void calculateSalary(double basic,double bonus){
		System.out.println("Salary with bonus:"+(basic+bonus));
	}
	void calculateSalary(double basic,double bonus,double deducation){
		System.out.println("Final Salary:"+(basic+bonus-deducation));
	}
}
public class calculateSalary{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		Employee e=new Employee();

		System.out.println("Enter basic Salary:");
		double basic=sc.nextDouble();

		System.out.println("Enter bonus:");
		double bonus=sc.nextDouble();

		System.out.println("Enter deducation:");
		double deducation=sc.nextDouble();

		e.calculateSalary(basic);
		e.calculateSalary(basic,bonus);
		e.calculateSalary(basic,bonus,deducation);
	}
}