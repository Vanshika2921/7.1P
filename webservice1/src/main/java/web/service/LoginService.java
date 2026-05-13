package web.service;

/**
 * Business logic to handle login functions.
 * 
 * @author Vanshika
 */
public class LoginService {

	/**
	 * Returns true if authentication is successful.
	 * 
	 * @param username
	 * @param password
	 * @param dob
	 * @return
	 */
	public static boolean login(
			String username,
			String password,
			String dob) {

		// Null validation
		if (username == null ||
			password == null ||
			dob == null) {

			return false;
		}

		// Remove leading/trailing spaces
		username = username.trim();
		password = password.trim();
		dob = dob.trim();

		// Empty validation
		if (username.isEmpty() ||
			password.isEmpty() ||
			dob.isEmpty()) {

			return false;
		}

		// DOB format validation (yyyy-mm-dd)
		if (!dob.matches("\\d{4}-\\d{2}-\\d{2}")) {

			return false;
		}

		// Username validation
		if (!username.equals("ahsan")) {

			return false;
		}

		// Password validation
		if (!password.equals("ahsan_pass")) {

			return false;
		}

		// DOB validation
		if (!dob.equals("2000-01-01")) {

			return false;
		}

		// Successful login
		return true;
	}
}