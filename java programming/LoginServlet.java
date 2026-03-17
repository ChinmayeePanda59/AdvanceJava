import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 

public class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,
                        HttpServletResponse res)
                        throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<form method=post>");
        out.println("<h2>ENTER YOUR NAME:</h2>");
        out.println("<input type=\"text\" name=\"Name\" id=\"Name\" placeholder=\"Enter your Name\">");
        out.println("<h2>ENTER YOUR PASSWORD:</h2>");
        out.println("<input type=\"password\" name=\"Password\" id=\"Password\" placeholder=\"Enter your Password\">");
        out.println("<input type=\"submit\" value =\"Submit\">" );
        out.println("</form>");
    }
protected void doPost(HttpServletRequest req,
                        HttpServletResponse res)
                        throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        String name = req.getParameter("Name");
        String password = req.getParameter("Password");
        if(name.equals("admin") && password.equals("admin123"))
        {
            out.println("<h1>Login Successfull</h1>");
        }
        else
        {
            out.println("<h1>Login Failed</h1>");
        }
    }
}