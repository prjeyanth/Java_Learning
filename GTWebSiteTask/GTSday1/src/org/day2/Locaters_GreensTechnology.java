package org.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locaters_GreensTechnology {

	/* QUESTION 3
	----------
	URL : https://www.google.com/

	NOTE: Enter GreensTechnology*/ 
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		WebElement search = driver.findElement(By.id("ti6dpd"));
		search.sendKeys("Greens Technology");
		System.out.println("Code Completed");
		driver.quit();
	}

}