package org.day6.oct27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action_MoveToElement_Double {

	public static void main(String[] args) {
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.trainingintambaram.net");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Actions a = new Actions(driver);
		
		//Flow : Training Course -> Software Testing -> Selenium Testing
		
		WebElement Course = driver.findElement(By.xpath("//a[text()='Training Courses ']"));
		WebElement Testing = driver.findElement(By.xpath("//a[contains(text(),'software Test')]"));
		WebElement Selenium = driver.findElement(By.xpath("//a[text()='Selenium Training']"));
		WebElement Jmeter = driver.findElement(By.xpath("//a[contains(text(),'JMeter Training')]"));
		WebElement SOAP = driver.findElement(By.xpath("//a[contains(text(),'SoapUI')]"));
		
		a.moveToElement(Course).moveToElement(Testing).moveToElement(Jmeter).click().perform();
		driver.navigate().back();
		a.moveToElement(Course).moveToElement(Testing).moveToElement(SOAP).click().perform();
		driver.navigate().back();
		
		

	}

}
