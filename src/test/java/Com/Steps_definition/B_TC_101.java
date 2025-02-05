package Com.Steps_definition;


import Com.Base_class.Base_class;
import Com.POM.Page_object_model;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class B_TC_101 extends Base_class{
	Page_object_model obj= new Page_object_model(driver);
	
	@Given("the user enter username {string}")
	public void the_user_enter_username(String string) {
	    visibilitywait(obj.getA_Login_page().user_name);
	    sendkeys(obj.getA_Login_page().user_name, string);
	}
	@Then("the user enter the password {string}")
	public void the_user_enter_the_password(String string) throws InterruptedException {
		Thread.sleep(2000);
		sendkeys(obj.getA_Login_page().Password, string);
	}
	@Then("the user click the login button")
	public void the_user_click_the_login_button() throws InterruptedException {
	    Thread.sleep(2000);
	    elementclick(obj.getA_Login_page().Login_button);
	}


}
