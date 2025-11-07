package atm;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;
import java.util.Map.Entry;
public class OptionMenu extends Account{
	Scanner sc=new Scanner(System.in);
	DecimalFormat money=new DecimalFormat("'$'###,##0.00");
	HashMap<Integer,Integer>data=new HashMap<>();
	public void getLogin() throws IOException{
		int x=1;
		do {
			try {
				data.put(998549, 3796);
				data.put(938148,1330);
				System.out.println("Welcome to the ATM Project!");
				
				System.out.println("Enter Your Customer Number: ");
				setCustomerNumber(sc.nextInt());
				
				System.out.println("Enter your Pin Number: ");
				setPinNumber(sc.nextInt());		
			}
			catch(Exception e) {
				System.out.println("\n"+"Invalid character(s).Only numbers."+"\n");
				x=2;
			
			}
			boolean loginSuccess = false;

			for (Map.Entry<Integer, Integer> entry : data.entrySet()) {
			    if (entry.getKey() == getCustomerNumber() && entry.getValue() == getPinNumber()) {
			        loginSuccess = true;
			        getAccountType();
			        break;
			    }
			}

			if (!loginSuccess) {
			    System.out.println("\nWrong Customer Number or Pin Number.\n");
			}

			
		}while(x==1);
	}
	public void getAccountType() {
		System.out.println("Select thr Account you want to access: ");
		System.out.println("Type 1- Checking an Account");
		System.out.println("Type 2- Saving Account");
		System.out.println("Type 3- Exit");
		System.out.println("Choice: ");
		selection =sc.nextInt();
		switch(selection) {
		case 1:
			getChecking();
			break;
		case 2:
			getSaving();
			break;
		case 3:
			System.out.println("Thank You for Using this ATM....");
			break;
		default:
			System.out.println("\n"+"Invalid Choice."+"\n");
			getAccountType();
		
		}
		
	}
	public void getChecking() {
		System.out.println("Checking An Account");
		System.out.println("Type 1- View Balance");
		System.out.println("Type 2 - WithDraw Funds");
		System.out.println("Type 3 - Deposit funds");
		System.out.println("Type 4 - Exit");
		System.out.println("Choice: ");
		
		selection=sc.nextInt();
		switch(selection) {
		case 1:
			System.out.println("Checking Account Balance: " + money.format(getCheckingBalance()));
			getAccountType();
			break;
		case 2:
			getCheckingWithDrawInput();
			getAccountType();
			break;
		case 3:
			getCheckingDepositInput();
			getAccountType();
			break;
		case 4:
			System.out.println("Thank you for using this ATM...");
			break;
		default:
			System.out.println("\n"+"Invalid choice."+"\n");
			getChecking();
		}
		
	}
	public void getSaving() {
		System.out.println("Checking An Account");
		System.out.println("Type 1- View Balance");
		System.out.println("Type 2 - WithDraw Funds");
		System.out.println("Type 3 - Deposit funds");
		System.out.println("Type 4 - Exit");
		System.out.println("Choice: ");
		selection=sc.nextInt();
		switch(selection) {
		case 1:
			System.out.println("Saving Account Balance: "+money.format(getSavingBalance()));

			getAccountType();
			break;
		case 2:
			getSavingWithDrawInput();

			getAccountType();
			break;
		case 3:
			getSavingWithDrawInput();

			getAccountType();
			break;
		case 4:
			System.out.println("Thank you for using this ATM...");
			break;
		default:
			System.out.println("\n"+"Invalid choice."+"\n");
			getSaving();
		}
	}
	int selection;

}
