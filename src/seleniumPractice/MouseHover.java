package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
	public static void main(String args[]) throws Exception{
		
	
	WebDriver fire = new FirefoxDriver();
	fire.navigate().to("https://hrms.hbl.in/");
	Thread.sleep(2000);
	fire.findElement(By.name("ctl00$TxtLgnID")).sendKeys("51959");
	Thread.sleep(10);
	fire.findElement(By.name("ctl00$TxtPwd")).sendKeys("ganesh");
	Thread.sleep(10);
	fire.findElement(By.name("ctl00$BtnLgn")).click();
	fire.findElement(By.name("ctl00$MainContent$Button2")).click();
	Thread.sleep(2000);
	Actions ac = new Actions(fire);
	ac.moveToElement(fire.findElement(By.name("ctl00$MainContent$DropDownList1"))).perform();
	fire.findElement(By.linkText("Pay Slip")).click();
	ac.moveToElement(fire.findElement(By.name("ctl00$MainContent$DropDownList1"))).perform();
	fire.quit();
	
	}
}
