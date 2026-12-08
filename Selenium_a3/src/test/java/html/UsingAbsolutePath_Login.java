package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsolutePath_Login {

	public static void main(String[] args) throws InterruptedException {
		// Launch the Browser
		WebDriver driver = new ChromeDriver();

		//Maximize the Window
		driver.manage().window().maximize();
								
		//Navigate to the Application 
		driver.get("file:///D:/Notepad%20work/selenium.html");
		Thread.sleep(5000);
		
		//validate the webpage 
		String acttitle = driver.getTitle();
		String exptitle = "LOGIN PAGE";
		
		if(acttitle.contains(exptitle))
			System.out.println("Test pass");
			
		else
			System.out.println("Test fail");
			
		//Identify username IF and pass username in it
		WebElement usernameIF = driver.findElement(By.xpath("html/body/input[1]"));
		usernameIF.sendKeys("selenium");
		Thread.sleep(2000);
		
		//Identify password IF and pass password in it
		driver.findElement(By.xpath("html/body/input[2]")).sendKeys("Venni@123");
		Thread.sleep(2000);
		
		//Identify login button and click on it 
		driver.findElement(By.xpath("html/body/button[1]")).click();
		Thread.sleep(2000);
		
		//click on forgot password link
		driver.findElement(By.xpath("html/body/a")).click();
		Thread.sleep(2000);
		
		//Close the browser 
		driver.quit();
		
		
	}

}




























