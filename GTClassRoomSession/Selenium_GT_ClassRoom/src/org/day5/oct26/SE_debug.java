package org.day5.oct26;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SE_debug {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https:www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		WebElement ca =driver.findElement(By.xpath("//div[@role='none'])[7]"));
//		ca.click();
		
		List<WebElement> cre=driver.findElements(By.xpath("//div[@role='none']"));
		WebElement ca=cre.get(6);
		ca.click();
		
		WebElement fn = driver.findElement(By.xpath("//input[@inputmode='text'])[1]"));
		fn.sendKeys("Rooban");
		
		WebElement sn = driver.findElement(By.xpath("//input[@inputmode='text'])[2]"));
		sn.sendKeys("B");
		
		WebElement mb = driver.findElement(By.xpath("//input[@inputmode='text'])[2]"));
		mb.sendKeys("7708103638");
		
	}

}
