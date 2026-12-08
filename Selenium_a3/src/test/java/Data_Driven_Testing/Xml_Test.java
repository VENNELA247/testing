package Data_Driven_Testing;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class Xml_Test {
	@Test
	public void ReadTheData(XmlTest test) {
		// TODO Auto-generated method stub
		System.out.println("executed sample Test");
		System.out.println(test.getParameter("url"));
		System.out.println(test.getParameter("browser"));
		System.out.println(test.getParameter("username"));	
		System.out.println(test.getParameter("password"));
	}

}
