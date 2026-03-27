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
import com.Octopussaas.ObjectRepository.GeneratorManagentPage;
import com.Octopussaas.ObjectRepository.GeneretorInformation;
import com.Octopussaas.ObjectRepository.HomePage;
import com.Octopussaas.ObjectRepository.LoginPage;
import com.Octopussaas.ObjectRepository.RouteAssignment;
import com.Octopussaass.WebdriverUtility.javautility;
import com.Octopussaass.WebdriverUtility.utilityclassobject;
import com.Octopussaass.WebdriverUtility.webDriverutility;
import com.aventstack.extentreports.Status;

@Listeners(ListnerUtility.ListnerUilityImp.class)

public class TC_047Addroute extends Baseclass{
	ExcelUtility elib;
	javautility jlib;
	webDriverutility wlib;

	LoginPage lp;
	HomePage hp;
	RouteAssignment ras;
	GeneratorManagentPage gmp;
	GeneretorInformation gip;
	
	
	@Test
	public void TC_047AddRoute() throws InterruptedException, EncryptedDocumentException, IOException, AWTException
	{
		hp=new HomePage(driver);
		elib=new ExcelUtility();
		hp.getGeneratoemanag().click();
        gmp = new GeneratorManagentPage(driver);
       String gname = elib.getDataFromExcel("Generator", 1, 0);
        gmp.CharlieAccount(gname);
        ras=new RouteAssignment(driver);
         gip = new GeneretorInformation(driver);
         gip.Ellisebtn();
     	utilityclassobject.gettest().log(Status.INFO, "Route assignment page is displayed successfully");
     	
     	Thread.sleep(15000);
    	//WebElement ssr = rasp.getSSRbtn();
    	//wlib.scrollToelement(driver, ssr);
    	//ras=new RouteAssignment(driver);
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
    	
    	ras.ScopeOfWork();
    	utilityclassobject.gettest().log(Status.INFO, "Scope of work selected successfully");
    
    	ras.getClickoutside().click();
    	ras.getSowclick().click();
        Thread.sleep(2000);
        ras.IncreaseGalone();
    	ras.IncreaseGaltwo();
    	utilityclassobject.gettest().log(Status.INFO, "Scope of work increased successfully");
    	ras.decreasesevGalBioone();
    	utilityclassobject.gettest().log(Status.INFO, "Scope of work decreased successfully");
    	ras.getRequitepiccheckbox().click();
    	utilityclassobject.gettest().log(Status.INFO, "Require picture check box checked  successfully");
    	/*
    	//List<WebElement> schedules = driver.findElements( By.xpath("//div[contains(@class,'bg-gray-100 rounded-full')]"));
    	List<WebElement> scheduleservce = driver.findElements(By.xpath("//div[contains(@class,'bg-gray-100 rounded-full')]"));

    	System.out.println("Total schedules: " + scheduleservce.size());

    	if(scheduleservce.size() == 6) {
    	    System.out.println("All 6 schedules are displayed");
        	utilityclassobject.gettest().log(Status.INFO, "All 6 schedules are displayed");
    	} else {
    	    System.out.println("Schedules count mismatch");
    	}
    	
    	for(WebElement schedule : scheduleservce)
    	{
    	    String service = schedule.getText();

    	    boolean hasTime = service.matches(".*\\d{1,2}:\\d{2}.*");

    	    Assert.assertFalse(hasTime, "Office hours should not be displayed: " + service);
    	    System.out.println("Next service with office hours displayed successfully");
        	utilityclassobject.gettest().log(Status.INFO, "Next service with office hour displayed successfully");

    	}
    	
    	ras.AddRoute();
    	
    	Thread.sleep(7000);
    	utilityclassobject.gettest().log(Status.INFO, "Add route clicked successfully");
    	ras.getRemoveServiceSchedule().click();
    	ras.CancellationNOTe();
    	utilityclassobject.gettest().log(Status.INFO, "Service schedule deleted successfully");
*/

	}
	

}
