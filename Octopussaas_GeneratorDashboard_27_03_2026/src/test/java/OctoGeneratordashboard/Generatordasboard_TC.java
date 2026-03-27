package OctoGeneratordashboard;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Octopussaas.ObjectRepository.GeneratorDashboard;

@Listeners(ListnerUtility.ListnerUilityImp.class)


public class Generatordasboard_TC {
	WebDriver driver;
	String url = "https://dev.octopussaas.com/";
	String emailId = "henry@test.com";
	String passwordText = "Nayan123!@";
	private String tagName;
	private WebElement nextServiceNA;
	private CharSequence naElements;

	@BeforeClass
	public void setup() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).sendKeys(emailId);
		driver.findElement(By.xpath("//input[@placeholder='Enter password']")).sendKeys(passwordText);
		driver.findElement(By.xpath("//button[contains(text(),'Log In')]")).click();
		System.out.println("Login successful!");
		Thread.sleep(10000);
	}

//	@Test()
//	public void TC_001_002() throws InterruptedException {
//		WebElement element = driver.findElement(By.xpath("//h6[@title='Generator Management']"));
//		element.click();
//		driver.findElement(By.xpath("//h6[text()='Add New']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//li[@role='menuitem' and text()='Generator']")).click();
//		// Generate random name
//		int randomNumber = (int) (Math.random() * 10000);
//		String generatorName = "Generator_" + randomNumber;
//		// Enter generator name
//		driver.findElement(By.xpath("//input[@placeholder='Enter generator name']")).sendKeys(generatorName);
//		// Click submit
//		driver.findElement(By.xpath("//button[@type='submit' and normalize-space()='Add new generator']")).click();
//		Thread.sleep(20000);
//		// 1. Click on input field
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		WebElement parentInput = wait.until(
//				ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Add parent generator']")));
//		parentInput.click();
//		// 2. Wait for all dropdown options to appear
//		java.util.List<WebElement> options = wait
//				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//li[@role='option']")));
//
//		// 3. Select a random option
//		if (options.size() > 0) {
//			Random rand = new Random();
//			WebElement randomOption = options.get(rand.nextInt(options.size())); // pick random
//
//			String selectedParent = randomOption.getText();
//			System.out.println("Selected Parent Account: " + selectedParent);
//
//			// 4. Click the random option
//			randomOption.click();
//		}
//		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//		WebElement dashboardLink = wait1
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'generator-dashboard')]")));
//
//		dashboardLink.click();
//		Thread.sleep(20000);
//	}

	@Test
	public void TC_003_TC_004_TC_005_EndToEnd() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Random rand = new Random();
		// -------- Navigate to Generator Management --------
		WebElement generatorManagement = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//a[.//h6[normalize-space()='Generator Management']]")));
		generatorManagement.click();
		// -------- Wait for generator list --------
		wait.until(driver -> driver
				.findElements(
						By.xpath("//a[contains(@href,'/admin/generators/') and contains(@href,'generator-dashboard')]"))
				.size() > 0);
		// -------- Search Generator --------
		WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//input[@placeholder='Search by Name, Phone Number, Email, or Address']")));
		searchInput.clear();
		searchInput.sendKeys("CA Waste Services");
		searchInput.sendKeys(Keys.ENTER);
		// -------- Wait for filtered results --------
		wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath("//a[contains(@href,'/generator-dashboard')]"), 0));
		// -------- Get generator list --------
		List<WebElement> generatorLinks = driver.findElements(By.xpath("//a[contains(@href,'/generator-dashboard')]"));
		if (generatorLinks.isEmpty()) {
			throw new RuntimeException("No generators found!");
		}
		// -------- Select RANDOM generator --------
		int randomIndex = rand.nextInt(generatorLinks.size());
		generatorLinks = driver.findElements(By.xpath("//a[contains(@href,'/generator-dashboard')]"));
		WebElement randomGenerator = generatorLinks.get(randomIndex);
		System.out.println("Opening generator index: " + randomIndex);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", randomGenerator);
		wait.until(ExpectedConditions.elementToBeClickable(randomGenerator)).click();
		// ================== CHILD DROPDOWN ==================
		List<WebElement> childDropdownList = driver.findElements(By.id("child-dropdown-button"));
		if (!childDropdownList.isEmpty()) {
			WebElement childDropdownButton = childDropdownList.get(0);
			wait.until(ExpectedConditions.visibilityOf(childDropdownButton));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
					childDropdownButton);
			wait.until(ExpectedConditions.elementToBeClickable(childDropdownButton)).click();
			// -------- Wait for child options --------
			By childOptionsLocator = By.cssSelector("#child-dropdown-options li:not(#child-dropdown-children-label)");
			wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(childOptionsLocator, 0));
			List<WebElement> childOptions = driver.findElements(childOptionsLocator);
			// -------- Select RANDOM child --------
			int childIndex = rand.nextInt(childOptions.size());
			WebElement randomChild = childOptions.get(childIndex);
			String selectedChildName = randomChild.getText().trim();
			System.out.println("Selected Child: " + selectedChildName);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", randomChild);
			wait.until(ExpectedConditions.elementToBeClickable(randomChild)).click();
			// -------- Verify dropdown updated --------
			wait.until(ExpectedConditions.textToBePresentInElement(childDropdownButton, selectedChildName));
			System.out.println("✅ Child selection verified");
			// ================== TC_005 VALIDATION ==================
			WebElement accountName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1")));
			String displayedAccountName = accountName.getText().trim();
			System.out.println("Displayed Account: " + displayedAccountName);
			// -------- Assertion for account info --------
			if (!displayedAccountName.contains(selectedChildName)) {
				throw new AssertionError("❌ Account information NOT updated after selecting child!");
			}
			System.out.println("✅ Account information updated correctly");
		} else {
			System.out.println("⚠ No child dropdown available for selected generator");
		}
		Thread.sleep(50000);

	}

