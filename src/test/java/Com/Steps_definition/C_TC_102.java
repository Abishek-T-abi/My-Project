package Com.Steps_definition;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;
import Com.Base_class.Base_class;
import Com.POM.Page_object_model;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class C_TC_102 extends Base_class{
	Page_object_model obj= new Page_object_model(driver);
	
	@Given("the user select location as Melbourne")
	public void the_user_select_location_as_sydney() {
	    visibilitywait(obj.getC_TC_102().page_title);
	    Select sc= new Select(driver.findElement(By.id("location")));
	    sc.selectByValue("Melbourne");
	}
	@Then("the user select the hotel as Hotel Hervey")
	public void the_user_select_the_hotel_as_hotel_sunshine() {
		Select sc= new Select(driver.findElement(By.id("hotels")));
	    sc.selectByValue("Hotel Hervey");
	}

	@Then("the user select room type as Double")
	public void the_user_select_room_type_as_standard() {
		Select sc= new Select(driver.findElement(By.id("room_type")));
	    sc.selectByValue("Double"); 
	}
	@Then("the user select no of room as {int}")
	public void the_user_select_no_of_room_as(Integer int1) {
		Select sc= new Select(driver.findElement(By.id("room_nos")));
	    sc.selectByValue("1");  
	}
	@Then("the user enter check-in Date as {string}")
	public void the_user_enter_check_in_Date_as(String string) throws InterruptedException {
	    clear(obj.getC_TC_102().check_in_date);
	    Thread.sleep(2000);
	    sendkeys(obj.getC_TC_102().check_in_date, string);
	    
	}
	@Then("the user enter check-Out date as {string}")
	public void the_user_enter_check_Out_date_as(String string) throws InterruptedException {
		clear(obj.getC_TC_102().check_out_date);
	    Thread.sleep(2000);
	    sendkeys(obj.getC_TC_102().check_out_date, string);
	    
	}
	@Then("the user click the Search Button")
	public void the_user_click_the_search_Button() throws InterruptedException {
	    Thread.sleep(1000);
	    elementclick(obj.getC_TC_102().Search_button);
	}

	@Then("the user Verify that system gives an error saying ‘check-indate should not be later than checkout-date’")
	public void the_user_verify_that_system_gives_an_error_saying_check_indate_should_not_be_later_than_checkout_date() {
	    WebElement er = driver.findElement(By.xpath("//span[text()='Check-In Date shall be before than Check-Out Date']"));
	    boolean displayed = er.isDisplayed();
	    System.out.println("the user Verify that system gives an error saying ‘check-indate should not be later than checkout-date’:" +  displayed);
	    driver.navigate().refresh();
	}

}
