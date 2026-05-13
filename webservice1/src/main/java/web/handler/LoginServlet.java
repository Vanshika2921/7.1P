package web.handler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import web.service.LoginService;

/**
 * HTTP endpoint for login service.
 * 
 * @author Vanshika
 */
public class LoginServlet extends HttpServlet {

	@Override
	protected void doGet(
			HttpServletRequest req,
			HttpServletResponse resp)
			throws IOException, ServletException {

		showLoginPage(resp);
	}

	@Override
	protected void doPost(
			HttpServletRequest req,
			HttpServletResponse resp)
			throws IOException, ServletException {

		// Read form parameters
		String username =
				req.getParameter("username");

		String password =
				req.getParameter("passwd");

		String dob =
				req.getParameter("dob");

		System.out.println(
				"Username: " + username);

		System.out.println(
				"Password: " + password);

		System.out.println(
				"DOB: " + dob);

		// Call authentication logic
		boolean status =
				LoginService.login(
						username,
						password,
						dob);

		String loginStatus = "fail";

		if (status) {
			loginStatus = "success";
		}

		// Generate response page
		PrintWriter writer =
				resp.getWriter();

		writer.println("<html>");

		writer.println("<head>");
		writer.println(
				"<title>" +
				loginStatus +
				"</title>");
		writer.println("</head>");

		writer.println("<body>");

		writer.println(
				"<h2>Login Status: " +
				loginStatus +
				"</h2>");

		if (status) {

			writer.println(
					"<p>Authentication successful.</p>");
		}
		else {

			writer.println(
					"<p>Authentication failed.</p>");
		}

		writer.println(
				"<a href='/login'>Try Again</a>");

		writer.println("</body>");

		writer.println("</html>");
	}

	/**
	 * Displays login form.
	 * 
	 * @param resp
	 * @throws IOException
	 */
	private void showLoginPage(
			HttpServletResponse resp)
			throws IOException {

		PrintWriter writer =
				resp.getWriter();

		writer.println("<html>");

		writer.println("<head>");
		writer.println("<title>Login</title>");
		writer.println("</head>");

		writer.println("<body>");

		writer.println("<h2>Login Form</h2>");

		writer.println(
				"<form method='post' action='/login'>");

		writer.println("Username:");
		writer.println(
				"<input type='text' "
				+ "name='username' "
				+ "id='username' />");

		writer.println("<br><br>");

		writer.println("Password:");
		writer.println(
				"<input type='password' "
				+ "name='passwd' "
				+ "id='passwd' />");

		writer.println("<br><br>");

		writer.println("DOB:");
		writer.println(
				"<input type='date' "
				+ "name='dob' "
				+ "id='dob' />");

		writer.println("<br><br>");

		writer.println(
				"<button type='submit'>"
				+ "Login"
				+ "</button>");

		writer.println("</form>");

		writer.println("</body>");
		writer.println("</html>");
	}
}