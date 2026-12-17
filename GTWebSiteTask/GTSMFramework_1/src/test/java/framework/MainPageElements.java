package framework;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPageElements extends BaseClass{
	
	public MainPageElements() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="username")
	private WebElement TextField;
	
	@FindBy(name="password")
	private WebElement PasswordField;
	
	@FindBy(name="comments")
	private WebElement CommentsField;
	
	@FindBy(xpath="//input[@type='checkbox']")
	private List<WebElement> CheckBoxes;
	
	@FindBy(xpath="//input[@type='radio']")
	private List<WebElement> Radiobox;
	
	@FindBy(xpath="//select[@class='spTextField']")
	private WebElement Multiplebox;
	
	@FindBy(name="dropdown")
	private WebElement Dropdown;
	
	//Page Actions
	
	public void enterUsername(String value) {sendkeys(TextField,value);}
	public void enterPasswordField(String value) {sendkeys(PasswordField,value);}
	public void entercommentsField(String value) {sendkeys(CommentsField,value);}
	public void CheckBoxes(int index) {selectCheckBox(CheckBoxes,index);}
	public void Radiobox(int index) {selectRadioBox(Radiobox,index);}
	public void Multiplebox(String value){selectMultipleOptions(Multiplebox,value);}
	public void Dropdown(String value) {dropDownOptions(Dropdown,value);}

}
