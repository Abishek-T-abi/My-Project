package Com.Steps_definition;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;
import Com.Base_class.Base_class;
import Com.POM.Page_object_model;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import junit.framework.Assert;

public class D_TC_103 extends Base_class{
	Page_object_model obj= new Page_object_model(driver);
	
	@Given("the user select location as Sydney")
	public void the_user_select_location_as_sydney() {
	    visibilitywait(obj.getC_TC_102().page_title);
	    Select sc= new Select(driver.findElement(By.id("location")));
	    sc.selectByValue("Sydney");
	}
	@Then("the user select the hotel as Hotel Sunshine")
	public void the_user_select_the_hotel_as_hotel_sunshine() {
		Select sc= new Select(driver.findElement(By.id("hotels")));
	    sc.selectByValue("Hotel Sunshine");
	}

	@Then("the user select room type as standard")
	public void the_user_select_room_type_as_standard() {
		Select sc= new Select(driver.findElement(By.id("room_type")));
	    sc.selectByValue("Standard"); 
	}
	@Then("the user select no of rooms as {int}")
	public void the_user_select_no_of_rooms_as(Integer int1) {
		Select sc= new Select(driver.findElement(By.id("room_nos")));
	    sc.selectByValue("1");  
	}
	@Then("the user enter check-in date as {string}")
	public void the_user_enter_check_in_date_as(String string) throws InterruptedException {
	   sendkeys(obj.getC_TC_102().check_in_date, string);
	    
	}
	@Then("the user enter check-out date as {string}")
	public void the_user_enter_check_out_date_as(String string) throws InterruptedException {
		sendkeys(obj.getC_TC_102().check_out_date, string);
	    
	}
	@Then("the user click the Search button")
	public void the_user_click_the_search_button() throws InterruptedException {
	    Thread.sleep(1000);
	    elementclick(obj.getC_TC_102().Search_button);
	}
	@Then("the user  Verify that user able to navigate to next page")
	public void the_user_verify_that_user_able_to_navigate_to_next_page() {
	    WebElement visible = driver.findElement(By.xpath("//td[text()='Select Hotel ']"));
	    boolean displayed = visible.isDisplayed();
	    System.out.println("user able to navigate to next page:"+ displayed);
	}


}
