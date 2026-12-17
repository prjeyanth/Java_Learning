package org.day11.nov3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigations {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.navigate().to("https://www.flipkart.com/");

		driver.navigate().back();

		driver.navigate().forward();

		Thread.sleep(2000);

		driver.navigate().refresh();

		WebElement email = driver.findElement(By.name("email"));
		boolean displayed = email.isDisplayed();
		System.out.println(displayed);

		WebElement btn = driver.findElement(By.xpath("//div[@role='none']"));
		boolean enabled = btn.isEnabled();
		System.out.println(enabled);

	}

}