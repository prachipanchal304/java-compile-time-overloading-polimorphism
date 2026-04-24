import java.util.Scanner;
class Shopping{
	void calculateBill(double price){
		System.out.println("Total Bill:"+price);
	}
	void calculateBill(double price,int quantity){
		System.out.println("Total Bill:"+(price*quantity));
	}
	void calculateBill(double price,int quantity,double discount){
		double total=price*quantity;
		total=total-(total*discount/100);
		System.out.println("discounted Bill:"+total);
	}
}
public class calculateBill{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		Shopping shop=new Shopping();

		System.out.println("Enter price:");
		double price=sc.nextDouble();

		System.out.println("Enter quantity:");
		int qty=sc.nextInt();

		System.out.println("Enter discount %:");
		double discount=sc.nextDouble();

		shop.calculateBill(price);
		shop.calculateBill(price,qty);
		shop.calculateBill(price,qty,discount);
	}
}