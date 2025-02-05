package Com.Steps_definition;

import Com.Base_class.Base_class;
import io.cucumber.java.en.Given;

public class A_browser_launch extends Base_class{
	
	@Given("user launch the {string} browser")
	public void user_launch_the_browser(String string) throws InterruptedException {
	    browserlaunch(string);
	}
	@Given("the user navigate to the given url {string}")
	public void the_user_navigate_to_the_given_url(String string) {
	    geturl(string);
	}


}