//	@Test(dependsOnMethods = "TC_003_TC_004_TC_005_EndToEnd")
//	public void TC_006_Verify_IN_OUT_Badge() throws InterruptedException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		// Locate badge with text IN or OUT
//		WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
//				"//div[contains(@class,'rounded-full') and (normalize-space()='IN' or normalize-space()='OUT')]")));
//		String badgeText = badge.getText().trim();
//		System.out.println("Badge Displayed: " + badgeText);
//		// Assertion
//		if (!(badgeText.equals("IN") || badgeText.equals("OUT"))) {
//			throw new AssertionError("❌ Badge is neither IN nor OUT");
//		}
//		System.out.println("✅ Badge verification successful");
//		Thread.sleep(10000);
//	}
//
//	@Test(dependsOnMethods = "TC_006_Verify_IN_OUT_Badge")
//	public void TC_007_Verify_CreatedDate_Matching() throws InterruptedException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		By createdDateLocator = By.xpath("//h6[contains(normalize-space(),'Created Date')]//span");
//		// Wait for element
//		WebElement createdDate = wait.until(ExpectedConditions.visibilityOfElementLocated(createdDateLocator));
//		String dateValue = createdDate.getText().trim();
//		System.out.println("Created Date: " + dateValue);
//		// Validate it's not empty
//		Assert.assertFalse(dateValue.isEmpty(), "❌ Created Date is empty");
//		System.out.println("✅ Created Date is displayed correctly");
//		Thread.sleep(10000);
//	}
//
//	@Test(dependsOnMethods = "TC_007_Verify_CreatedDate_Matching")
//	public void TC_008_Verify_Generator_Address_Displayed() throws InterruptedException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		// -------- Locate address element --------
//		By addressLocator = By.cssSelector("p[title='Service Address']");
//		WebElement addressElement = wait.until(ExpectedConditions.visibilityOfElementLocated(addressLocator));
//		// -------- Verify it is displayed --------
//		Assert.assertTrue(addressElement.isDisplayed(), "❌ Address is not displayed");
//		// -------- Get and print address --------
//		String displayedAddress = addressElement.getText().trim();
//		System.out.println("Generator Address: " + displayedAddress);
//		// -------- Optional validation --------
//		Assert.assertFalse(displayedAddress.isEmpty(), "❌ Address text is empty");
//		System.out.println("✅ Generator address displayed successfully");
//		Thread.sleep(10000);
//	}
//
//	@Test(dependsOnMethods = "TC_008_Verify_Generator_Address_Displayed")
//	public void TC_009_TC_010_TC_011_Add_And_Remove_Tag() throws InterruptedException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		Random rand = new Random();
//		// -------- Click Add Tag --------
//		WebElement addTagButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("tag-add-button")));
//		addTagButton.click();
//		// -------- Get all checkboxes --------
//		List<WebElement> checkboxes = wait
//				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//input[@type='checkbox']")));
//		// -------- Select random checkbox --------
//		WebElement randomCheckbox = checkboxes.get(rand.nextInt(checkboxes.size()));
//		// 🔥 Capture tag name BEFORE click
//		String tagName = randomCheckbox.findElement(By.xpath("..")).getText().trim();
//		System.out.println("Selected Tag: " + tagName);
//		randomCheckbox.click();
//		// -------- Click Apply --------
//		WebElement applyButton = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Apply']")));
//		((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyButton);
//		System.out.println("✅ Tag added");
//		// -------- Wait until tag appears --------
//		By addedTagLocator = By.xpath("//span[contains(text(),'" + tagName + "')]");
//		wait.until(ExpectedConditions.visibilityOfElementLocated(addedTagLocator));
//		// ================= REMOVE TAG =================
//		// -------- Locate remove button --------
//		By removeTagLocator = By.xpath("//span[contains(text(),'" + tagName + "')]/following-sibling::button");
//		WebElement removeTagButton = wait.until(ExpectedConditions.elementToBeClickable(removeTagLocator));
//		// -------- Click remove --------
//		((JavascriptExecutor) driver).executeScript("arguments[0].click();", removeTagButton);
//		System.out.println("✅ Tag removed: " + tagName);
//		// -------- Verify removed --------
//		wait.until(ExpectedConditions.invisibilityOfElementLocated(addedTagLocator));
//		System.out.println("✅ Tag removal verified successfully");
//		Thread.sleep(10000);
//	}
//
//	@Test(dependsOnMethods = "TC_009_TC_010_TC_011_Add_And_Remove_Tag")
//	public void TC_12_Select_Two_Tags_And_Apply() {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		// ================= CLICK ADD TAG =================
//		WebElement addTagButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("tag-add-button")));
//		addTagButton.click();
//		// ================= WAIT TAG LIST =================
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='checkbox']")));
//		// ================= FETCH CHECKBOXES =================
//		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
//		if (checkboxes.size() < 2) {
//			throw new RuntimeException("Less than 2 tags available");
//		}
//		List<String> tagNames = new ArrayList<>();
//		// ================= SELECT 1st & 2nd TAG =================
//		for (int i = 0; i < 2; i++) {
//			List<WebElement> freshCheckboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
//			WebElement checkbox = freshCheckboxes.get(i);
//			WebElement parent = checkbox.findElement(By.xpath("./ancestor::label | ./ancestor::div"));
//			js.executeScript("arguments[0].scrollIntoView(true);", parent);
//			js.executeScript("arguments[0].click();", parent);
//			String tagName = parent.getText().trim();
//			tagNames.add(tagName);
//			System.out.println("Selected Tag: " + tagName);
//		}
//		// ================= APPLY =================
//		WebElement applyButton = wait
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Apply']")));
//		js.executeScript("arguments[0].click();", applyButton);
//		System.out.println("✅ Tags applied: " + tagNames);
//	}
//
//	@Test(dependsOnMethods = "TC_12_Select_Two_Tags_And_Apply")
//	public void TC_013_TC_014_Verify_User_Can_Search_And_Apply_Tag() throws InterruptedException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		String tagName = "Urgent";
//		// ================= CLICK ADD TAG =================
//		WebElement addTagBtn = wait
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add Tag']")));
//		addTagBtn.click();
//		// ================= SEARCH INPUT =================
//		WebElement searchInput = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text']")));
//		searchInput.clear();
//		searchInput.sendKeys(tagName);
//		System.out.println("Searching Tag: " + tagName);
//		// ================= SELECT TAG FROM LIST =================
//		WebElement tagOption = wait.until(ExpectedConditions
//				.elementToBeClickable(By.xpath("//span[normalize-space()='" + tagName + "']/parent::div")));
//		js.executeScript("arguments[0].scrollIntoView(true);", tagOption);
//		tagOption.click();
//		System.out.println("Selected Tag: " + tagName);
//		// ================= CLICK APPLY =================
//		WebElement applyBtn = wait
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Apply']")));
//		applyBtn.click();
//		System.out.println("Tag applied");
//		// ================= VERIFY TAG ADDED =================
//		By addedTag = By.xpath("//span[contains(text(),'" + tagName + "')]");
//		WebElement tagElement = wait.until(ExpectedConditions.visibilityOfElementLocated(addedTag));
//		if (tagElement.isDisplayed()) {
//			System.out.println("PASS: Tag is displayed after applying - " + tagName);
//		} else {
//			throw new AssertionError("FAIL: Tag not displayed after apply");
//		}
//		Thread.sleep(10000);
//	}
//
//	@Test(dependsOnMethods = "TC_013_TC_014_Verify_User_Can_Search_And_Apply_Tag")
//	public void TC_015_Verify_Tag_Not_Added_Without_Apply() throws InterruptedException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		Random rand = new Random();
//		// Click Add Tag
//		WebElement addTagButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("tag-add-button")));
//		addTagButton.click();
//		// 🔥 Wait for popup container FIRST
//		By popupLocator = By.xpath("//div[contains(@class,'absolute') or contains(@class,'z-')]");
//		wait.until(ExpectedConditions.visibilityOfElementLocated(popupLocator));
//
//		// 🔥 Now locate tags inside popup
//		By checkboxLocator = By.xpath("//input[@type='checkbox']");
//		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(checkboxLocator, 0));
//		List<WebElement> checkboxes = driver.findElements(checkboxLocator);
//		System.out.println("Checkbox count: " + checkboxes.size());
//		// Select random
//		WebElement randomCheckbox = checkboxes.get(rand.nextInt(checkboxes.size()));
//		randomCheckbox.click();
//		System.out.println("✅ Checkbox clicked");
//		Thread.sleep(30000);
//	}
//
//	@Test(dependsOnMethods = "TC_015_Verify_Tag_Not_Added_Without_Apply")
//	public void TC_016_Verify_tag_not_added_when_cancel_clicked_TC_017_Verify_user_cannot_add_same_tag_twice() {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		// Open modal
//		driver.findElement(By.id("tag-add-button")).click();
//		// Wait for ANY button containing "Cancel"
//		WebElement cancelButton = wait.until(driver -> {
//			List<WebElement> els = driver.findElements(By.xpath(
//					"//button[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cancel')]"));
//			return els.size() > 0 ? els.get(0) : null;
//		});
//		// Scroll + click
//		js.executeScript("arguments[0].scrollIntoView(true);", cancelButton);
//		try {
//			cancelButton.click();
//		} catch (Exception e) {
//			js.executeScript("arguments[0].click();", cancelButton);
//		}
//		driver.quit();
//	}


