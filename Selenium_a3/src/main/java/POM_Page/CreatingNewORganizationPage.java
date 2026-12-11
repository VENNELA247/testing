package POM_Page;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	import org.openqa.selenium.support.ui.Select;

	public class CreatingNewORganizationPage {

	    @FindBy(name = "accountname")
	    private WebElement orgNameEdt;

	    @FindBy(name = "industry")
	    private WebElement industryDB;

	    @FindBy(id = "phone")
	    private WebElement phoneEdt;

	    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
	    private WebElement saveBtn;
	    
	    @FindBy(name="accounttype")
	    private WebElement typeDB;
	    
	    
	    WebDriver driver;
	    public CreatingNewORganizationPage(WebDriver driver) {
			this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public WebElement getOrgNameEdt() {
	        return orgNameEdt;
	    }

	    public WebElement getIndustryDD() {
	        return industryDB;
	    }

	    public WebElement getPhoneEdt() {
	        return phoneEdt;
	    }

	    public WebElement getSaveBtn() {
	        return saveBtn;
	    }

	    public WebElement getTypeDB() {
			return typeDB;
		}

		// Overloaded Business Methods
	    public void createOrg(String orgName) {
	        orgNameEdt.sendKeys(orgName);
	        saveBtn.click();
	    }

	    public void createOrg(String orgName, String industry, String type) {
	        orgNameEdt.sendKeys(orgName);
	        Select sel = new Select(industryDB);
	        sel.selectByVisibleText(industry);
	        Select sel1 = new Select(typeDB);
	        sel1.selectByVisibleText(type);
	        saveBtn.click();
	    }

	    public void createOrgWithPhone(String orgName, String PhoneNumber) {
	        orgNameEdt.sendKeys(orgName);
	        phoneEdt.sendKeys(PhoneNumber);
	        saveBtn.click();
	    }
	}


