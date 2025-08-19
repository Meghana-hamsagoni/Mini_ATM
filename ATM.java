package Day3;
import java.util.Scanner;
public class ATM {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Select the options");
		System.out.println(" 1 Check Balance");
		System.out.println(" 2 Withdraw Money");
		System.out.println(" 3 Deposit Money");
		System.out.println(" 4 Exit");
		int balance=10000;
		int options=sc.nextInt();
		switch(options) {
		case 1:
		       System.out.println("Your Total Balance :" + " "+ balance);
		       break;
		case 2:
			   System.out.println("Enter withdraw amount:");
		       int withdraw= sc.nextInt();
		       if( withdraw>0 && withdraw<=balance) {
			       balance-=withdraw;
		       }else
			       System.out.println("Insufficient Balance");
		           System.out.println("Your Total Balance :" + " "+ balance);
		           break;
		case 3:
			   System.out.println("Enter Deposit Amount:");
		       int deposit=sc.nextInt();
		       if(deposit>0) {
		       balance+=deposit;
		       System.out.println("Your Total Balance :" + " "+ balance);
		       }else
		    	   System.out.println("Invalid Deposit Amount");
		       break;
		case 4:
		       System.out.println("Thank You!!");
		       break;
		default:
			System.out.println("Invalid options.Please select between 1-4");
		}
		sc.close();
	}
}
