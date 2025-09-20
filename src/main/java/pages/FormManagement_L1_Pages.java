package pages;


import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

public class FormManagement_L1_Pages extends StartupPage 
{
	public SoftAssert softAssert;
	/*
	 * WebElemet Declaration
	 */	
	//	Write all the required locators here
	/*
	 * Getting the page name
	 */	
	String pageName = this.getClass().getSimpleName();


	/*
	 * constructor Initialization
	 */	
	public FormManagement_L1_Pages(WebDriver driver) 
	{
		super(driver);
	}	


	/**@Test1
	 * about this method validateTitleOfHomePage() 
	 * @param : null
	 * @description : get the title of the home page and validate
	 * @return : String
	 * @author : Yaksha
	 */
	public String validateTitleOfHomePage() throws Exception {
//		Write your logic here
		return driver.getTitle();
	}
	/**@Test2
	 * about this method clickOnSwitchToAlertandValidateTitlePage() 
	 * @param : null
	 * @description : click on the switch to alert and validate the title of this page
	 * @return : String
	 * @author : Yaksha
	 */
	public String  clickOnSwitchToAlertandValidateTitleOfPage() throws Exception {
//		Write your logic here
		driver.findElement(By.xpath("//a[contains(text(),'SwitchTo')]")).click();
	    driver.findElement(By.xpath("//a[contains(text(),'Alerts')]")).click();

	    String titleOfThePage = driver.getTitle();
	    System.out.println("Title of the alert page: " + titleOfThePage);

	    return titleOfThePage;
	} 

	/**@Test3
	 * about this method handleAlertsPopupValidateAnAlertsPopup() 
	 * @param : null
	 * @description : click on the ButtonToDisplayAnAlertBox then control switch in to alert popup and get the alert message and validate
	 * @return : String
	 * @author : Yaksha
	 */

	public String handleAlertsPopupAndValidateTheTextInsideAnAlertsPopup() throws Exception {
//		Write your logic here
		String alertPopUpMessage = "";

	    driver.findElement(By.xpath("//*[@id='OKTab']/button")).click();

	    Alert alert = driver.switchTo().alert();
	    alertPopUpMessage = alert.getText();
	    System.out.println("Alert popup Message: " + alertPopUpMessage);

	    alert.accept();
	    return alertPopUpMessage;
	}
	

	/**@Test4
	 * about this method clickOnRegisterLinkandFillTheForms() 
	 * @param : Map<String, String>
	 * @description : Click on the register and fill data in all fields
	 * @return : boolean
	 * @author : Yaksha
	 */

	public boolean clickOnRegisterLinkandFillTheForms(Map<String, String> expectedData) throws Exception {
//		Write your logic here
		 Boolean isFilled = false;
		    
		    driver.findElement(By.xpath("//*[@id=\"header\"]/nav/div/div[2]/ul/li[2]/a")).click();
		    
		   WebElement fname =  driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[1]/input"));
		   fname.sendKeys(expectedData.get("firstName"));
		   WebElement lname =  driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[2]/input"));
		   lname.sendKeys(expectedData.get("lastName"));
		   WebElement add =  driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[2]/div/textarea"));
		   add.sendKeys(expectedData.get("adds"));
		   WebElement email =  driver.findElement(By.xpath("//*[@id=\"eid\"]/input"));
		   email.sendKeys(expectedData.get("emaiI"));
		   WebElement ph =  driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[4]/div/input"));
		   ph.sendKeys(expectedData.get("phoneNo"));
		   
		   Thread.sleep(2000);
		   driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[5]/div/label[1]/input")).click();
		   driver.findElement(By.id("checkbox1")).click();
		   driver.findElement(By.id("checkbox2")).click();
		   driver.findElement(By.id("checkbox3")).click();
		   
		   return true;
		 	
	}

	/**@Test5
	 * about this method clickOnSelectCountryAndSelectEachCountry() 
	 * @param : null
	 * @description : refresh the page and click and country drop down and select all the country from the drop down
	 * @return : boolean
	 * @author : Yaksha
	 */
	
