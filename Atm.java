package atm;
import java.io.IOException;

public class Atm extends OptionMenu {
	public static void main(String[] args) {
		OptionMenu om = new OptionMenu();
		try {
			om.getLogin();
		} catch (IOException e) {
			System.out.println("Error occurred during login: " + e.getMessage());
		}
	}
}

