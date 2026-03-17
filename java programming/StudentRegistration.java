import java.io.*; 
import javax.servlet.*; 
import javax.servlet.http.*; 

public class DynamicServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,
                        HttpServletResponse res)
                        throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<form method=post>");
        out.println("<h2>ENTER YOUR NAME:</h2>");
        out.println("<input type=\"text\" name=\"Name\" id=\"Name\" placeholder=\"Enter your Name\">");
