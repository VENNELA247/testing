package com.comcast.crm.orgtest;

import java.time.Duration;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import POM_Page.CreatingNewORganizationPage;
import POM_Page.Home_Page;
import POM_Page.OrganisationPage;
import POM_Page.OrganizationInfoPage;

public class CreateOrganizationTest extends BaseClass {

	private void waitForDetailView(By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	@Test(groups = "smokeTest")
	public void createOrgTest() throws Throwable {
		String orgName = eu.getDataFromExcel("Org", 1, 2) + ju.getRandomNumber();

		Home_Page hp = new Home_Page(driver);
		hp.getOrg().click();

		OrganisationPage cnp = new OrganisationPage(driver);
		cnp.getCreatenewOrgBtn().click();

		CreatingNewORganizationPage cnop = new CreatingNewORganizationPage(driver);
		cnop.createOrg(orgName);

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		waitForDetailView(By.xpath("//span[@class='dvHeaderText']"));
		String actOrgName = oip.getHeaderMsg().getText();
		Assert.assertTrue(actOrgName.contains(orgName));
	}

	@Test(groups = "regressionTest")
	public void createOrgWithIndustryTest() throws Throwable {
		String orgName = eu.getDataFromExcel("Org", 4, 2) + ju.getRandomNumber();
		String industry = eu.getDataFromExcel("Org", 4, 3);
		String type = eu.getDataFromExcel("Org", 4, 4);

		Home_Page hp = new Home_Page(driver);
		hp.getOrg().click();

		OrganisationPage cnp = new OrganisationPage(driver);
		cnp.getCreatenewOrgBtn().click();

		CreatingNewORganizationPage cnop = new CreatingNewORganizationPage(driver);
		cnop.createOrg(orgName, industry, type);

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		waitForDetailView(By.id("dtlview_Industry"));
		String actindustry = oip.getIndustryInfo().getText().trim();
		Assert.assertEquals(industry, actindustry);
	}

	@Test(groups = "regressionTest")
	public void createOrgWithPhoneNumberTest() throws Throwable {
		String orgName = eu.getDataFromExcel("org", 7, 2) + ju.getRandomNumber();
		String PhoneNumber = eu.getDataFromExcel("org", 7, 3);

		Home_Page hp = new Home_Page(driver);
		hp.getOrg().click();

		OrganisationPage cnp = new OrganisationPage(driver);
		cnp.getCreatenewOrgBtn().click();

		CreatingNewORganizationPage cnop = new CreatingNewORganizationPage(driver);
		cnop.createOrgWithPhone(orgName, PhoneNumber);

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		waitForDetailView(By.id("dtlview_Phone"));
		String actPhoneNumber = oip.getPhoneInfo().getText().trim();
		Assert.assertEquals(PhoneNumber, actPhoneNumber);
	}
}