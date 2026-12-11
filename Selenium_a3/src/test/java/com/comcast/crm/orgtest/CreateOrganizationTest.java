package com.comcast.crm.orgtest;

import org.junit.Assert;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import POM_Page.CreatingNewORganizationPage;
import POM_Page.Home_Page;
import POM_Page.OrganisationPage;
import POM_Page.OrganizationInfoPage;

public class CreateOrganizationTest extends BaseClass{
	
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
		String actindustry = oip.getIndustryInfo().getText();
		Assert.assertEquals(actindustry, industry);
	}
	
	
	@Test (groups = "RegressionTest")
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
		String actPhoneNumber = oip.getPhoneInfo().getText();
		Assert.assertEquals(actPhoneNumber, PhoneNumber);

	
	}
	
	
	
}