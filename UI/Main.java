package UI;
import DTO.*;
import Services.*;
import java.util.*;

public class Main {
	public static void main(String[] arg) {
		LoginServices ls=new LoginServices();
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter username:");
		String name=sc.nextLine();
		System.out.print("Enter password:");
		String Pa=sc.nextLine();
		
		LoginDTO a=new LoginDTO(name,Pa);
		if (ls.isAvailable(a)) {
			System.out.println("Success");
		}
		else System.out.println("Fail");
		
	}
}
