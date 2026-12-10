package org.day9.oct30;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ComponentAlert {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.get("https://www.facebook.com");
//		WebElement uname = driver.findElement(By.name("email"));
//		uname.sendKeys("Bhuvanesh");
//		WebElement pwd=driver.findElement(By.name("pass"));
//		pwd.sendKeys("123456");
//		WebElement btn = driver.findElement(By.xpath("//div[@role='button']//span[text()='Log in']"));
//		btn.click();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		String title = driver.getTitle();
		System.out.println(title);
		WebElement ok = driver.findElement(By.xpath("//button[@onclick='alertbox()']"));
		ok.click();
		Alert sa=driver.switchTo().alert();
		String text = sa.getText();
		System.out.println(text);
		sa.accept();
		
		WebElement el2=driver.findElement(By.xpath("(//a[@class='analystic'])[2]"));
		el2.click();
		WebElement okac = driver.findElement(By.xpath("//button[@onclick='confirmbox()']"));
		okac.click();
		sa.dismiss();
		if(sa.getText()=="You Pressed Cancel") {
			
		}
		Thread.sleep(10000);
		System.out.println("Code Completed");
		driver.quit();
	}

}
