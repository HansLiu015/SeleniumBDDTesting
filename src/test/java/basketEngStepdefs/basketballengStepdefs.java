package basketEngStepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class basketballengStepdefs {

    private WebDriver driver;

    @After
    private void tearDown() {
        driver.quit();
    }

    private boolean waitUntilNewPage(WebDriver driver, String url) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.urlMatches(url));
    }

    @Given("I am using {string}")
    public void iAmUsing(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
    }

    @And("I open the {string}")
    public void iOpenThe(String url) {
        driver.get(url);
    }

    @When("I enter {string}, {string}, {string}, {string}, {string} and {string}")
    public void iEnterAnd(String birthday, String name, String surname, String email, String password, String confirmpass) {
        driver.findElement(By.cssSelector(".custom-date")).sendKeys(birthday + Keys.ENTER);
        driver.findElement(By.cssSelector("#member_firstname")).sendKeys(name);
        driver.findElement(By.cssSelector("#member_lastname")).sendKeys(surname);
        driver.findElement(By.cssSelector("#member_emailaddress")).sendKeys(email);
        driver.findElement(By.cssSelector("#member_confirmemailaddress")).sendKeys(email);
        driver.findElement(By.cssSelector("#signupunlicenced_password")).sendKeys(password);
        driver.findElement(By.cssSelector("#signupunlicenced_confirmpassword")).sendKeys(confirmpass);
    }

    @And("I check the necessary checkboxes")
    public void iCheckTheNecessaryCheckboxes() {
        Actions actions = new Actions(driver);
        actions.scrollByAmount(0, 800).perform();
        //driver.findElement(By.cssSelector(role)).click();
        driver.findElement(By.cssSelector("label[for='sign_up_25']")).click();
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click();
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
    }

    @And("I check the necessary checkboxes except for terms and conditions")
    public void iCheckTheNecessaryCheckboxesExceptForTermsAndConditions() {
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click();
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
    }

    @And("I press confirm and join")
    public void iPressConfirmAndJoinAndGet() {
        driver.findElement(By.cssSelector(".btn")).click();
    }

    @Then("I get to a new page")
    public void iGetToANewPage() {
        assertTrue(waitUntilNewPage(driver, "file:///D:/EC/Testautomatisering%20och%20programmering/BasketTest/Success.html"));
    }

    @Then("I get a membership number {string}")
    public void iGetAMembershipNumber(String expected) {
        String actual = driver.findElement(By.cssSelector(".portlet h2")).getText();
        assertEquals(expected, actual);
    }

    @Then("I get an error with the text {string} displayed")
    public void iGetAnErrorWithTheTextDisplayed(String expected) {
        String actual = driver.findElement(By.cssSelector("span[generated='true']")).getText();
        assertEquals(expected, actual);
    }
}