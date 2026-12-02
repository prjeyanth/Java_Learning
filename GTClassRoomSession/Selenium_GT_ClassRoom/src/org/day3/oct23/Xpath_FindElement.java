package org.day3.oct23;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_FindElement {
	
	public static void main(String[] args) {
		
		//Browser Initialization and Website Calling
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://adactinhotelapp.com/");
				
		WebElement userName = driver.findElement(By.className("login_input"));
		userName.sendKeys("Rooban");
		
		WebElement pwd = driver.findElement(By.className("login_input"));
		pwd.sendKeys("123456");
		
		WebElement lgnbtn1 = driver.findElement(By.id("login"));
		lgnbtn1.click();

		driver.quit();
	}

}
