package POM_Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class LoginPage extends WebDriverUtility {  
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(name = "user_name")
	private WebElement UName;
	
	@FindBy(name = "user_password") 
	private WebElement pwd; 
	
	@FindBy(id = "submitButton") 
	private WebElement loginBtn;
	
	public WebElement getUName() {
		return UName;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	} 
	
	
	public void loginToAPP(String url, String username, String Pwd) {
		 waitToLoadPage(driver);
		 driver.get(url);
		 driver.manage().window().maximize();
		 UName.sendKeys("admin");
		 pwd.sendKeys("admin");
		 loginBtn.click();
		
	}
	
	public void loginToAPP(String username, String Pwd) {
		 waitToLoadPage(driver);
		 driver.manage().window().maximize();
		 UName.sendKeys("admin");
		 pwd.sendKeys("admin");
		 loginBtn.click();
		
	}
	
}