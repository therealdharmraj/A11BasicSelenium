package working_with_windowHandle;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebook {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		String pid = driver.getWindowHandle();
		System.out.println(pid);
		driver.findElement(By.linkText("Meta Pay")).click();
		Set<String> IDs = driver.getWindowHandles();
		for(String i : IDs) {
			driver.switchTo().window(i);
			if(driver.getTitle().contains("Pay")) {
				break;
			}
		}
		driver.switchTo().window(pid);
		Thread.sleep(5000);
		driver.close();
		
		Thread.sleep(5000);
		driver.quit();
}}
