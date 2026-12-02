package org.day2.oct22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locaters_Id {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://adactinhotelapp.com/");
		
		
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("prjeyanth");
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("123456789");
		WebElement btn = driver.findElement(By.id("login"));
		btn.click();
		
		driver.quit();
	}

}
