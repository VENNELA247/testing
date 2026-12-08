package Data_Driven_Testing;

import org.testng.annotations.Test;

public class Cmdline_Test {
	
	@Test
	

	public void Cmdline_Test() {
		// TODO Auto-generated method stub
		String BROWSER = System.getProperty("browser");
		String URL = System.getProperty("url");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("password");

		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);

	}
	}


