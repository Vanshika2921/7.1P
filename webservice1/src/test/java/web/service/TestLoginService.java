package web.service;

import org.junit.Assert;
import org.junit.Test;

/**
 * Comprehensive unit tests for LoginService.
 * 
 * Covers:
 * - Valid login
 * - Invalid credentials
 * - Null testing
 * - Empty testing
 * - Boundary testing
 * - Equivalence partitioning
 * - Decision-table combinations
 * - Security testing
 * - Format validation
 * 
 * @author Vanshika
 */
public class TestLoginService {

	/*
	 * =========================================================
	 * VALID LOGIN TESTS
	 * =========================================================
	 */

	@Test
	public void testValidLogin() {

		Assert.assertTrue(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testUsernameLeadingSpaces() {

		Assert.assertTrue(
				LoginService.login(
						"   ahsan",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testUsernameTrailingSpaces() {

		Assert.assertTrue(
				LoginService.login(
						"ahsan   ",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testPasswordLeadingSpaces() {

		Assert.assertTrue(
				LoginService.login(
						"ahsan",
						"   ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testPasswordTrailingSpaces() {

		Assert.assertTrue(
				LoginService.login(
						"ahsan",
						"ahsan_pass   ",
						"2000-01-01"));
	}

	@Test
	public void testDobLeadingSpaces() {

		Assert.assertTrue(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"   2000-01-01"));
	}

	@Test
	public void testDobTrailingSpaces() {

		Assert.assertTrue(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"2000-01-01   "));
	}

	/*
	 * =========================================================
	 * INVALID USERNAME TESTS
	 * =========================================================
	 */

	@Test
	public void testWrongUsername() {

		Assert.assertFalse(
				LoginService.login(
						"wronguser",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testUsernameCaseSensitive() {

		Assert.assertFalse(
				LoginService.login(
						"AHSAN",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testUsernameOnlyOneCharacter() {

		Assert.assertFalse(
				LoginService.login(
						"a",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testLongUsername() {

		Assert.assertFalse(
				LoginService.login(
						"aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testNumericUsername() {

		Assert.assertFalse(
				LoginService.login(
						"123456",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testSpecialCharacterUsername() {

		Assert.assertFalse(
				LoginService.login(
						"@#$%",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testUsernameWithSpacesInside() {

		Assert.assertFalse(
				LoginService.login(
						"ah san",
						"ahsan_pass",
						"2000-01-01"));
	}

	/*
	 * =========================================================
	 * INVALID PASSWORD TESTS
	 * =========================================================
	 */

	@Test
	public void testWrongPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"wrongpass",
						"2000-01-01"));
	}

	@Test
	public void testPasswordCaseSensitive() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"AHSAN_PASS",
						"2000-01-01"));
	}

	@Test
	public void testPasswordOneCharacter() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"a",
						"2000-01-01"));
	}

	@Test
	public void testLongPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"bbbbbbbbbbbbbbbbbbbbbbbbbbbb",
						"2000-01-01"));
	}

	@Test
	public void testNumericPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"123456",
						"2000-01-01"));
	}

	@Test
	public void testSpecialCharacterPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"!@#$%",
						"2000-01-01"));
	}

	@Test
	public void testPasswordWithSpacesInside() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan pass",
						"2000-01-01"));
	}

	/*
	 * =========================================================
	 * INVALID DOB TESTS
	 * =========================================================
	 */

	@Test
	public void testWrongDob() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"1999-01-01"));
	}

	@Test
	public void testDobFormatInvalid() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"01-01-2000"));
	}

	@Test
	public void testDobAlphabetic() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"abcdefgh"));
	}

	@Test
	public void testDobWithSpacesInside() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"2000 01 01"));
	}

	@Test
	public void testBoundaryDobLower() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"1999-12-31"));
	}

	@Test
	public void testBoundaryDobUpper() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"2000-01-02"));
	}

	/*
	 * =========================================================
	 * NULL TESTS
	 * =========================================================
	 */

	@Test
	public void testNullUsername() {

		Assert.assertFalse(
				LoginService.login(
						null,
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testNullPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						null,
						"2000-01-01"));
	}

	@Test
	public void testNullDob() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						null));
	}

	@Test
	public void testAllNull() {

		Assert.assertFalse(
				LoginService.login(
						null,
						null,
						null));
	}

	/*
	 * =========================================================
	 * EMPTY TESTS
	 * =========================================================
	 */

	@Test
	public void testEmptyUsername() {

		Assert.assertFalse(
				LoginService.login(
						"",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testEmptyPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"",
						"2000-01-01"));
	}

	@Test
	public void testEmptyDob() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						""));
	}

	@Test
	public void testAllEmpty() {

		Assert.assertFalse(
				LoginService.login(
						"",
						"",
						""));
	}

	/*
	 * =========================================================
	 * SPACE TESTS
	 * =========================================================
	 */

	@Test
	public void testSpacesUsername() {

		Assert.assertFalse(
				LoginService.login(
						"   ",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testSpacesPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"   ",
						"2000-01-01"));
	}

	@Test
	public void testSpacesDob() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"   "));
	}

	/*
	 * =========================================================
	 * DECISION TABLE COMBINATIONS
	 * =========================================================
	 */

	@Test
	public void testCorrectUsernameWrongPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"wrong",
						"2000-01-01"));
	}

	@Test
	public void testWrongUsernameCorrectPassword() {

		Assert.assertFalse(
				LoginService.login(
						"wrong",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testWrongUsernameWrongPassword() {

		Assert.assertFalse(
				LoginService.login(
						"wrong",
						"wrong",
						"2000-01-01"));
	}

	@Test
	public void testCorrectUsernameWrongDob() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"ahsan_pass",
						"1999-01-01"));
	}

	/*
	 * =========================================================
	 * SECURITY TESTS
	 * =========================================================
	 */

	@Test
	public void testSqlInjectionUsername() {

		Assert.assertFalse(
				LoginService.login(
						"' OR '1'='1",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testSqlInjectionPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"' OR '1'='1",
						"2000-01-01"));
	}

	@Test
	public void testHtmlInjectionUsername() {

		Assert.assertFalse(
				LoginService.login(
						"<html>",
						"ahsan_pass",
						"2000-01-01"));
	}

	@Test
	public void testHtmlInjectionPassword() {

		Assert.assertFalse(
				LoginService.login(
						"ahsan",
						"<script>",
						"2000-01-01"));
	}
}