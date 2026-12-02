package org.day3.oct23;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_FindElements {
	
	public static void main(String[] args) {
		
		//Browser Initialization and Website Calling
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://adactinhotelapp.com/");
		List<WebElement> list1 = driver.findElements(By.className("login_input"));
		WebElement user = list1.get(0);
		user.sendKeys("Rooban");
		WebElement pswd = list1.get(1);
		pswd.sendKeys("1234567");
		WebElement lgnbtn1 = driver.findElement(By.id("login"));
		lgnbtn1.click();
		driver.quit();
	}

}
