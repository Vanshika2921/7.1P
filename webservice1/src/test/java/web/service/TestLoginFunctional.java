package web.service;

import org.junit.Assert;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Comprehensive Selenium functional tests
 * for Login Application.
 * 
 * Covers:
 * - Functional testing
 * - Integration testing
 * - Security testing
 * - Boundary testing
 * - Equivalence partition testing
 * - Decision-table style testing
 * 
 * @author Vanshika
 */
public class TestLoginFunctional {

	private void sleep(long sec) {

		try {
			Thread.sleep(sec * 1000);
		}
		catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	private WebDriver getDriver() {

		WebDriverManager.chromedriver().setup();

		return new ChromeDriver();
	}

	/**
	 * Reusable login helper method.
	 */
	private void performLogin(
			WebDriver driver,
			String usernameValue,
			String passwordValue,
			String dobValue) {

		driver.get("http://127.0.0.1:8080/login");

		sleep(2);

		WebElement username =
				driver.findElement(By.id("username"));

		WebElement password =
				driver.findElement(By.id("passwd"));

		WebElement dob =
				driver.findElement(By.id("dob"));

		WebElement loginButton =
				driver.findElement(By.tagName("button"));

		username.clear();
		password.clear();

		username.sendKeys(usernameValue);

		password.sendKeys(passwordValue);

		JavascriptExecutor js =
				(JavascriptExecutor) driver;

		js.executeScript(
				"arguments[0].value='" +
				dobValue +
				"'",
				dob);

		sleep(1);

		loginButton.click();

		sleep(2);
	}

	/*
	 * =========================================================
	 * VALID LOGIN TESTS
	 * =========================================================
	 */

	@Test
	public void testValidLogin() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"ahsan_pass",
					"2000-01-01");

			Assert.assertEquals(
					"success",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testLeadingSpacesUsername() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"   ahsan",
					"ahsan_pass",
					"2000-01-01");

			Assert.assertEquals(
					"success",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testTrailingSpacesPassword() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"ahsan_pass   ",
					"2000-01-01");

			Assert.assertEquals(
					"success",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	/*
	 * =========================================================
	 * INVALID USERNAME TESTS
	 * =========================================================
	 */

	@Test
	public void testWrongUsername() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"wronguser",
					"ahsan_pass",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testUppercaseUsername() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"AHSAN",
					"ahsan_pass",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testNumericUsername() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"123456",
					"ahsan_pass",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testSpecialCharacterUsername() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"@#$%",
					"ahsan_pass",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	/*
	 * =========================================================
	 * INVALID PASSWORD TESTS
	 * =========================================================
	 */

	@Test
	public void testWrongPassword() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"wrongpass",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testUppercasePassword() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"AHSAN_PASS",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testSpecialCharacterPassword() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"!@#$%",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	/*
	 * =========================================================
	 * INVALID DOB TESTS
	 * =========================================================
	 */

	@Test
	public void testWrongDob() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"ahsan_pass",
					"1999-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testInvalidDobFormat() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"ahsan_pass",
					"01-01-2000");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testBoundaryDobLower() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"ahsan_pass",
					"1999-12-31");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testBoundaryDobUpper() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"ahsan_pass",
					"2000-01-02");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	/*
	 * =========================================================
	 * EMPTY TESTS
	 * =========================================================
	 */

	@Test
	public void testEmptyUsername() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"",
					"ahsan_pass",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testEmptyPassword() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testEmptyDob() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"ahsan_pass",
					"");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testAllEmpty() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"",
					"",
					"");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	/*
	 * =========================================================
	 * SPACE INPUT TEST
	 * =========================================================
	 */

	@Test
	public void testSpacesInput() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"   ",
					"   ",
					"   ");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	/*
	 * =========================================================
	 * SECURITY TESTS
	 * =========================================================
	 */

	@Test
	public void testSqlInjectionUsername() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"' OR '1'='1",
					"ahsan_pass",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testSqlInjectionPassword() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"ahsan",
					"' OR '1'='1",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	@Test
	public void testHtmlInjection() {

		WebDriver driver = getDriver();

		try {

			performLogin(
					driver,
					"<script>",
					"<html>",
					"2000-01-01");

			Assert.assertEquals(
					"fail",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}

	/*
	 * =========================================================
	 * PAGE LOAD TEST
	 * =========================================================
	 */

	@Test
	public void testPageLoad() {

		WebDriver driver = getDriver();

		try {

			driver.get(
					"http://127.0.0.1:8080/login");

			sleep(2);

			Assert.assertEquals(
					"Login",
					driver.getTitle());
		}
		finally {

			driver.quit();
		}
	}
}