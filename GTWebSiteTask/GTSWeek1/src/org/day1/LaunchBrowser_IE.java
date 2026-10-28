package org.day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LaunchBrowser_IE {

	static /*Launch the below URL's in IE browser:
--------------------------------------
	1.Greens technologys - http://www.greenstechnologys.com/
	2.DemoQa Registration http://demo.automationtesting.in/Register.html
	3.Greens technologys - http://www.greenstechnologys.com/
        4.Greens technologys- http://greenstech.in/selenium-course-content.html */
		
		WebDriver driver;
	public void greenstech() {
		driver.get("http://www.greenstechnologys.com/");
	}
	
	public void demo() {
		driver.get("https://demo.automationtesting.in/Register.html");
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
		
		driver = new EdgeDriver();
		LaunchBrowser_IE li=new LaunchBrowser_IE();
		li.greenstech();
		li.titleAndUrl();
		li.demo();
		li.titleAndUrl();
		li.greens();
		li.titleAndUrl();
		
		driver.close();

	}

}
