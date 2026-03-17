package Repository;
import java.util.*;
import java.io.*;

public class LoginRepository {
	private static final String cred_files="Data/Credentials.csv";
	
	public boolean findUsername(String a) {
		FileReader fr=new FileReader(cred_files);
		BufferedReader br=new BufferedReader(fr);
		String line;
		
		br.readLine();
		
		while((line=br.readLine())!=null) {
			String[] part=line.split(",");
			if (a.equalsIgnoreCase(part[0]))
				return true;
			
		}
		return false;
	}

}
