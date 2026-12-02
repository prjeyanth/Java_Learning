package org.day;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShots {
	
	public static void main(String args[]) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		TakesScreenshot tk=(TakesScreenshot)driver;
		
		//Screenshot
		File src = tk.getScreenshotAs(OutputType.FILE);
		File dec = new File("./Output/Facebook.png");
		FileUtils.copyFile(src, dec);
		Thread.sleep(2000);
		
		driver.navigate().to("https://www.flipkart.com");
		
		//Screenshot
		File src1 = tk.getScreenshotAs(OutputType.FILE);
		File dec1 = new File("C:\\Users\\Rooban\\eclipse-workspace\\GTClassRoomSession\\Selenium_GT_ClassRoom\\Output\\Flipkart.png");
		FileUtils.copyFile(src1, dec1);
		Thread.sleep(2000);
		driver.navigate().to("https://www.swiggy.com/");
		
		//Screenshot
		File src2 = tk.getScreenshotAs(OutputType.FILE);
		File dec2 = new File("C:\\Users\\Rooban\\eclipse-workspace\\GTClassRoomSession\\Selenium_GT_ClassRoom\\Output\\Swiggy.png");
		FileUtils.copyFile(src2, dec2);
		Thread.sleep(2000);
		
	}

}
