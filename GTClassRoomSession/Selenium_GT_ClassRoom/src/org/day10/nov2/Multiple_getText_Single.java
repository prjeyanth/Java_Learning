package org.day10.nov2;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multiple_getText_Single {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.softwaretestingmaterial.com/sample-webpage-to-automate/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement drdosel = driver.findElement(By.xpath("//select[@class='spTextField']"));
		Select s = new Select(drdosel);
		List<WebElement> options = s.getOptions();
		WebElement a = options.get(1);
		String text2 = a.getText();
		System.out.println(text2);
		Thread.sleep(10000);
		driver.quit();

	}

}