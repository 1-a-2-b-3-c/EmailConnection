package murach.email;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import murach.business.User;
import murach.data.UserDB;

public class EmailServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/index.jsp";
        String message = "";
        User user = null;

        // Get current action.
        String action = request.getParameter("action");
        if (action == null) {
            action = "join"; // Default action.
        }

        // Perform action and set URL to appropriate page.
        if (action.equals("join")) {
            // The "join" page.
        } else if (action.equals("add")) {
            // Get parameters from the request.
            String firstname = request.getParameter("firstname");
            String lastname = request.getParameter("lastname");
            String email = request.getParameter("email");

            if (UserDB.emailExists(email)) {
                message = "This email address already exists.<br>" +
                        "Please enter another email address.";
                request.setAttribute("message", message);
            }
            else {
                // Store data in User object and save User object in database.
                user = new User(email, firstname, lastname);
                UserDB.insert(user);

                // Set User object in request object and set URL.
                request.setAttribute("user", user);
                url = "/thank.jsp";   // The "thanks" page.
            }

            HttpSession session = request.getSession();
            session.setAttribute("sqlResult", message);
            session.setAttribute("sqlStatement", user);
            // Forward request and response objects to specified URL.
            getServletContext()
                    .getRequestDispatcher(url)
                    .forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
