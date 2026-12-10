package org.day6.oct27;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action_DragandDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Actions a = new Actions(driver);
		
		WebElement src1 = driver.findElement(By.xpath("//a[text()=' BANK ']"));
		WebElement des1 = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
		WebElement src2 = driver.findElement(By.xpath("//a[text()='-5000 ']"));
		WebElement des2 = driver.findElement(By.xpath("(//li[@class='placeholder'])[2]"));
		a.dragAndDrop(src1, des1).perform();
		Thread.sleep(6000);
		a.dragAndDrop(src2, des2).perform();
		driver.navigate().refresh();
		
		

	}

}
