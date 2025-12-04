package TakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class swiggy {
public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.swiggy.com/restaurants");

WebElement image=driver.findElement(By.xpath("(//img[@class='sc-bXCLTC jRHowI'])[1]"));
File src2=  image.getScreenshotAs(OutputType.FILE);
File dest2 = new File("C:/Users/dharm/eclipse-workspace/A11BasicSelenium/src/test/java/TakeScreenShot/image.png");
FileHandler.copy(src2, dest2);
System.out.println("ScreenShot Taken!!");
 driver.quit();


}
}
