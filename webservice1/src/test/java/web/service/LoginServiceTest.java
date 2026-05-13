package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private WebDriver getDriver() {
        // Use local chromedriver (more stable for your setup)
        System.setProperty("webdriver.chrome.driver", "C:/chromedriver.exe");
        return new ChromeDriver();
    }

    private String getLoginPagePath() {
        return "file:///C:/Users/vansh/Downloads/java_Projects/task7_1P/pages/login.html";
    }

    private void performLogin(WebDriver driver, String user, String pass, String dob) {
        driver.get(getLoginPagePath());
        sleep(3);

        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(user);

        driver.findElement(By.id("passwd")).clear();
        driver.findElement(By.id("passwd")).sendKeys(pass);

        driver.findElement(By.id("dob")).clear();
        driver.findElement(By.id("dob")).sendKeys(dob);

        driver.findElement(By.cssSelector("[type=submit]")).click();
        sleep(3);
    }

    @Test
    public void testLoginSuccess() {
        WebDriver driver = getDriver();

        performLogin(driver, "ahsan", "ahsan_pass", "2000-01-01");

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        Assert.assertEquals("success", title);

        driver.quit();
    }

    @Test
    public void testWrongPassword() {
        WebDriver driver = getDriver();

        performLogin(driver, "ahsan", "wrong", "2000-01-01");

        Assert.assertEquals("fail", driver.getTitle());

        driver.quit();
    }

    @Test
    public void testWrongDob() {
        WebDriver driver = getDriver();

        performLogin(driver, "ahsan", "ahsan_pass", "1999-01-01");

        Assert.assertEquals("fail", driver.getTitle());

        driver.quit();
    }

    @Test
    public void testEmptyFields() {
        WebDriver driver = getDriver();

        performLogin(driver, "", "", "");

        Assert.assertEquals("fail", driver.getTitle());

        driver.quit();
    }
}