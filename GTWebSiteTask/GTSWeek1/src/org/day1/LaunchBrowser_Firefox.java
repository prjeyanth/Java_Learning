package org.day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class LaunchBrowser_Firefox {

	static /* Launch the below URL's in firefox browser:
-------------------------------------------
	1.Greens technologys - http://www.greenstechnologys.com/
	2.Facebook - https://www.facebook.com/
        3.Amazon - https://www.amazon.in
	4.Greens technologys-https://greenstech.in/selenium-course-content.html */
	
	WebDriver driver;
	
	public void greenstech() {
		driver.get("http://www.greenstechnologys.com/");
	}
	
	public void facebook() {
		driver.get("https://www.facebook.com/");
	}
	
	public void amazon() {
		driver.get("https://www.amazon.in");
	}
	public void greens() {
		driver.get("https://greenstech.in/selenium-course-content.html");
	}
	public void titleAndUrl() {
		driver.getTitle();
		driver.getCurrentUrl();
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		//Firefox Driver
		
		driver=new FirefoxDriver();
		LaunchBrowser_Firefox lb=new LaunchBrowser_Firefox();
		lb.greenstech();
		lb.titleAndUrl();
		lb.facebook();
		lb.titleAndUrl();
		lb.amazon();
		lb.titleAndUrl();
		lb.greens();
		lb.titleAndUrl();
		
		driver.quit();
		
		

	}

}
