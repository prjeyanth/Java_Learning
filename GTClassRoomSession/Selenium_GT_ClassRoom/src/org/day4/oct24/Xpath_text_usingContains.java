package org.day4.oct24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_text_usingContains {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		// Xpath
		// Using Contains
		WebElement getlink = driver.findElement(By.xpath("//a[contains(text(),'Orange')]"));
		getlink.click();
		Thread.sleep(1000);
	}

}
