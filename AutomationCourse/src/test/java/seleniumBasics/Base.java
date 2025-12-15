package seleniumBasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class Base {
	public WebDriver driver;//WebDriver initialization,declare globally inorder to use everywhere
public void initializeBrowser() {
driver= new ChromeDriver();//declare in the browser class
//driver= new FirefoxDriver();
driver.get("https://selenium.qabible.in/");//get method is used to launch the url,get method is defined in Webdriver
driver.manage().window().maximize();//used to maximize the window
}
public void driverCloseAndQuit() {
	//driver.close();//used to close latest window
	driver.quit();//used to close all window in the session
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Base base=new Base();
base.initializeBrowser();
base.driverCloseAndQuit();
	}

}
