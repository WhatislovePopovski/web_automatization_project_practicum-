import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebElement;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Cookie;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import static org.openqa.selenium.support.locators.RelativeLocator.with;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SeleniumTest {
    private WebDriver driver;


    @BeforeEach
    public void setUpt(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-mesto.education-services.ru/");
    }

    @Test
    void test() {
        driver.findElement(By.cssSelector("[class = auth-form__title]"));
        List<WebElement> elements = driver.findElements(By.xpath(".//img"));
        System.out.println(elements.size());
    }

    @Test
    public void testTitlePosition() {
        WebElement emailField = driver.findElement(By.id("email"));

        WebElement title = driver.findElement(
                with(By.cssSelector("[class = auth-form__title]"))
                        .above(emailField));

        Assertions.assertEquals("Вход", title.getText());
    }

    @Test
    public void testClickEnterButton() {
        WebElement enterButton = driver.findElement(By.xpath(".//form/button[@class = 'auth-form__button']"));
        enterButton.click();
    }

    @Test
    public void inputLoginAndPassword(){
        driver.findElement(By.id("email")).sendKeys("testuser1@test.ru");
        driver.findElement(By.id("password")).sendKeys("Password1");
        driver.findElement(By.cssSelector("[class = auth-form__button]")).click();
    }

    @Test
    public void findExitButton(){
        driver.findElement(By.id("email")).sendKeys("testuser1@test.ru");
        driver.findElement(By.id("password")).sendKeys("Password1");
        driver.findElement(By.cssSelector("[class = auth-form__button]")).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("header__user")));
        String text = driver.findElement(By.className("header__logout")).getText();
        System.out.println("Текст кнопки: " + text);
        Assertions.assertEquals("Выйти", text, "Текст кнопки не совпадает");
    }

    @Test
    public void findFooterPage(){
        driver.findElement(By.id("email")).sendKeys("testuser1@test.ru");
        driver.findElement(By.id("password")).sendKeys("Password1");
        driver.findElement(By.cssSelector("[class = auth-form__button]")).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("header__user")));
        WebElement element = driver.findElement(By.tagName("footer"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    @Test
    public void clickProfileImage(){
        driver.findElement(By.id("email")).sendKeys("testuser1@test.ru");
        driver.findElement(By.id("password")).sendKeys("Password1");
        driver.findElement(By.cssSelector("[class = auth-form__button]")).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("header__user")));
        driver.findElement(By.className("profile__image")).click();
        driver.findElement(By.id("owner-avatar")).sendKeys("https://avatars.mds.yandex.net/i?id=1aadef26ff64698595fc6485b383952996f934ce-5175033-images-thumbs&n=13");
        driver.findElement(By.className("popup_type_edit-avatar")).findElement(By.className("popup__button")).click();
        //.//form[@name='popup__form']/button[text()='Сохранить']
    }

    @Test
    public void clickCreateNewContentButton() {
        driver.findElement(By.id("email")).sendKeys("testuser1@test.ru");
        driver.findElement(By.id("password")).sendKeys("Password1");
        driver.findElement(By.cssSelector("[class = auth-form__button]")).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("header__user")));
        driver.findElement(By.className("profile__add-button")).click();
        driver.findElement(By.id("place-name")).sendKeys("Прага");
        driver.findElement(By.id("place-link")).sendKeys("https://code.s3.yandex.net/qa-automation-engineer/java/files/new_photo_selenium.jpg");
        driver.findElement(By.xpath("//form[@name='new-card']/button[text()='Сохранить']")).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("card__delete-button_visible")));
        driver.findElement(By.className("card__delete-button_visible")).click();
    }

    @Test
    public void scrollContentCard() {
        driver.findElement(By.id("email")).sendKeys("testuser1@test.ru");
        driver.findElement(By.id("password")).sendKeys("Password1");
        driver.findElement(By.cssSelector("[class = auth-form__button]")).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("header__user")));
        WebElement element = driver.findElement(By.cssSelector("[class = card__image]"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    @Test
    public void addCookie(){
        Cookie newCookie = new Cookie("my_first_cookie", "15");
        driver.manage().addCookie(newCookie);
    }

    @Test
    public void changeCookie(){
        driver.manage().deleteCookieNamed("my_first_cookie");
        Cookie newCookie = new Cookie("my_first_cookie", "25");
        driver.manage().addCookie(newCookie);
    }

    @ParameterizedTest
    @MethodSource("credentialsProvider")
    void loginParameterizedTest(String email, String password, Boolean expectedResult){
        Boolean actualResult = false;
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("[class = auth-form__button]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        List<WebElement> elements = driver.findElements(By.className("profile"));
        if(!elements.isEmpty()){
            actualResult = elements.get(0).isDisplayed();
        }
        assertEquals(actualResult, expectedResult);

    }
    private static Stream<Arguments> credentialsProvider(){
        return Stream.of(
                Arguments.of("testuser1@test.ru", "Password1", true),
                Arguments.of("yourMail@yandex.ru", "54321", false)
        );
    }

    @AfterEach
    void teardown() {
        driver.quit();
    }

}