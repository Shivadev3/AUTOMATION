package seleniumBasics;

public class BrowserComands extends Base {
public void verifybrowsercommand() {
String title=driver.getTitle();
System.out.println(title);
String url=driver.getCurrentUrl();
System.out.println(url);
String source=driver.getPageSource();
System.out.println(source);
String handle=driver.getWindowHandle();
System.out.println(handle);
}
public void verifynavigationcommands() {
	driver.navigate().to("https://www.flipkart.com/");
	driver.navigate().back();
	driver.navigate().forward();
	driver.navigate().refresh();
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
BrowserComands browser=new BrowserComands();
browser.initializeBrowser();
//browser.verifybrowsercommand();
browser.verifynavigationcommands();
	}

}
