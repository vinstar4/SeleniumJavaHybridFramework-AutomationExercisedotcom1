package base;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.BrowserFactory;

public class BasePage
{
	public WebDriver driver;
	
	public WebDriverWait wait;
	
	public BasePage(WebDriver driver)
	{
		this.driver=driver;
		wait=new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	
	public void type(By locator,String text)
	{
		WebElement element=waitForClickable(locator);
		
		element.clear();
		
		element.sendKeys(text);
		
		//driver.findElement(locator).sendKeys(text);
	}
	
	public void click(By locator)
	{
		dismissVignette();
		removeAds();

		WebElement element=waitForClickable(locator);

		try
		{
			element.click();
		}
		catch(ElementClickInterceptedException e)
		{
			// an ad / overlay is still covering the element - clean up and fall back to JS click
			removeAds();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", element);
		}

		dismissVignette();
		removeAds();
	}

	public void hover(By locator)
	{
		dismissVignette();
		removeAds();

		WebElement element=waitForVisible(locator);
		new Actions(driver).moveToElement(element).perform();
	}

	/**
	 * Google "vignette" full-screen ads append #google_vignette to the URL after a link click.
	 * Reloading the page without the fragment drops the overlay.
	 */
	public void dismissVignette()
	{
		try
		{
			String url = driver.getCurrentUrl();

			if (url != null && url.contains("#google_vignette"))
			{
				driver.navigate().to(url.replace("#google_vignette", ""));
			}
		}
		catch(Exception e)
		{
			// ignore - page may be mid-navigation
		}
	}
	
	public String getText(By locator)
	{
		String msg=driver.findElement(locator).getText();
		
		return msg;
	}
	
	public WebElement waitForClickable(By locator)
	{
		WebElement ele=wait.until(ExpectedConditions.elementToBeClickable(locator));
		
		return ele;
	}
	
	public WebElement waitForVisible(By locator)
	{
		WebElement ele=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
		return ele;
	}
	
	public boolean isDisplayed(By locator) {
	    return waitForVisible(locator).isDisplayed();
	}
	
	/** Removes Google ad elements (only ad iframes, not every iframe) and hides any that load later. */
	public void removeAds() {
		BrowserFactory.removeAdElements(driver);
	}
	
	public void acceptAlert() {
	    wait.until(ExpectedConditions.alertIsPresent());
	    driver.switchTo().alert().accept();
	}
	

}
