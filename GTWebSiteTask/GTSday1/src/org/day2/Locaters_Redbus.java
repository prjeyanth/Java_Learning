package org.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locaters_Redbus {

	/*
	 * QUESTION 2 ---------- URL : https://www.redbus.in/
	 * 
	 * NOTE: Enter from and to textbox.
	 */
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		WebElement from = driver.findElement(By.id("srcinput"));
		from.sendKeys("Tambaram");
		WebElement to = driver.findElement(By.id("destinput"));
		to.sendKeys("Trichy");
		System.out.println("Input is Completed");
		driver.quit();
	}

}
