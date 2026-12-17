package org.day10.nov2;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multiple_getFirstSelected_Deselected_Options {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.softwaretestingmaterial.com/sample-webpage-to-automate/");
		driver.manage().window().maximize();
		WebElement drdosel = driver.findElement(By.xpath("//select[@class='spTextField']"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Select s = new Select(drdosel);
		System.out.println("Is multiple: " + s.isMultiple());

		// Select some options first
		s.selectByIndex(1);
		s.selectByValue("msmanual");
		s.selectByVisibleText("Agile Methodology");

		// Now this works
		WebElement fso = s.getFirstSelectedOption();
		System.out.println("First selected: " + fso.getText());

		// Print all selected
		for (WebElement opt : s.getAllSelectedOptions()) {
		    System.out.println("Selected: " + opt.getText());
		}

		Thread.sleep(3000);

		// Now deselect
		s.deselectByIndex(1);
		s.deselectByValue("msmanual");
		s.deselectByVisibleText("Agile Methodology");

		// Or deselect everything in one go
		// s.deselectAll();

		Thread.sleep(3000);
		driver.quit();
	}

}