package framework;

public class MainClass extends BaseClass{

	public static void main(String[] args) {
		chromebrowser();
		winmaxandimplwait(10);
		url("https://www.softwaretestingmaterial.com/sample-webpage-to-automate/");
		
		MainPageElements page=new MainPageElements();
		page.enterUsername("rooban");
		page.enterPasswordField("123456");
		page.entercommentsField("Hello Welcome to Java program Selenium");
		page.CheckBoxes(2);
		page.Radiobox(1);
		page.Multiplebox("Performance Testing");
		page.Dropdown("Selenium");
		quit();
		
	}
}
