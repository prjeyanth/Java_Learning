package org.day3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*QUESTION 1
-----------
URL : https://www.amazon.in/

NOTE: Click start here. Enter iphone and search*/

public class Amazonsearch {
	
	public static void browser() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		String title = driver.getTitle();
		System.out.println(title);
	}
	
	public static void main(String[] args) {
		
		
		
	}

}
