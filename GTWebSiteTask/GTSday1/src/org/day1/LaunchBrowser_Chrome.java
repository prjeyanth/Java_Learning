package org.day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser_Chrome {

	/*Launch the below URL's in chrome browser:
	------------------------------------------
		1.Greens technologys - http://www.greenstechnologys.com/
	        2.Gmail - http://gmail.com/
		3.Flipkart - http://www.flipkart.com/
		4.Greens technology-http://greenstech.in/selenium-course-content.html */
	
	static WebDriver driver;
	public void greenstech() {
		driver.get("http://www.greenstechnologys.com/");
	}
	
	public void gmail() {
		driver.get("https://www.gmail.com/");
	}
	
	public void flipkart() {
		driver.get("https://www.flipkart.com");
	}
	public void greens() {
		driver.get("https://greenstech.in/selenium-course-content.html");
	}
	public void titleAndUrl() {
		String Title = driver.getTitle();
		String URL = driver.getCurrentUrl();
		System.out.println(Title);
		System.out.println(URL);
		
		
	}
	
	public static void main(String[] args) {
		
		//ChromeDriver- Initialize
		driver = new ChromeDriver();
		LaunchBrowser_Chrome lb=new LaunchBrowser_Chrome();
		lb.greenstech();
		lb.titleAndUrl();
		lb.gmail();
		lb.titleAndUrl();
		lb.flipkart();
		lb.titleAndUrl();
		lb.greens();
		lb.titleAndUrl();
		
		driver.quit();

	}

}
