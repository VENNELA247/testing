package Test_Jsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart_Task {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		// Launch the Browser
			WebDriver driver = new ChromeDriver();

			//Maximize the Window
			driver.manage().window().maximize();
							
			//Navigate to the Application 
			driver.get("https://www.flipkart.com/"); 
			Thread.sleep(10000);
			 
			//Identify compare icon and click on it
			driver.findElement(By.id("compare")).click();
			Thread.sleep(3000);

			//close the browser
			//driver.close();
			driver.quit();
			


	}

}
