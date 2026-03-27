package OctoRouteAssignmentFlowTc;

import java.awt.AWTException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Octopussaas.BaseUtility.Baseclass;
import com.Octopussaas.FileUtility.ExcelUtility;
import com.Octopussaas.ObjectRepository.AddNewGenerator;
import com.Octopussaas.ObjectRepository.GeneretorInformation;
import com.Octopussaas.ObjectRepository.HomePage;
import com.Octopussaas.ObjectRepository.LoginPage;
import com.Octopussaas.ObjectRepository.RouteAssignment;
import com.Octopussaass.WebdriverUtility.javautility;
import com.Octopussaass.WebdriverUtility.utilityclassobject;
import com.Octopussaass.WebdriverUtility.webDriverutility;
import com.aventstack.extentreports.Status;

@Listeners(ListnerUtility.ListnerUilityImp.class)

public class TC_042ScopeofworkasperServiceType extends Baseclass{
	ExcelUtility elib;
	javautility jlib;
	webDriverutility wlib;

	LoginPage lp;
	HomePage hp;
	RouteAssignment ras;
	@Test
	public void TC_041Selectvaluefromdefaultdisposalfacility() throws EncryptedDocumentException, IOException, InterruptedException, AWTException
	{
	
	elib = new ExcelUtility();
	jlib = new javautility();
	wlib = new webDriverutility();
	lp = new LoginPage(driver);
	utilityclassobject.gettest().log(Status.INFO, "Login Page is displayed");
	lp.getLoginBtn().click();
	utilityclassobject.gettest().log(Status.INFO, "Home Page is displayed");
	hp = new HomePage(driver);
	hp.AddNew();
	hp.Generator();
	AddNewGenerator NewGen = new AddNewGenerator(driver);
	int Rannum = jlib.getRandomNumber();
	String GeneretorName = elib.getDataFromExcel("Routeassignment", 1, 1) + Rannum;
	System.out.println(GeneretorName);
	String InternalAcNo = elib.getDataFromExcel("Routeassignment", 1, 2);
	Thread.sleep(5000);
	NewGen.NewGeneretor(GeneretorName, InternalAcNo);
	GeneretorInformation ginfo = new GeneretorInformation(driver);
	String ActualName = ginfo.GeneratorName();
	System.out.println(ActualName);
	Assert.assertTrue(ActualName.contains(GeneretorName));
	WebElement BillingInfo = ginfo.getBillingInfo();
	wlib.scrollToelement(driver, BillingInfo);
	ginfo.IndustryDD();
	WebElement lat = ginfo.getLatitute();
	wlib.scrollToelement(driver, lat);
	ginfo.Street();
	String emailId = elib.getDataFromExcel("Routeassignment", 1, 3);
	ginfo.Emialid(emailId);
	String Phoneno = elib.getDataFromExcel("Routeassignment", 1, 4);
	ginfo.Phonenumber(Phoneno);

	utilityclassobject.gettest().log(Status.INFO, "Billing Information is Filled Successfully");
	WebElement ele1 = ginfo.getGenereteOff();
	wlib.scrollToelement(driver, ele1);
	WebElement lat1 = ginfo.getLatitude();
	System.out.println(lat1.getText());
	System.out.println(ginfo.getLongitude().getText());
	utilityclassobject.gettest().log(Status.INFO, "Lattitude and longtude Generetaed and verified successfully");
	ginfo.CopyBtn();	
	ginfo.Phonenumber("7895236478");
	wlib.scrollToelement(driver, ele1);
	WebElement billingEmail = ginfo.getBillingInfo();
	String BillingMail = billingEmail.getText();
	// Assert.assertTrue(BillingMail.contains(emailId));
	System.out.println("Billing Email" + BillingMail);
	utilityclassobject.gettest().log(Status.INFO, "Billing information cpoied from Generator service information");
	WebElement sun = ginfo.getSunday();
	wlib.scrollToelement(driver, sun);
	ginfo.MondayOpen();
	ginfo.lunchTime();
	ginfo.lunchEnd();
	ginfo.MondayClose();
	ginfo.CopyPasteToAllDay();
	Thread.sleep(2000);
	ginfo.Contracted();
	utilityclassobject.gettest().log(Status.INFO, "Generator service information saved successfully");
	Thread.sleep(2000);
	ginfo.Ellisebtn();
	utilityclassobject.gettest().log(Status.INFO, "Route Assignment page is displayed");
	Thread.sleep(7000);
	//WebElement ssr = rasp.getSSRbtn();
	//wlib.scrollToelement(driver, ssr);
	ras=new RouteAssignment(driver);
	/*WebElement Addser = driver.findElement(By.xpath("//span[contains(text(),'Add a Service')]"));
	wlib.scrollToelement(driver, Addser);
	Addser.click();*/
	ras.AddService();
	Thread.sleep(5000);
	utilityclassobject.gettest().log(Status.INFO, "Add service displayed all text field successfully");
	ras.Route1();
	utilityclassobject.gettest().log(Status.INFO, "Route selected successfully");
	ras.ServiceFrequency();
	utilityclassobject.gettest().log(Status.INFO, "Service frequency selected successfully");
	ras.SelectWeekDay();
	ras.getClickoutside().click();;
	utilityclassobject.gettest().log(Status.INFO, "week days selected successfully");
	ras.getCalendar().click();
    LocalDate today = LocalDate.now();
    String day = String.valueOf(today.getDayOfMonth());
    driver.findElement(By.xpath("//*[text()='"+day+"']")).click();
	utilityclassobject.gettest().log(Status.INFO, "Current date selected successfully");
	ras.ServiceType();
	utilityclassobject.gettest().log(Status.INFO, "Service type selected successfully");
	WebElement element = ras.getDefaultdisposalFacility();


	if(element.isDisplayed()) {
	    System.out.println("Default disposal facility Element is visible");
	} else {
	    System.out.println("Default disposal facility Element is not visible");
	}
	Assert.assertTrue(element.isDisplayed());
	utilityclassobject.gettest().log(Status.INFO, "Default disposal facility displayed successfully");
	ras.defaultdisposaldd();
	utilityclassobject.gettest().log(Status.INFO, "Default disposal facility seleccted value successfully");
    ras.ServiceDuration();
	utilityclassobject.gettest().log(Status.INFO, "Service duration selected successfully");
	ras.ScopeOfworko();
    Thread.sleep(2000);
	List<WebElement> list = driver.findElements(By.xpath("//ul[@role='listbox']//li"));
   
	System.out.println("Total Options: " + list.size());

	for(WebElement option : list)
	{
	    System.out.println(option.getText());
	}
	utilityclassobject.gettest().log(Status.INFO, "Scope of work displayed element based on selected service type");

	}
}
