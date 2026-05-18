import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class GoogleSearch {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:/chromedriver-win64/chromedriver.exe");
		
		ChromeOptions options = new ChromeOptions();
		options.setBinary("C:/chrome-win64/chrome.exe");
		options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		options.addArguments("--remote-allow-origins=*");
		options.addArguments("--disable-blink-features=AutomationControlled");
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.google.com");
		
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("HCL Jobs for Freshers");
		
		searchBox.submit();
		
		String title = driver.getTitle();
		if (title.contains("HCL Jobs for Freshers")) {
			System.out.println("Test pass: Selenium Typed + Searched Successfully");
		} else {
			System.out.println("TestFail");
		}
		
		driver.quit();
		System.out.println("Week 3 Day 2 Complete - First Github Project Ready");
	}
}