	public boolean clickOnSelectCountryAndSelectEachCountry() throws Exception {
//		Write your logic here
		 WebElement drop = driver.findElement(By.id("select2-country-container"));
		    drop.click();

		    Thread.sleep(1000); // small wait to let options load

		    WebElement option = driver.findElement(By.xpath("//*[@id='select2-country-results']/li[2]"));
		    option.click();

		    return true;
	}

	/**@Test6
	 * about this method selectEachCountryOneByOneFromCountryDrpdownAndValidate() 
	 * @param : null
	 * @description : refresh the page and click on country dropdown then select Australia and get the value and validate it 
	 * @return : String
	 * @author : Yaksha
	 */

	public String selectAustraliaInCountryDrpdownAndValidate() throws Exception {
//		Write your logic here
		driver.navigate().refresh();
	    WebElement drop = driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[10]/div/span/span[1]/span"));
	    drop.click();

	    Thread.sleep(1000);

	    WebElement australiaOption = driver.findElement(By.xpath("//*[@id=\"select2-country-results\"]/li[2]"));
	    australiaOption.click();

	    String getCountryNameFromCountryDropdown = driver.findElement(By.xpath("//*[@id=\"select2-country-results\"]/li[2]")).getText();

	    System.out.println("Fetch the selected Country Name: " + getCountryNameFromCountryDropdown);

	    return getCountryNameFromCountryDropdown;
	}
	
	/**@Test7
	 * about this method checkUncheckCheckBoxAndValidateThatCheckBox() 
	 * @param : null
	 * @description : check all the check boxes and validate hockey check box is selected or not
	 * @return : boolean
	 * @author : Yaksha
	 */
	public boolean checkUncheckCheckBoxAndValidateThatCheckBox() throws Exception {
//		Write your logic here
	    WebElement cricket = driver.findElement(By.id("checkbox1"));
	    WebElement movie = driver.findElement(By.id("checkbox2"));
	    WebElement hockey = driver.findElement(By.id("checkbox3"));

	    
	    cricket.click();
	    movie.click();
	    hockey.click();

	    
	    return hockey.isSelected();
	}

	/**@Test8
	 * about this method selecteachRadioButtonvalidateEachRadioButtonoptionShouldBeSelectableAttime() 
	 * @param : null
	 * @description :  select each Radio Button validate Each Radio Button option Should Be selectable At time
	 * @return : boolean
	 * @author : Yaksha
	 */
	public boolean selectRadioButtonvalidateRadioButtonOptionIsSelectable() throws Exception {
		WebElement male = driver.findElement(By.xpath("//*[@id='basicBootstrapForm']/div[5]/div/label[1]/input"));
	    WebElement female = driver.findElement(By.xpath("//*[@id='basicBootstrapForm']/div[5]/div/label[2]/input"));

	    
	    male.click();
	    if (!male.isSelected()) return false;

	    
	    female.click();
	    if (!female.isSelected() || male.isSelected()) return false;

	    return true; 

	}
	


	/**@Test9
	 * about this method selectYearMonthDate() 
	 * @param : null
	 * @description : select year,month and date in the dropdown using select class
	 * @return : return true if select year dropdown is present, else false
	 * @author : Yaksha
	 */

	public boolean selectYearMonthDate() throws Exception {
//		Write your logic here
		WebElement year = driver.findElement(By.id("yearbox"));
	    Select selectYear = new Select(year);
	    selectYear.selectByVisibleText("2002");

	    
	    WebElement month = driver.findElement(By.xpath("//*[@id='basicBootstrapForm']/div[11]/div[2]/select"));
	    Select selectMonth = new Select(month);
	    selectMonth.selectByVisibleText("June");

	   
	    WebElement day = driver.findElement(By.id("daybox"));
	    Select selectDay = new Select(day);
	    selectDay.selectByVisibleText("15");

	    
	    return year.isDisplayed();
	}
}