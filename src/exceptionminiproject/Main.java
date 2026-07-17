package exceptionminiproject;
import java.util.Scanner;



class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String message ){
		super(message);
		
		
	}
	
}
public class Main{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		try {
			int balance=10000;
			System.out.println("Enter your name : ");
			String name =scan.nextLine();
			System.out.println("Enter account number :");
			int account =scan.nextInt();
			System.out.println("Enter withdrawal amoount: ");
			int withdrawalamount=scan.nextInt();
			
			if (withdrawalamount<=0 ) {
				throw new InsufficientBalanceException("withdrwal amount is must be greater than 0");
				
				
			}
			if(withdrawalamount>balance) {
				throw new InsufficientBalanceException("insufficient balance");
				
				
			}
			else {
				System.out.println("Transaction successfull");
				System.out.println("Account holder name :"+name);
				System.out.println("Account Number :"+account);
				System.out.println("Withdrawal amount:" +withdrawalamount);
				System.out.println("Remaining Balance:"+(balance - withdrawalamount));
			}
			
			
			}
		catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Thank you for using BLACK HOLE Bank ATM");
			
		}
		scan.close();
	}
}




