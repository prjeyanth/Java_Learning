package org.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locaterss {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://adactinhotelapp.com/");
		
		// Id
//		WebElement username = driver.findElement(By.id("username"));
//		username.sendKeys("prjeyanth");
//		WebElement password = driver.findElement(By.id("password"));
//		password.sendKeys("123456789");
//		WebElement btn = driver.findElement(By.id("login"));
//		btn.click();
		
		
		
		//name
		WebElement uname = driver.findElement(By.name("username"));
		uname.sendKeys("prjeyanth");
		WebElement pwd = driver.findElement(By.name("password"));
		pwd.sendKeys("123456789");
		WebElement lgnbtn1 = driver.findElement(By.id("login"));
		lgnbtn1.click();
		
		driver.quit();
	}

}