//	@Test
//	public void TC_017_Verify_user_cannot_add_same_tag_twice() throws InterruptedException {
//		GeneratorDashboard gd = new GeneratorDashboard(driver);
//		gd.getTagaddbutton().click();
//		gd.getTagoptioncheckbox().click();

//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//
//	    // ================= CLICK ADD TAG =================
//	    WebElement addTagButton = wait.until(
//	            ExpectedConditions.elementToBeClickable(By.id("tag-add-button"))
//	    );
//	    addTagButton.click();
//
//	    // ================= WAIT FOR CHECKBOX LIST =================
//	    List<WebElement> checkboxes = wait.until(driver1 ->
//	            driver1.findElements(By.xpath("//input[contains(@id,'tag-option-checkbox')]"))
//	    );
//
//	    if (checkboxes.isEmpty()) {
//	        throw new RuntimeException("No tags found in popup");
//	    }
//
//	    WebElement firstCheckbox = checkboxes.get(0);
//
//	    // ================= GET TAG NAME =================
//	    WebElement parent = firstCheckbox.findElement(
//	            By.xpath("./ancestor::label | ./ancestor::div")
//	    );
//	    String tagName = parent.getText().trim();
//
//	    System.out.println("Selected Tag: " + tagName);
//
//	    // ================= CLICK CHECKBOX =================
//	    try {
//	        wait.until(ExpectedConditions.elementToBeClickable(firstCheckbox));
//	        firstCheckbox.click();
//	    } catch (Exception e) {
//	        js.executeScript("arguments[0].click();", firstCheckbox);
//	    }
//
//	    // ================= CLICK APPLY =================
//	    WebElement applyButton = wait.until(
//	            ExpectedConditions.elementToBeClickable(By.id("tag-apply-button"))
//	    );
//	    applyButton.click();
//
//	    // ================= VERIFY TAG ADDED =================
//	    By addedTag = By.xpath("//span[contains(text(),'" + tagName + "')]");
//	    wait.until(ExpectedConditions.visibilityOfElementLocated(addedTag));
//
//	    System.out.println("Tag added successfully: " + tagName);
//
//	    // ================= REOPEN ADD TAG =================
//	    wait.until(ExpectedConditions.elementToBeClickable(By.id("tag-add-button"))).click();
//
//	    // ================= SEARCH FOR SAME TAG =================
//	    WebElement searchBox = wait.until(
//	            ExpectedConditions.visibilityOfElementLocated(
//	                    By.xpath("//input[@placeholder='Search']") // adjust if needed
//	            )
//	    );
//
//	    searchBox.clear();
//	    searchBox.sendKeys(tagName);
//
//	    // ================= WAIT FOR RESULTS =================
//	    Thread.sleep(1000); // small wait for filtering
//
//	    List<WebElement> searchResults = driver.findElements(
//	            By.xpath("//label[contains(text(),'" + tagName + "')]")
//	    );
//
//	    // ================= VALIDATION =================
//	    if (searchResults.isEmpty()) {
//	        System.out.println("PASS: No tag found (duplicate not allowed) -> " + tagName);
//	    } else {
//	        throw new AssertionError("FAIL: Duplicate tag is still visible -> " + tagName);
//	    }
//	}	
	
	@Test
	public void TC_018_Manage_Future_Services_Click() throws InterruptedException {
		GeneratorDashboard gd = new GeneratorDashboard(driver);
		gd.getManageFutureServices().click();
		Thread.sleep(2000);
}
	
	@SuppressWarnings("unchecked")
	@Test(dependsOnMethods = "TC_018_Manage_Future_Services_Click")
	public void TC_019_Verify_Service_Widget_Shows_NA() throws InterruptedException {
		GeneratorDashboard gd = new GeneratorDashboard(driver);
		List<WebElement> naElements = (List<WebElement>) gd.getNextService();
		// ✅ Validation
		if (!naElements.isEmpty()) {
		    System.out.println("PASS: 'N/A' is present");
		} else {
		    throw new AssertionError("FAIL: 'N/A' is NOT present");
		}
        System.out.println("TC19 Passed: N/A displayed correctly");
	    Thread.sleep(5000);
	}
	
	


}
	

