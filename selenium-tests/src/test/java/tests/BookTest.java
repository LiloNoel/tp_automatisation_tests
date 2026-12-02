package tests;

import config.DriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.BookPage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BookTest {
    private WebDriver driver;

    @BeforeEach
    void setup() {
        driver = DriverFactory.createDriver();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login("test", "password");
        loginPage.isRedirectedToHome();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void should_show_book() {
        BookPage createPage = new BookPage(driver);
        createPage.open();

        String title = "The Hobbit";
        String author = "J.R.R Tolkien";
        String year = "1937";

        createPage.createBook(title, author, year);

        assertTrue(createPage.isRedirectedToHome());
        assertTrue(createPage.isBookPresent(title));
        assertEquals(author, createPage.getAuthorForBook(title));
        assertEquals(year, createPage.getYearForBook(title));
    }
}