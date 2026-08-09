package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
// No WebDriverManager or System.setProperty here. Rely on Selenium Manager (selenium-java >= 4.6)
// or place chromedriver executable on the system PATH.

public class TestBrowser {
	// Test chrome browser
	public static void main(String[] args) {
		// Do not call WebDriverManager or set webdriver.chrome.driver explicitly.
		// Selenium Manager (bundled with selenium-java 4.6+) will attempt to resolve a
		// suitable driver automatically when you create a new ChromeDriver().
		// Alternatively, make sure a matching chromedriver binary is available on the PATH.

		WebDriver driver = new ChromeDriver();
		try {
			driver.get("https://www.google.co.in");
			System.out.println(driver.getTitle());
		} finally {
			driver.quit();
		}

	}

}