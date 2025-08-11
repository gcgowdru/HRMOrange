package tests;

import base.BaseTest;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.AdminPage;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class AdminTest extends BaseTest {

    LoginPage loginPage;
    AdminPage adminPage;

    @BeforeClass
    public void setUpTest() {
        loginPage = new LoginPage(driver);
        adminPage = new AdminPage(driver);

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); // <== ensure this navigates to login page
        loginPage.login("Admin", "admin123");

        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.urlContains("dashboard"));
    }

    @Test (priority = 1)
    public void testMenuOptionCount() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOfAllElements(adminPage.menuOptions));

        int count = adminPage.getMenuOptionCount();
        System.out.println("Total menu options: " + count);
        assert count == 12 : "Expected 12 menu items, but found: " + count;

        adminPage.printMenuOptions(); 
    }
    @Test(priority = 2)
    public void testSearchByUsername() throws InterruptedException {
        adminPage.clickAdminTab(); // Navigate to Admi

        adminPage.searchByUsername("Admin"); // Search for 'Admin'

        // Count using actual number of rows
    int rowCount = adminPage.getSearchResultCountByRows();
      assert rowCount > 0 : "No records found for username 'Admin'.";

      adminPage.clickResetButton();
      Thread.sleep(2000);

    }
    
    @Test(priority = 3)
    public void testSearchByUserRole() throws InterruptedException {
        adminPage.clickAdminTab();

        adminPage.searchByUserRole("Admin");

        int rowCount = adminPage.getSearchResultCountByRows();
        System.out.println("🔍 Total records found for role 'Admin': " + rowCount);
        assert rowCount > 0 : "No records found for role 'Admin'.";

        adminPage.clickResetButton();
        Thread.sleep(3000);
    }
    
    @Test(priority = 4)
    public void testSearchByUserStatus() throws InterruptedException {
        adminPage.clickAdminTab();  // Ensure you're on Admin page

        adminPage.searchByUserStatus("Enabled");

        int rowCount = adminPage.getSearchResultCountByRows();
        assert rowCount > 0 : "No records found for status 'Enabled'.";

        adminPage.clickResetButton();
        Thread.sleep(2000);
    }


    
}