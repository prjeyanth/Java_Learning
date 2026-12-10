package org.day7.oct28;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Robottt {
	
	public void robotkey_down() throws AWTException {
		Robot r1 = new Robot();	r1.keyPress(KeyEvent.VK_DOWN); r1.keyRelease(KeyEvent.VK_DOWN);
	}
	
	public void robotkey_enter() throws AWTException {
		Robot r2=new Robot(); r2.keyPress(KeyEvent.VK_ENTER);r2.keyRelease(KeyEvent.VK_ENTER);
	}
	
	public void robotkey_cut() throws AWTException {
		Robot r3=new Robot(); r3.keyPress(KeyEvent.VK_CONTROL);	r3.keyPress(KeyEvent.VK_X); r3.keyRelease(KeyEvent.VK_CONTROL);	r3.keyRelease(KeyEvent.VK_X);
	}
	
	public void robotkey_copy() throws AWTException {
		Robot r4=new Robot(); r4.keyPress(KeyEvent.VK_CONTROL); r4.keyPress(KeyEvent.VK_C); r4.keyRelease(KeyEvent.VK_CONTROL); r4.keyRelease(KeyEvent.VK_C);
	}
	
	public void robotkey_paste() throws AWTException {
		Robot r5=new Robot(); r5.keyPress(KeyEvent.VK_CONTROL); r5.keyPress(KeyEvent.VK_V); r5.keyRelease(KeyEvent.VK_CONTROL); r5.keyRelease(KeyEvent.VK_V);
	}
	
	public void robotkey_tab() throws AWTException {
		Robot r6=new Robot(); r6.keyPress(KeyEvent.VK_TAB); r6.keyRelease(KeyEvent.VK_TAB);
	}

	public static void main(String[] args) throws AWTException, InterruptedException {
		
		Robottt kb= new Robottt();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.automationexercise.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement email = driver.findElement(By.name("email"));
		email.sendKeys("rooban");
		
		//Initiating Actions
		Actions a = new Actions(driver);
		
		/* Method 1
		// Double & Right Click
		a.doubleClick(email).perform(); a.contextClick(email).perform(); */
		
		/*Method 2*/
//		a.doubleClick(email).contextClick(email).perform();
//		kb.robotkey_down(); kb.robotkey_down(); kb.robotkey_down(); kb.robotkey_down(); kb.robotkey_enter(); kb.robotkey_copy();
		kb.robotkey_tab();
		WebElement pswd = driver.findElement(By.name("password"));
//		a.contextClick(pswd).perform();
//		kb.robotkey_down(); kb.robotkey_down(); kb.robotkey_down(); kb.robotkey_down();	kb.robotkey_enter();
		kb.robotkey_paste();		
	}

}
