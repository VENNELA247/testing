package POM_Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganisationPage {
	
	@FindBy(name = "search_text")
	private WebElement st;
	
	@FindBy(name = "search_field")
	private WebElement sf;
	
	@FindBy(name = "submit")
	private WebElement sbtn;
	
	WebDriver driver;
	public OrganisationPage (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	public WebElement getSt() {
		return st;
	}
	public WebElement getSf() {
		return sf;
	}
	public WebElement getSbtn() {
		return sbtn;
	}
	
	public WebElement getCreatenewOrgBtn() {
		return createNewOrgBtn;
	}
	
	
	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement createNewOrgBtn;
	

}
