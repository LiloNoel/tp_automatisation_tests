package pages;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BookPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By tableRows = By.cssSelector("tbody tr");

    public BookPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(Config.BASE_URL + "/create");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("titre")));
    }


    public void createBook(String title, String author, String year) {
        WebElement titleInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("titre")));
        titleInput.clear();
        titleInput.sendKeys(title);

        WebElement authorInput = driver.findElement(By.name("auteur"));
        authorInput.clear();
        authorInput.sendKeys(author);

        WebElement yearInput = driver.findElement(By.name("annee"));
        yearInput.clear();
        yearInput.sendKeys(year);

        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        submitButton.click();
    }
    private WebElement findRowByTitle(String title) {
        return wait.until(d -> {
            List<WebElement> rows = d.findElements(tableRows);
            for (WebElement row : rows) {
                List<WebElement> cells = row.findElements(By.tagName("td"));
                if (cells.size() >= 4 && cells.get(1).getText().trim().equals(title)) {
                    return row;
                }
            }
            return null;
        });
    }

    public boolean isBookPresent(String title) {
        try {
            return findRowByTitle(title) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public String getAuthorForBook(String title) {
        WebElement row = findRowByTitle(title);
        return row.findElements(By.tagName("td")).get(2).getText().trim();
    }

    public String getYearForBook(String title) {
        WebElement row = findRowByTitle(title);
        return row.findElements(By.tagName("td")).get(3).getText().trim();
    }

    public boolean isRedirectedToHome() {
        return wait.until(ExpectedConditions.urlToBe(Config.BASE_URL+"/"));
    }
}