package org.day4.oct24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_usingAttributes {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		WebElement name = driver.findElement(By.xpath("//input[contains(@name,'username')]"));
		name.sendKeys("Rooban");
		String text = name.getAttribute("value");
		System.out.println(text);
		WebElement pswd = driver.findElement(By.xpath("//input[contains(@name,'password')]"));
		pswd.sendKeys("123456");
		String text1 = pswd.getAttribute("value");
		System.out.println(text1);

	}

}
