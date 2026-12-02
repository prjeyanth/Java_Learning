package org.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locaters_facebook {

	/*
	 * QUESTION 1 ---------- URL : https://www.facebook.com/
	 * 
	 * NOTE: Enter Email or Phone and Password.
	 */
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement username = driver.findElement(By.name("email"));
		username.sendKeys("prjeyanth@hotmail.com");
		WebElement pwd = driver.findElement(By.name("pass"));
		pwd.sendKeys("1234567890");
		System.out.println("Username & Password is entered");
		driver.quit();
	}

}
