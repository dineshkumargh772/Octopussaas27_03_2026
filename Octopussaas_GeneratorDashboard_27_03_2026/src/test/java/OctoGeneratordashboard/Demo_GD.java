

package OctoGeneratordashboard;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Octopussaas.BaseUtility.Baseclass;
import com.Octopussaas.ObjectRepository.GeneratorDashboard;
import com.Octopussaass.WebdriverUtility.utilityclassobject;
import com.aventstack.extentreports.Status;
@Listeners(ListnerUtility.ListnerUilityImp.class)

public class Demo_GD extends Baseclass 

{
	@Test
	public void TC_001() throws InterruptedException {
		
	
GeneratorDashboard gd = new GeneratorDashboard(driver);
gd.getAddnew().click();
Thread.sleep(2000);
gd.getGenerator().click();
driver.quit();
System.out.println("Exit from application");
utilityclassobject.gettest().log(Status.INFO, "Successfully exit");
	}
}
