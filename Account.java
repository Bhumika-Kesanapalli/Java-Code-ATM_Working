package atm;
import java.text.DecimalFormat;
import java.util.Scanner;
public class Account {
	Scanner input=new Scanner(System.in);
	DecimalFormat money=new DecimalFormat("'$'###,##0.00");
	
	public int setCustomerNumber(int customerNumber) {
		this.customerNumber=customerNumber;
		return customerNumber;	
	}
	public int getCustomerNumber() {
		return customerNumber;
	}
	
	public int setPinNumber(int pinNumber) {
		this.pinNumber=pinNumber;
		return pinNumber;	
	}
	public int getPinNumber() {
		return pinNumber;
	}
	public double getCheckingBalance() {
		return checkingBalance;
	}
	public double getSavingBalance() {
		return savingBalance;
	}
	public double calCheckingWithDraw(double amount) {
		checkingBalance=(checkingBalance - amount);
		return checkingBalance;
	}
	public double calSavingWithDraw(double amount) {
		savingBalance=(savingBalance - amount);
		return savingBalance;
	}
	public double calCheckingDeposit(double amount) {
		checkingBalance=(checkingBalance+amount);
		return checkingBalance;
	}
	public double calSavingDeposit(double amount) {
		savingBalance=(savingBalance+amount);
		return savingBalance;
	}
	public void getCheckingWithDrawInput() {
		System.out.println("Checking Account Balance: "+money.format(checkingBalance));
		System.out.println("Amount you want to withdraw from checking Account: ");
		double amount=input.nextDouble();
		if((checkingBalance - amount)>=0) {
			calCheckingWithDraw(amount);
			System.out.println("new Checking Account balance: "+money.format(checkingBalance));
		}else {
			System.out.println("Balance cannot be Negative."+"\n");
		}
	}
	public void getSavingWithDrawInput() {
		System.out.println("Saving Account Balance: "+money.format(savingBalance));
		System.out.println("Amount you want to withdraw from saving Account: ");
		double amount=input.nextDouble();
		if((savingBalance - amount)>=0) {
			calSavingWithDraw(amount);
			System.out.println("new Checking Account balance: "+money.format(savingBalance));
		}else {
			System.out.println("Balance cannot be Negative."+"\n");
		}
	}
	public void getCheckingDepositInput() {
		System.out.println("Checking Account Balance: "+money.format(checkingBalance));
		System.out.println("Amount you want to deposit into checking Account: ");

		double amount=input.nextDouble();
		if((checkingBalance+amount)>=0) {
			calCheckingDeposit(amount);
			System.out.println("new Checking Account balance: "+money.format(checkingBalance));
		}else {
			System.out.println("Balance cannot be Negative."+"\n");
		}
	}
	public void getSavingDepositInput() {
		System.out.println("Saving Account Balance: "+money.format(savingBalance));
		System.out.println("Amount you want to withdraw from saving Account: ");
		double amount=input.nextDouble();
		if((savingBalance+amount)>=0) {
			calSavingDeposit(amount);
			System.out.println("new Checking Account balance: "+money.format(savingBalance));
		}else {
			System.out.println("Balance cannot be Negative."+"\n");
		}
	}
	private int customerNumber;
	private int pinNumber;
	private double checkingBalance=0;
	private double savingBalance=0;

}
