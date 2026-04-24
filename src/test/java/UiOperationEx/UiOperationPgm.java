package UiOperationEx;

import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UiOperationPgm {
	WebDriver driver;

	public UiOperationPgm(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		driver.getWindowHandle();

	}
	 public void someMethod() {
	        String parent = driver.getWindowHandle();
	    }

	public void perform(Properties p, String Operation, String objectName, String objectType, String value)
			throws Exception {
		System.out.println("");
		switch (Operation) {
		case "gotourl":
			driver.get(p.getProperty(value));
			break;
		case "click":
			driver.findElement(this.getObject(p, objectName, objectType, value)).click();
			break;
		case "settext":
			driver.findElement(this.getObject(p, objectName, objectType, value)).sendKeys(p.getProperty(value));
			break;
		case "gettext":
			driver.findElement(this.getObject(p, objectName, objectType, value)).getText();
			break;
		case "listmobile":
			listMobile(p, objectName, objectType, value);
			break;
		case "switchtonewwindow":
			switchToNewWindow();
			break;
		case "switchtoparentwindow":
			switchToParentWindow(value);
			break;

		default:
			break;
		}

	}

	public void listMobile(Properties p, String objectName, String objectType, String value) throws Exception {

		List<WebElement> mobiles = driver.findElements(getObject(p, objectName, objectType, value));

		for (WebElement mobile : mobiles) {
			if (mobile.getText().equalsIgnoreCase(value)) {
				mobile.click();
				break;
			}

		}

	}

	//String parentWindow = driver.getWindowHandle();

	public void switchToNewWindow() {

		String parentWindow = driver.getWindowHandle();

		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {

			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

	}

	public void switchToParentWindow(String parentWindow) {
		driver.switchTo().window(parentWindow);
	}

	private By getObject(Properties p, String objectName, String objectType, String value) throws Exception {

		if (objectType.equalsIgnoreCase("xpath")) {
			return By.xpath(p.getProperty(objectName));
		} else if (objectType.equalsIgnoreCase("id")) {
			return By.id(p.getProperty(objectName));
		} else if (objectType.equalsIgnoreCase("name")) {
			return By.name(p.getProperty(objectName));
		} else if (objectType.equalsIgnoreCase("linkText")) {
			return By.linkText(p.getProperty(objectName));
		} else if (objectType.equalsIgnoreCase("partialLinkText")) {
			return By.partialLinkText(p.getProperty(objectName));
		} else {
			throw new Exception("Wrong Object Type");
		}

	}

}
