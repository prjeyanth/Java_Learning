package org.day9.oct30;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PromptAlert {
	
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demo.automationtesting.in/Alerts.html");
		WebElement el = driver.findElement(By.xpath("(//a[@class='analystic'])[3]"));
		el.click();
		WebElement prm = driver.findElement(By.xpath("//button[@onclick='promptbox()']"));
		prm.click();
		driver.quit();
	}

}
