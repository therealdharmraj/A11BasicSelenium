package JavaScriptExecuter;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebook {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	JavascriptExecutor jse = (JavascriptExecutor) driver;
	jse.executeScript("window.location='https://www.facebook.com/'");
	System.out.println(jse.executeScript("return document.title"));
	jse.executeScript("window.scrollBy(0,1000)");
	WebElement pwd= driver.findElement(By.name("pass"));
	jse.executeScript("arguments[0].value='1234567890'", pwd);
	Thread.sleep(5000);
	driver.quit();
}

}
