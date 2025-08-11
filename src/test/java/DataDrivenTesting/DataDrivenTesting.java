package DataDrivenTesting;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;
import com.aventstack.extentreports.*;
import utils.ExtentManager;
import utils.ScreenshotUtil;
import utils.ExcelUtil;
import utils.ExcelWriter;

public class DataDrivenTesting {

  WebDriver driver;
  ExtentReports extent;
  ExtentTest test;

  @BeforeSuite
  public void createExcelFile() throws IOException {
    ExcelWriter.writeLoginData();
  }

  @BeforeClass
  void Setup() {
    driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    extent = ExtentManager.createInstance("test-output/ExtentReportNewww.html");
  }

  @BeforeMethod
  public void setup() {
    driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.manage().window().maximize();
  }

  @Test(dataProvider = "loginData", dataProviderClass = DataDrivenTesting.class)
  public void testLogin(String username, String password, String expectedResult) throws IOException {
    test = extent.createTest("Login Test - " + username + " / " + expectedResult);

    try {
      driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
      driver.manage().window().maximize();

      driver.findElement(By.name("username")).sendKeys(username);
      driver.findElement(By.name("password")).sendKeys(password);
      driver.findElement(By.cssSelector("button[type='submit']")).click();

      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      Thread.sleep(3000); // Allow some UI transition time

      String currentURL = driver.getCurrentUrl();

      if (expectedResult.equalsIgnoreCase("Valid")) {
        if (currentURL.contains("dashboard")) {
          test.pass("✅ Login successful");
          test.addScreenCaptureFromPath(ScreenshotUtil.captureScreenshot(driver));

          // Logout flow with wait
          WebElement userDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.oxd-userdropdown-tab")));
          userDropdown.click();

          WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']")));
          logoutBtn.click();

          test.pass("🔓 Logout successful after valid login");
          test.addScreenCaptureFromPath(ScreenshotUtil.captureScreenshot(driver, currentURL));
          Assert.assertTrue(true);
        } else {
          test.fail("❌ Login failed. Dashboard not found.");
          test.addScreenCaptureFromPath(ScreenshotUtil.captureScreenshot(driver, currentURL));
          Assert.fail("Login should be successful but wasn't.");
        }
      } else { // Invalid case
        if (currentURL.contains("dashboard")) {
          test.fail("❌ Invalid login passed unexpectedly.");
          WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']")));
          logoutBtn.click();

          test.addScreenCaptureFromPath(ScreenshotUtil.captureScreenshot(driver, currentURL));
          Assert.fail("Invalid login shouldn't succeed.");
        } else {
          test.pass("✅ Invalid login correctly failed");
          test.addScreenCaptureFromPath(ScreenshotUtil.captureScreenshot(driver));
          Assert.assertTrue(true);
        }
      }

    } catch (Exception e) {
      test.fail("❗ Test execution failed: " + e.getMessage());
      test.addScreenCaptureFromPath(ScreenshotUtil.captureScreenshot(driver));
      Assert.fail("Test failed due to exception.");
    }
  }

  @AfterClass
  void tearDown() {
    driver.quit();
    extent.flush();
  }

  @DataProvider(name = "loginData")
  public Object[][] getLoginData() throws IOException {
    String excelPath = ExcelWriter.writeLoginData();
    String sheetName = "Login";

    ExcelUtil excelUtil = new ExcelUtil(excelPath);
    int rowCount = excelUtil.getRowCount(sheetName);
    int cellCount = excelUtil.getCellCount(sheetName, 0);

    Object[][] data = new Object[rowCount][cellCount];
    for (int i = 1; i <= rowCount; i++) {
      for (int j = 0; j < cellCount; j++) {
        data[i - 1][j] = excelUtil.getCellData(sheetName, i, j);
      }
    }
    return data;
  }
}