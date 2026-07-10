
package tut.ac.za.web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TeacherServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String url = "teacher_ans_outcome.jsp" ;
        
        String a1 = request.getParameter("tq1");
        String a2 = request.getParameter("tq2");
        String a3 = request.getParameter("tq3");
        String a4 = request.getParameter("tq4");
        
        if(!isLowerCaseLetter(a1) || !isLowerCaseLetter(a2)
                || !isLowerCaseLetter(a3) || !isLowerCaseLetter(a4)) {
            
            RequestDispatcher err = request.getRequestDispatcher("error.jsp");
            err.forward(request, response);
            return;
        }
        
        Character tq1 = a1.charAt(0);
        Character tq2 = a2.charAt(0);
        Character tq3 = a3.charAt(0);
        Character tq4 = a4.charAt(0);

        
        ServletContext context = getServletContext();
        context.setAttribute("tq1", tq1);
        context.setAttribute("tq2", tq2);
        context.setAttribute("tq3", tq3);
        context.setAttribute("tq4", tq4);
        
        request.setAttribute("tq1", tq1);
        request.setAttribute("tq2", tq2);
        request.setAttribute("tq3", tq3);
        request.setAttribute("tq4", tq4);
        
        RequestDispatcher disp = request.getRequestDispatcher(url);
        disp.forward(request, response);
    }

    private boolean isLowerCaseLetter(String value) {
        
        return value != null && value.matches("[a-z]");
    }
}