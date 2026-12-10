package factory;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import helper.ConfigReader;

public class BrowserFactory {
	private static WebDriver driver = null;

	/** URL patterns of Google ad / ad-consent services that are blocked at network level. */
	private static final List<String> AD_URL_PATTERNS = List.of(
			"*googlesyndication.com*",
			"*doubleclick.net*",
			"*googleadservices.com*",
			"*googletagservices.com*",
			"*adservice.google.*",
			"*fundingchoicesmessages.google.com*",
			"*google-analytics.com*",
			"*googletagmanager.com*");

	// getter method
	public static WebDriver getDriver() {
		return driver;
	}

	public static WebDriver startBrowser(String browser) {
		System.out.println("**** Starting Session On " + browser);

		boolean blockAds = "true".equalsIgnoreCase(ConfigReader.getValue("blockads"));

		if (browser.equalsIgnoreCase("Firefox")) {

			FirefoxDriver ff = new FirefoxDriver();

			if (blockAds) {
				installFirefoxAdBlocker(ff);
			}

			driver = ff;
		}

		else if (browser.equalsIgnoreCase("Brave")) {

			// Brave blocks ads by default via its built-in Shields
			ChromeOptions options = new ChromeOptions();
			options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

			driver = new ChromeDriver(options);

		} else if (browser.equalsIgnoreCase("Chrome")) {
			ChromeOptions opt = new ChromeOptions();

			if (ConfigReader.getValue("headless").equalsIgnoreCase("true")) {
				opt.addArguments("--headless=new");
			}

			ChromeDriver chrome = new ChromeDriver(opt);

			if (blockAds) {
				blockAdsViaCdp(chrome);
			}

			driver = chrome;
		} else if (browser.equalsIgnoreCase("Edge")) {
			EdgeDriver edge = new EdgeDriver();

			if (blockAds) {
				blockAdsViaCdp(edge);
			}

			driver = edge;
		}

		driver.manage().window().maximize();

		driver.manage().timeouts()
				.pageLoadTimeout(Duration.ofSeconds(Integer.parseInt(ConfigReader.getValue("pageloadtime"))));

		driver.manage().timeouts()
				.implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigReader.getValue("implicitwait"))));

		driver.get(ConfigReader.getValue("qaenv") + "");

		// clean up anything that slipped through the network block
		removeAdElements(driver);

		return driver;
	}

	/**
	 * Chrome / Edge: block ad network requests through the DevTools protocol so ads never load.
	 */
	private static void blockAdsViaCdp(ChromiumDriver chromium) {
		try {
			chromium.executeCdpCommand("Network.enable", Map.of());
			chromium.executeCdpCommand("Network.setBlockedURLs", Map.of("urls", AD_URL_PATTERNS));
			System.out.println("**** Ad network requests blocked via CDP");
		} catch (Exception e) {
			System.out.println("**** Could not block ads via CDP: " + e.getMessage());
		}
	}

	/**
	 * Firefox has no CDP support, so install an ad-blocker add-on (e.g. uBlock Origin .xpi)
	 * from the path configured in config.properties (key: firefox_adblock_xpi).
	 */
	private static void installFirefoxAdBlocker(FirefoxDriver ff) {
		String xpi = ConfigReader.getValue("firefox_adblock_xpi");

		if (xpi == null || xpi.isBlank()) {
			return;
		}

		File xpiFile = new File(System.getProperty("user.dir"), xpi);

		if (xpiFile.exists()) {
			ff.installExtension(xpiFile.toPath(), true);
			System.out.println("**** Installed Firefox ad blocker: " + xpiFile.getName());
		} else {
			System.out.println("**** Firefox ad blocker not found at " + xpiFile.getAbsolutePath()
					+ " - falling back to DOM ad removal only");
		}
	}

	/** Removes ad elements already in the DOM and injects CSS that hides any that load later. */
	public static void removeAdElements(WebDriver driver) {
		try {
			((JavascriptExecutor) driver).executeScript(
					"const sel = \"ins.adsbygoogle, iframe[id^='aswift'], iframe[id^='google_ads'], iframe[src*='googlesyndication'], iframe[src*='doubleclick'], .grippy-host, #ad_position_box, #google_esf\";"
							+ "document.querySelectorAll(sel).forEach(e => e.remove());"
							+ "if (!document.getElementById('qa-hide-ads')) {"
							+ "  const s = document.createElement('style'); s.id = 'qa-hide-ads';"
							+ "  s.textContent = sel + ' { display: none !important; }';"
							+ "  (document.head || document.documentElement).appendChild(s);"
							+ "}"
							+ "document.body && (document.body.style.overflow = 'auto');");
		} catch (Exception e) {
			// page may be mid-navigation; ignore
		}
	}

}
