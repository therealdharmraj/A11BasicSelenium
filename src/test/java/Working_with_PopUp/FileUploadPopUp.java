package Working_with_PopUp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileUploadPopUp {
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(14));
		ChromeOptions setting = new ChromeOptions();
		
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=22636");
		driver.findElement(By.xpath("//h2[text()='I'm experienced']")).click();
		WebElement resume = driver.findElement(By.xpath("//button[@class='uploadResume resman-btn-primary resman-btn-small']"));
		resume.sendKeys("C:\\Users\\dharm\\Desktop\\Program1.class\"");
		Thread.sleep(5000);
		driver.quit();
	}

}
