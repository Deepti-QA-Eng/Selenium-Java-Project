package Test2;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import HomePageShoonya.HomePage;
import UtilitiesDriver.DriverManager;

public class TestScannerCases {

	WebDriver driver;

	HomePage homepage;

	@BeforeTest
	public void run_driver() throws InterruptedException {
		driver = DriverManager.driverSetup();
		driver.get("https://shoonya.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		homepage = new HomePage(driver);
	}

	@Test(priority = 1)
	public void handlePopupTest() {
		homepage.handlePopupAndClickLater(); // handles popup if present
		System.out.println("Popup handled successfully.");

	}

	@Test(priority = 2)
	public void openAccountClickTest() throws InterruptedException {
		homepage.openanAccountclick_Button(); // clicks on "Open an Account"
		System.out.println("Open an account clicked successfully.");
		Thread.sleep(8000);
		driver.quit();
	}

	@Test(priority = 3)
	public void lottie_element() throws InterruptedException {
		homepage.earlyAccess_button();
		System.out.println("early access successfully");
		Thread.sleep(8000);
	}

}
