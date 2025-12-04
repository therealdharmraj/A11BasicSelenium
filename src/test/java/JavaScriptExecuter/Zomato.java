package JavaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zomato {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 driver.get("https://www.zomato.com/");
	WebElement check = driver.findElement(By.xpath("(//div[@class='h-full w-full'])[1]"));
	 JavascriptExecutor jse= (JavascriptExecutor) driver;
	 jse.executeScript("arguments[0].scrollIntoView(false);", check);
	 Thread.sleep(5000);
	 driver.quit();
}
}
