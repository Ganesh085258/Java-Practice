package seleniumPractice;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchingBrowser {
	public static void main  (String args[]) throws Exception{
		WebDriver driver = new FirefoxDriver();
		String url = ("https://hrms.hbl.in/");
		driver.navigate().to(url);
		driver.navigate().refresh();
		driver.switchTo().newWindow(WindowType.TAB);
		driver.navigate().to("https://www.flipkart.com/");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.navigate().to("https://www.amazon.com/");
		Set<String> windowHandles = driver.getWindowHandles();
		List <String> windows = new ArrayList<>(windowHandles);
		Thread.sleep(2000);
		driver.switchTo().window(windows.get(0));
		System.out.println("Window 1 opened");
		Thread.sleep(2000);
		driver.switchTo().window(windows.get(2));
		System.out.println("Window 3 opened");
		
		
		Thread.sleep(2000);
		driver.quit();
	}

}
