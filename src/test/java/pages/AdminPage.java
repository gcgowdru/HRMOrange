package pages;

import java.util.List;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class AdminPage {
    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public AdminPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // Elements
    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminTab;

    @FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[1]/div[1]/div[2]/input[1]")
    private WebElement usernameSearchField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[@type='reset']")
    private WebElement resetButton;

    @FindBy(xpath = "//div[@class='oxd-table-body']/div")
    private List<WebElement> searchResults;

    @FindBy(xpath = "//aside//ul/li//a/span")
    public List<WebElement> menuOptions;
    
    @FindBy(css = ".oxd-table-body")
    private WebElement tableBody;

    @FindBy(css = ".oxd-table-body .oxd-table-row")
    private java.util.List<WebElement> tableRows;
    
    @FindBy(xpath = "(//div[@class='oxd-select-text-input'])[1]")
    WebElement userRoleDropdown;

    @FindBy(xpath = "//div[@role='listbox']//span[text()='Admin']")
    WebElement adminRoleOption;


    // Actions
    public void clickAdminTab() {
        wait.until(ExpectedConditions.elementToBeClickable(adminTab)).click();
    }

    public void searchByUsername(String searchUser) {
        wait.until(ExpectedConditions.visibilityOf(usernameSearchField)).clear();
        usernameSearchField.sendKeys(searchUser);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }


    public int getSearchResultCount() {
        return searchResults.size();
    }

	/*
	 * public void refreshPage() { resetButton.click();
	 * wait.until(ExpectedConditions.invisibilityOfAllElements(searchResults)); }
	 */

    public int getMenuOptionCount() {
        return menuOptions.size();
    }

    public void printMenuOptions() {
        System.out.println("Menu Options:");
        for (WebElement option : menuOptions) {
            System.out.println("- " + option.getText());
        }}
        
    public int getSearchResultCountByRows() {
        // Wait until at least one result row appears
        By rowLocator = By.cssSelector(".oxd-table-body .oxd-table-row");
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(rowLocator));  // Re-locate

        List<WebElement> rows = driver.findElements(rowLocator);
        System.out.println("Total result rows: " + rows.size());
        return rows.size();
    }

    public void clickResetButton() {
        System.out.println("⏳ Attempting to click Reset button...");

        By resetButtonLocator = By.xpath("//button[normalize-space()='Reset']");
        wait.until(ExpectedConditions.elementToBeClickable(resetButtonLocator)).click();

        // Wait for username field to be cleared as a sign of reset success
        wait.until(ExpectedConditions.attributeToBe(usernameSearchField, "value", ""));
        System.out.println("✅ Reset button clicked and username field cleared.");
    }
    public void searchByUserRole(String role) {
        System.out.println("🔎 Searching by user role: " + role);

        // Click dropdown
        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();

        // Select based on role
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@role='listbox']//span[text()='" + role + "']")
        ));
        option.click();

        // Click Search
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
    
    public void searchByUserStatus(String statusToSelect) {
        // Locate all dropdowns on the page
        List<WebElement> dropdowns = driver.findElements(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[4]/div[1]/div[2]/div[1]/div[1]\n"));

        // Assuming status dropdown is the 4th one (index 3)
        WebElement statusDropdown = dropdowns.get(0);

        statusDropdown.click();

        // Wait for dropdown options to be visible
        By optionLocator = By.xpath("//div[@role='listbox']//span[text()='" + statusToSelect + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator));

        WebElement statusOption = driver.findElement(optionLocator);
        statusOption.click();

        // Click search
        searchButton.click();
    }


    
    /*public void printSearchResults() {
        // Wait for search results to load completely
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-table-body")));

        // Re-fetch table rows AFTER wait
        List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-body > div.oxd-table-card"));
        System.out.println("Total records found by row count: " + rows.size());
        System.out.println("Search Results:");
      
    */
}
