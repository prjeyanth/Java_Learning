package org.day8.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PageActions {

	/* Question - 4.Actions Class: Write a Selenium program to perform mouse hover, double-click, right-click, and drag-and-drop operations using the Actions class.
	 1. Open Chrome.
	 2. Navigate following Website:
	 		1. Drag and Drop - https://demo.guru99.com/test/drag_drop.html
	 		2. Mouse hover - https://www.trainingintambaram.net/
	 3. Find path and perform requested actions using action class. 
	 */
	public void hover() {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.trainingintambaram.net/");
		driver.manage().window().maximize();
		WebElement course = driver.findElement(By.xpath("//a[text()='Training Courses ']"));
		Actions a = new Actions(driver);
		WebElement oracle = driver.findElement(By.xpath("//a[text()='Oracle ']"));
		WebElement advance = driver.findElement(By.xpath("//a[text()='Advanced Oracle DBA Training']"));
		a.moveToElement(course).moveToElement(oracle).moveToElement(advance).click().perform();
		System.out.println("Code Completed");
		driver.quit();
	}
	
	public void draganddrop() throws InterruptedException {
		WebDriver driver1= new ChromeDriver();
		driver1.get("https://demo.guru99.com/test/drag_drop.html");
		driver1.manage().window().maximize();
		Actions a = new Actions(driver1);
		
		WebElement src2 = driver1.findElement(By.xpath("//a[text()=' 5000']"));
		WebElement des2 = driver1.findElement(By.xpath("(//li[@class='placeholder'])[2]"));
		
		WebElement src1 = driver1.findElement(By.xpath("//a[text()=' BANK ']"));
		WebElement des1 = driver1.findElement(By.xpath("(//li[@class='placeholder'])[1]"));

		a.dragAndDrop(src1, des1).perform();
		a.dragAndDrop(src2, des2).perform();
		System.out.println("Code Completed");
		driver1.quit();
		
		
	}
	public static void main(String[] args) throws InterruptedException {
		//Mouse Hover
		PageActions pg=new PageActions();
		pg.hover();
		pg.draganddrop();
	}

}
