package com.comcast.crm.generic.webdriverUtility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	public void waitToLoadPage(WebDriver driver) {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
	}
	
	public void waitToFindElement(WebDriver driver, WebElement element) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	
	}
	
	public void switchToWindowURL(WebDriver driver, String PartialURL) {
		
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();
		while(it.hasNext()) {
			String WindowID = it.next();
			driver.switchTo().window(WindowID);
			String actURL = driver.getCurrentUrl();
			if(actURL.contains(PartialURL))
				break;
			
		}
		
	}
	
	public void SwitchToWindowTitle(WebDriver driver, String PartialTitle) {
		
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();
		while(it.hasNext()) {
			String WindowID = it.next();
			driver.switchTo().window(WindowID);
			String actURL = driver.getCurrentUrl();
			if(actURL.contains(PartialTitle))
				break;
			
		}
		
	}
	
	public void switchtoFrame(WebDriver driver, int index) { 
		driver.switchTo().frame(index);
	}
	
	public void switchtoFrame(WebDriver driver, String nameID) {
		driver.switchTo().frame(nameID);
	}
	
	public void switchtoFrame(WebDriver driver, WebElement element) {
		driver.switchTo().frame(element);
	}
	
	public void switchtoAlertAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void switchtoAlertDismiss(WebDriver driver, WebElement element) {
		driver.switchTo().alert().dismiss();
	} 
	public void select(WebElement element, String text) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
	}
	
	public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}
	
	public void mouseAction(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void doubleClick(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}

}




























