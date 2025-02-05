package Com.Locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Com.Base_class.Base_class;

public class A_Login_page extends Base_class{
	public A_Login_page(WebDriver xdriver) {
		A_Login_page.driver=xdriver;
		PageFactory.initElements(driver, this);

}
	@FindBy(id = "username")
	public WebElement user_name;
	
	@FindBy(id = "password")
	public WebElement Password;
	
	@FindBy(id = "login")
	public WebElement Login_button;
	
	@FindBy(xpath = "//a[@href='ForgotPassword.php']")
	public WebElement forgott_password;
	
	
	
	
	
	
	
	
}

