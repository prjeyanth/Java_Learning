package framework;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {

	static WebDriver driver;

	public static WebDriver chromebrowser() {
		return driver = new ChromeDriver();
	}

	public static WebDriver firefox() {
		return driver = new FirefoxDriver();
	}

	public static WebDriver edge() {
		return driver = new EdgeDriver();
	}

	public static void winmaxandimplwait(int a) {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(a));
	}

	public static void close() {
		driver.close();
	}

	public static void quit() {
		driver.quit();
	}

	public static void sleep(int a) throws InterruptedException {
		Thread.sleep(a);
	}

	public static String title() {
		String title = driver.getTitle();
		return title;
	}

	public static void url(String url) {
		driver.get(url);
	}

	public static void navi(String url) {
		driver.navigate().to(url);
	}

	public static void screenshot(String filename) throws IOException {
		TakesScreenshot tk = (TakesScreenshot) driver;
		File src = tk.getScreenshotAs(OutputType.FILE);
		File des = new File("./Output/" + filename + ".png");
		FileUtils.copyFile(src, des);
	}

	public static void previous() {
		driver.navigate().back();
	}

	public static void forward() {
		driver.navigate().forward();
	}

	public static void refresh() {
		driver.navigate().refresh();
	}

	public static String gettext(WebElement e) {
		String text = e.getText();
		return text;
	}

	public static String getAttribute(WebElement e, String val) {
		String attribute = e.getAttribute(val);
		return attribute;
	}

	public static void actionmovetoelement(WebElement e) {
		Actions s = new Actions(driver);
		s.moveToElement(e).perform();
	}

	public static void actionmovetoelementtriple(WebElement e1, WebElement e2, WebElement e3) {
		Actions s = new Actions(driver);
		s.moveToElement(e1).moveToElement(e2).moveToElement(e3).perform();
	}

	public static void actionmovetoelementdouble(WebElement e1, WebElement e2) {
		Actions s = new Actions(driver);
		s.moveToElement(e1).moveToElement(e2).perform();
	}

	public static void actionclick(WebElement e) {
		Actions s = new Actions(driver);
		s.moveToElement(e).click().perform();
	}

	public static void draganddrop(WebElement e1, WebElement e2) {
		Actions s = new Actions(driver);
		s.dragAndDrop(e1, e2).perform();
	}

	public static void sendkeys(WebElement e, String str) {
		e.sendKeys(str);
	}

	public static void clickanddrop(WebElement src, WebElement des) {
		Actions s = new Actions(driver);
		s.clickAndHold(des).release(src).perform();
	}

	public static void click(WebElement e) {
		e.click();
	}

	public static void selectCheckBox(List<WebElement> boxes, int index) {
		WebElement box = boxes.get(index);
		if (!box.isSelected())
			box.click();

	}

	public static void selectRadioBox(List<WebElement> radios, int index) {
		radios.get(index).click();
	}

	public static void selectMultipleOptions(WebElement options,String Value) {
		Select s=new Select(options);
		s.selectByVisibleText(Value);
	}
	
	public static void dropDownOptions(WebElement options,String Value) {
		Select s=new Select(options);
		s.selectByVisibleText(Value);
	}
}
