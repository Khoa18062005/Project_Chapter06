

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/index.jsp";

        // get current action
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";  // default action
        }

        // perform action
        if (action.equals("join")) {
            url = "/index.jsp";  // **đổi .html → .jsp**
        }
        else if (action.equals("add")) {

            // get parameters
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            // create User
            User user = new User(firstName, lastName, email);

            // save to db
            UserDB.insert(user);

            // set User for thanks page
            request.setAttribute("user", user);
            url = "/thanks.jsp";
        }

        // forward
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}