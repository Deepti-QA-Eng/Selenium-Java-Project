package HomePageShoonya;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	// Locators
	By openanAccount_button = By.xpath("// button[text()='Open an Account']");
	By iframe_popup = By.id("webpush-onsite"); // replace with actual iframe ID if different
	By IllDoThisLater_Button = By.cssSelector("button#deny.button.close");
	HomePage homepage;
	By lottie_element = By.xpath("//path[contains(@stroke,'rgb(108,232,144)')]");

	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	public void handlePopupAndClickLater() {
		try {
			// Switch to popup iframe
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframe_popup));

			// Wait for the button inside iframe
			WebElement laterButton = wait.until(ExpectedConditions.elementToBeClickable(IllDoThisLater_Button));
			laterButton.click();

			System.out.println("Popup handled and 'I'll do this later' clicked!");
			// stem.out.printlnI("press Allow button successfully");

			// Switch back to main content
			driver.switchTo().defaultContent();
		} catch (Exception e) {
			System.out.println("Popup not present or already dismissed.");
		}
	}

	public void openanAccountclick_Button() throws InterruptedException {
		driver.findElement(openanAccount_button).click();
		System.out.println("openanAccount button clicked successfully.");
	}

	public void switch_window() throws InterruptedException {
		driver.switchTo().window(windowList.get(1));
		System.out.println("Switched back to parent window.");

	}

	public void earlyAccess_button() throws InterruptedException {
		driver.findElement(lottie_element).click();
		System.out.println("Click Early Access button successfully");
	}
}
