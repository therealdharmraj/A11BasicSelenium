package working_with_iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class W3School {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select_multiple");
		
		
		WebElement we = driver.findElement(By.xpath("//iframe[@frameborder='0' and @allowfullscreen='true']"));
		
//		driver.switchTo().frame(1);
//		driver.switchTo().frame("iframeResult");
		driver.switchTo().frame(we);
		
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		Thread.sleep(5000);
		
		driver.quit();
		
	}
}
