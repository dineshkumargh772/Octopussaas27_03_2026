package com.Octopussaas.ObjectRepository;

import java.awt.AWTException;
import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Octopussaass.WebdriverUtility.webDriverutility;

public class RouteAssignment {


	WebDriver driver;

	public RouteAssignment(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//div[@class='text-sm flex gap-5 items-center']")
	private WebElement addservice;
	@FindBy(id = "route")
	private WebElement routes;
	@FindBy(xpath = "//input[@placeholder='Search options...']")
	private WebElement placeholder;
	@FindBy(xpath = "//h6[contains(text(),'Reminders/Notifications')]")
	private WebElement flex;
	@FindBy(xpath = "//div[@class='ml-auto absolute top-0 right-0']")
	private WebElement addser;
	@FindBy(xpath = "(//div[@class='flex items-center gap-2'])[8]")
	private WebElement nayanroute;
	@FindBy(xpath = "(//span[contains(text(),'Route')])[2]")
	private WebElement Routedd;
	@FindBy(xpath = "//div[contains(text(),'Nayan Route')]")
	private WebElement nayan;
	@FindBy(xpath = "(//div[@role='combobox'])[2]")
	private WebElement servicetypedd;
	@FindBy(xpath = "//button[@id='service-input-1']")
	private WebElement ServiceType2;
	public WebElement getServiceType2() {
		return ServiceType2;
	}
	@FindBy(xpath = "//li[@role='option']")
	private WebElement medicalwaste;
	@FindBy(id  = "service-frequency")
	private WebElement servicefreq;
	@FindBy(xpath = "(//button[@id='service-frequency'])[2]")
	private WebElement servicefreq2;
	public WebElement getServicefreq2() {
		return servicefreq2;
	}
	@FindBy(xpath = "//div[contains(text(),'Multiple Times Weekly (MTW)')]")
	private WebElement mutli;
	@FindBy(xpath = "//span[contains(text(),'Select Weekdays')]")
	private WebElement selectweekday;
	@FindBy(xpath = "(//input[@type='checkbox'])[4]")
	private WebElement Thusday;
	@FindBy(xpath = "(//input[@type='checkbox'])[5]")
	private WebElement Friday;
	@FindBy(xpath = "(//input[@type='checkbox'])[6]")
	private WebElement Satday;
	@FindBy(xpath = "(//input[@type='checkbox'])[7]")
	private WebElement Sunday;
	@FindBy(xpath = "//span[contains(text(),'Service Scope Of Work (SOW)')]")
	private WebElement scopeofwrk;
	@FindBy(xpath = "(//div[@class='flex items-center gap-1 overflow-x-hidden py-1 pl-2 w-full'])[4]")
	private WebElement scopeOfWork2;
	public WebElement getScopeOfWork2() {
		return scopeOfWork2;
	}
	@FindBy(xpath = "(//input[@type='checkbox'])[15]")
	private WebElement seventeengalCheck;
	@FindBy(xpath = "(//input[@type='checkbox'])[16]")
	private WebElement EighteengalCheck;
	@FindBy(xpath = "//div[@class='react-datepicker__input-container']")
	private WebElement calendar;
	@FindBy(xpath = "(//div[contains(text(),'10')])[1]")                 //remember to change date
	private WebElement todaytdate;
	@FindBy(xpath = "(//div[@class='relative w-2/3']/descendant::button[@type='button'])[1]")
	private WebElement galoneinc;
	@FindBy(xpath = "(//div[@class='relative w-2/3']/descendant::button[@type='button'])[3]")
	private WebElement galtwoinc;
	@FindBy(xpath = "//button[contains(text(),'Add to Route')]")
	private WebElement addroutebtn;
	@FindBy(xpath = "//a[contains(text(),'Price Book')]")
	private WebElement pricebook;
	@FindBy(xpath = "(//button[@type='button'])[3]")
	private WebElement togglebtn;
	@FindBy(xpath = "//h6[@title='Generator Name']")
	private WebElement generatorname;
	@FindBy(xpath = "//span[@class='text-cardTextGray']")
    private WebElement genAddress;
	@FindBy(xpath = "//h6[.//span and contains(text(),'Created Date')]/span")
	private WebElement createddate;
	@FindBy(xpath = "//button[@id='tag-add-button']")
	private WebElement addtagbtn;
	@FindBy(xpath = "//div[@id='tag-options-list']//label")
	private  WebElement taglist;
	@FindBy(xpath = "//button[contains(text(),'Go Back to Generator Profile')]")
	private WebElement GobacktorouteAssignmentpageBtn;
	@FindBy(xpath = "//div[contains(@class,'marker-container')]//*[name()='svg']")
	private WebElement starsymbol;
	@FindBy(xpath = "//p[@class='text-base font-semibold']")
	private WebElement mapGenName;
	@FindBy(xpath = "(//button[.//*[name()='svg']])[17]")
	private WebElement plusIconinMap;
	@FindBy(xpath = "(//button[.//*[name()='svg']])[18]")
	private WebElement minusicon;
	@FindBy(xpath = "//input[@placeholder='Select Subcontractor']")
	private WebElement subcontractor;
	@FindBy(xpath = "//button[@id='service-frequency']")
	private WebElement servicefrequencydd;
	@FindBy(xpath = "//span[contains(text(),'Subcontractor Service Request (SSR)')]")
	private WebElement SSRbtn;
	@FindBy(xpath = "//span[contains(text(),'Add a Service')]")
	private WebElement AddServicebtn;
	@FindBy(xpath = "//button[@id='route']")
	private WebElement Routedropdown;
	public WebElement getRoutedropdown() {
		return Routedropdown;
	}
	@FindBy(xpath = "//input[@placeholder='Search options...']")
	private WebElement routetextfield;
	@FindBy(xpath = "//li[@role='option']")
	private WebElement nayanname;
	@FindBy(xpath = "//button[@id='service-frequency']")
	private WebElement servicefrequency;
	@FindBy(xpath = "//span[contains(text(),'Scope Of Work (SOW)')]")
	private WebElement clickoutside;
	@FindBy(xpath = "//label[contains(text(),'Default Disposal Facility')]")
	private WebElement defaultdisposalFacility;
	@FindBy(xpath = "(//div[@class='relative flex items-center  my-2 '])[3]")
	private WebElement defaultdisposalDD;
	@FindBy(xpath = "//div[contains(text(),'Bio Sharps Transfer')]")
	private WebElement biosharftrans;
	@FindBy(xpath = "//button[@id='service-duration']")
	private WebElement serviceduration;
	@FindBy(xpath = "//div[contains(text(),'10 minutes')]")
	private WebElement tenmin;
	@FindBy(xpath = "(//span[contains(text(),'Scope Of Work (SOW)')])[2]")
	private WebElement scopofworkdd;
	@FindBy(xpath = "(//span[contains(text(),'Scope Of Work (SOW)')])[2]")
	private WebElement sowclick;
	@FindBy(xpath = "(//p[contains(text(),'Service Type *')])[2]")
	private WebElement serviceType22;
	
	@FindBy(xpath = "(//button[@type='button'])[26]")
	private WebElement decreasebtn;
	@FindBy(xpath = "//input[@type='checkbox']")
	private WebElement Requitepiccheckbox;
	@FindBy(xpath = "//button[contains(text(),'Add to Route')]")
	private WebElement AddRoutebuttn;
	@FindBy(xpath = "//label[text()='Established Date']/following::div[contains(@class,'bg-gray-100')][1]")
	private WebElement Establisdate;
	@FindBy(xpath = "//button[contains(text(),'Remove service schedule')]")
	private WebElement RemoveServiceSchedule;
	@FindBy(xpath = "(//textarea[@rows='3'])[1]")
	private WebElement CancellationNotetxtarea;
	@FindBy(xpath = "//textarea[@rows='3']")
	private WebElement cancellationtxtarea2;
	public WebElement getCancellationtxtarea2() {
		return cancellationtxtarea2;
	}
	@FindBy(xpath = "//button[contains(text(),'Remove Schedule')]")
	private WebElement removescheduleBtn;
	@FindBy(xpath = "(//button[contains(text(),'Remove Schedule')])[2]")
	private WebElement removeschedule2;
	public WebElement getRemoveschedule2() {
		return removeschedule2;
	}
	@FindBy(xpath = "(//button[contains(text(),'Update')])[1]")
	private WebElement Updatebtn;
	@FindBy(xpath = "//button[contains(text(),'Update Schedule')]")
	private WebElement Updateschedule;
	@FindBy(xpath = "//span[contains(text(),'Add a Service')]")
	private WebElement AddserviceBtnt;
	@FindBy(xpath = "(//button[@id='route'])[2]")
	private WebElement Routetwo;
	@FindBy (xpath = "(//button[@id='route'])[2]")
	private WebElement route2;
	@FindBy(xpath = "(//label[contains(text(),'Anchor Date')]/following::div[contains(@class,'bg-inputBg')])[4]")
	private WebElement calendar2;
	@FindBy(xpath = "(//div[@class='relative flex items-center  my-2 '])[8]")
	private WebElement disposalfacility2;
	@FindBy(xpath = "//div[@class='flex gap-2 flex-wrap']")
	private WebElement Clickout2;
	@FindBy(xpath = "(//button[contains(text(),'Remove service schedule')])[2]")
	private WebElement RemoveServiceschedule2;
	@FindBy(xpath = "//input[@id='24-hour-notice']")
	private WebElement hrCheckbox24;
	@FindBy(xpath = "//input[@id='same-day-notice']")
	private WebElement samedaycheckbox;
	@FindBy(xpath = "//h6[contains(text(),'Generator Service Instructions')]")
	private WebElement genratorServiceInstr;
	@FindBy(xpath = "//textarea[@id='delivery-note-(del)']")
	private WebElement deliveryNote;
	@FindBy(xpath = "//textarea[@id='service-instructions']")
	private WebElement ServiceInstructionTextsrea;
	@FindBy(xpath = "//textarea[@id='location-of-waste-(loc)']")
	private WebElement locationOfwaste;
	
	public WebElement getLocationOfwaste() {
		return locationOfwaste;
	}
	public WebElement getServiceInstructionTextsrea() {
		return ServiceInstructionTextsrea;
	}
	public WebElement getDeliveryNote() {
		return deliveryNote;
	}
	public WebElement getSamedaycheckbox() {
		return samedaycheckbox;
	}
	public WebElement getGenratorServiceInstr() {
		return genratorServiceInstr;
	}
	public WebElement getHrCheckbox24() {
		return hrCheckbox24;
	}
	public WebElement getRemoveServiceschedule2() {
		return RemoveServiceschedule2;
	}
	public WebElement getClickout2() {
		return Clickout2;
	}
	public WebElement getDisposalfacility2() {
		return disposalfacility2;
	}
	public WebElement getCalendar2() {
		return calendar2;
	}
	public WebElement getServiceType22() {
		return serviceType22;
	}
	public WebElement getRoute2() {
		return route2;
	}
	public WebElement getRoutetwo() {
		return Routetwo;
	}
	public WebElement getAddserviceBtnt() {
		return AddserviceBtnt;
	}
	public WebElement getUpdateschedule() {
		return Updateschedule;
	}
	public WebElement getUpdatebtn() {
		return Updatebtn;
	}
	public WebElement getRemovescheduleBtn() {
		return removescheduleBtn;
	}
	public WebElement getCancellationNotetxtarea() {
		return CancellationNotetxtarea;
	}
	public WebElement getRemoveServiceSchedule() {
		return RemoveServiceSchedule;
	}
	public WebElement getEstablisdate() {
		return Establisdate;
	}
	public WebElement getAddRoutebuttn() {
		return AddRoutebuttn;
	}
	public WebElement getRequitepiccheckbox() {
		return Requitepiccheckbox;
	}
	public WebElement getDecreasebtn() {
		return decreasebtn;
	}
	public WebElement getSowclick() {
		return sowclick;
	}
	public WebElement getScopofworkdd() {
		return scopofworkdd;
	}
	public WebElement getTenmin() {
		return tenmin;
	}
	public WebElement getServiceduration() {
		return serviceduration;
	}
	public WebElement getBiosharftrans() {
		return biosharftrans;
	}
	public WebElement getDefaultdisposalDD() {
		return defaultdisposalDD;
	}
	public WebElement getDefaultdisposalFacility() {
		return defaultdisposalFacility;
	}
	public WebElement getClickoutside() {
		return clickoutside;
	}
	public WebElement getServicefrequency() {
		return servicefrequency;
	}
	public WebElement getNayanname() {
		return nayanname;
	}
	public WebElement getRoutetextfield() {
		return routetextfield;
	}
	public WebElement getRoutes() {
		return routes;
	}
	public WebElement getAddServicebtn() {
		return AddServicebtn;
	}
	public WebElement getServicefrequencydd() {
		return servicefrequencydd;
	}
	public WebElement getSubcontractor() {
		return subcontractor;
	}
	public WebElement getMinusicon() {
		return minusicon;
	}

	
	
	
	public WebElement getSSRbtn() {
		return SSRbtn;
	}
	public WebElement getPlusIconinMap() {
		return plusIconinMap;
	}
	public WebElement getMapGenName() {
		return mapGenName;
	}
	public WebElement getStarsymbol() {
		return starsymbol;
	}
	public WebElement getGobacktorouteAssignmentpageBtn() {
		return GobacktorouteAssignmentpageBtn;
	}
	public WebElement getTaglist() {
		return taglist;
	}
	public WebElement getAddtagbtn() {
		return addtagbtn;
	}
	public WebElement getCreateddate() {
		return createddate;
	}
	public WebElement getGenAddress() {
		return genAddress;
	}
	public WebElement getGeneratorname() {
		return generatorname;
	}
	public WebElement getTogglebtn() {
		return togglebtn;
	}
	public WebElement getPricebook() {
		return pricebook;
	}
	public WebElement getAddroutebtn() {
		return addroutebtn;
	}
	public WebElement getGaloneinc() {
		return galoneinc;
	}
	public WebElement getGaltwoinc() {
		return galtwoinc;
	}
	public WebElement getTodaytdate() {
		return todaytdate;
	}
	public WebElement getCalendar() {
		return calendar;
	}
	public WebElement getSeventeengalCheck() {
		return seventeengalCheck;
	}
	public WebElement getEighteengalCheck() {
		return EighteengalCheck;
	}
	public WebElement getScopeofwrk() {
		return scopeofwrk;
	}
	public WebElement getFriday() {
		return Friday;
	}
	public WebElement getSatday() {
		return Satday;
	}
	public WebElement getSunday() {
		return Sunday;
	}
	public WebElement getThusday() {
		return Thusday;
	}
	public WebElement getSelectweekday() {
		return selectweekday;
	}
	public WebElement getMutli() {
		return mutli;
	}
	public WebElement getServicefreq() {
		return servicefreq;
	}
	public WebElement getMedicalwaste() {
		return medicalwaste;
	}
	public WebElement getServicetypedd() {
		return servicetypedd;
	}
	public WebElement getNayan() {
		return nayan;
	}
	public WebElement getRoutedd() {
		return Routedd;
	}
	public WebElement getNayanroute() {
		return nayanroute;
	}
	public WebElement getAddser() {
		return addser;
	}
	public WebElement getFlex() {
		return flex;
	}
	public WebElement getPlaceholder() {
		return placeholder;
	}
	public WebElement getRoute() {
		return routes;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getAddservice() {
		return addservice;
	}
	public void AddService() throws InterruptedException
	{
		
		Actions act = new Actions(driver);
		act.scrollToElement(flex).perform();
		Thread.sleep(10000);

		addser.click();
	
		
	}
	public void Route1() throws AWTException, InterruptedException
	{
		Actions act1 = new Actions(driver);
	
		Routedd.click();
		act1.moveToElement(placeholder).sendKeys("Nayan Route").perform();
		act1.moveToElement(nayan).click().perform();
		
	}
	public void Route2()
	{
		Actions act1 = new Actions(driver);
		
		route2.click();
		act1.moveToElement(placeholder).sendKeys("Nayan Route").perform();
		act1.moveToElement(nayan).click().perform();
	}
	public void ServiceType() throws InterruptedException
	{
		//Actions act1 = new Actions(driver);
		Thread.sleep(2000);
		servicetypedd.click();
		
		
		Actions act1 = new Actions(driver);
		act1.moveToElement(medicalwaste).click().perform();

	}
	public void ServiceType2()
	{
		ServiceType2.click();
		Actions act1 = new Actions(driver);
		act1.moveToElement(medicalwaste).click().perform();

	}
	public void ServiceFrequency() throws InterruptedException
	{
		servicefreq.click();
		Actions act1 = new Actions(driver);
		act1.moveToElement(mutli).click().perform();
		Thread.sleep(2000);

	}
	public void Servicefreq2() throws InterruptedException
	{
		servicefreq2.click();
		Actions act1 = new Actions(driver);
		act1.moveToElement(mutli).click().perform();
		Thread.sleep(2000);
	}
	public void SelectWeekDay()
	{
		selectweekday.click();
		Thusday.click();
		Friday.click();
		Satday.click();
		Sunday.click();
	}
	public void selectweekday2()
	{
		selectweekday.click();
		Thusday.click();
		Friday.click();
		Satday.click();
		Sunday.click();
	
	}
	public void ScopeOfWork() throws InterruptedException
	{
		Thread.sleep(2000);
		scopeofwrk.click();
		Thread.sleep(2000);
		Actions act1 = new Actions(driver);
		act1.moveToElement(seventeengalCheck).perform();
		seventeengalCheck.click();
		act1.moveToElement(EighteengalCheck).perform();
		EighteengalCheck.click();
		//sowclick.click();
		
	}
	public void ScopeOfWork2() throws InterruptedException
	{
		
		scopeOfWork2.click();
		Actions act1 = new Actions(driver);
		act1.moveToElement(seventeengalCheck).click().perform();
		Clickout2.click();
	}
	public void AnchorDate() 
	{
		getCalendar().click();

	    LocalDate today = LocalDate.now();
	    String day = String.valueOf(today.getDayOfMonth());

	    driver.findElement(By.xpath("//*[text()='"+day+"']")).click();
		
	}
	public void Anchordate2()
	{
		calendar2.click();
		 LocalDate today = LocalDate.now();
		    String day = String.valueOf(today.getDayOfMonth());

		    driver.findElement(By.xpath("//*[text()='"+day+"']")).click();
	}
	
	public void defaultdisposaldd()
	{
		defaultdisposalDD.click();
		Actions act5 = new Actions(driver);
		act5.moveToElement(biosharftrans).click().perform();
		//biosharftrans.click();
	}
	public void disposalfacility2()
	{
		disposalfacility2.click();
		Actions act5 = new Actions(driver);
		act5.moveToElement(biosharftrans).click().perform();
	}
	public void IncreaseGalone()
	{
		galoneinc.click();
		galoneinc.click();
		galoneinc.click();
	}
	public void IncreaseGaltwo()
	{
		galtwoinc.click();
		galtwoinc.click();
		galtwoinc.click();
	}
	public void decreasesevGalBioone()
	{
		decreasebtn.click();
		decreasebtn.click();
	}
	public void AddRoute() throws InterruptedException
	{
		Thread.sleep(2000);
		Actions act1 = new Actions(driver);
         act1.scrollToElement(addroutebtn).perform();
		addroutebtn.click();
	}
	public void PriceBook()
	{
		pricebook.click();
	}
	public void ViewModeToggleBtn()
	{
		togglebtn.click();
	
	}
	public String GeneratorName()
	{
		String txt = generatorname.getText();
		return txt;
	}
	public void NayanRoute()
	{
		Routedropdown.click();
		routetextfield.sendKeys("Nayan Route");
		webDriverutility wlib = new webDriverutility();
		wlib.mousemoveonElement(driver, nayanname);
		nayanname.click();
		
		
		}
	public void ServiceDuration()
	{
		serviceduration.click();
		tenmin.click();
	
	}
	public void ScopeOfworko()
	{
		scopofworkdd.click();
	}
	public void CancellationNOTe()
	{
	
		CancellationNotetxtarea.sendKeys("delete this ");
		removescheduleBtn.click();
	}
	public void CancellationNOTe2()
	{
	
		cancellationtxtarea2.sendKeys("delete this ");
		removeschedule2.click();
	}
	public void AddserviceSecondBtn()
	{
		Actions act = new Actions(driver);
		act.scrollToElement(AddserviceBtnt).perform();
		AddserviceBtnt.click();
	}
   public void DeliveryNOte(String DelNote)
   {
	   deliveryNote.sendKeys(DelNote);
   }
   public void ServiceInstructionTextReaFlield(String InstructionNote)
   {
	   ServiceInstructionTextsrea.click();
	   ServiceInstructionTextsrea.sendKeys(Keys.CONTROL + "a");
	   ServiceInstructionTextsrea.sendKeys(Keys.DELETE);
	   ServiceInstructionTextsrea.sendKeys(InstructionNote);

   }
   public void LocationTextareaField(String LOC)
   {
	   locationOfwaste.click();
	   locationOfwaste.sendKeys(Keys.CONTROL + "a");
	   locationOfwaste.sendKeys(Keys.DELETE);
	   locationOfwaste.sendKeys(LOC);
   }
	}
