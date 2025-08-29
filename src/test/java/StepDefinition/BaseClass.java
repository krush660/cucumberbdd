package StepDefinition;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import PageObject.AddNewCustomerPage;
import PageObject.LoginPage;
import PageObject.SearchCustomerPage;
import Utitlities.ReadConfig;

/*Parent Class*/
public class BaseClass {
	public static  WebDriver driver;
	public LoginPage loginPg;
	public SearchCustomerPage SearchCustPg;
	public AddNewCustomerPage addNewCustPg;
	public static Logger log;
	public ReadConfig readConfig;
	//generate unique email id
	
	public String generateEMAILID() {
		
		org.apache.commons.lang3.RandomStringUtils.randomAscii(5);
		return null;
		
		
	}
	
}