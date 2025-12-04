package Working_with_PopUp;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NotificationPopUp {
public static void main(String[] args) throws InterruptedException {
	
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(14));
	ChromeOptions setting = new ChromeOptions();
	setting.addArguments("--disable-notifications");
	driver.get("https://www.easemytrip.com/");
	
	
	Thread.sleep(5000);
	driver.quit();
}
}
