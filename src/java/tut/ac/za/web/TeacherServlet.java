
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
        
        Character tq1 = (request.getParameter("tq1")).charAt(0);
        Character tq2 = (request.getParameter("tq2")).charAt(0);
        Character tq3 = (request.getParameter("tq3")).charAt(0);
        Character tq4 = (request.getParameter("tq4")).charAt(0);
        
        if(!(Character.isLowerCase(tq1) && Character.isLowerCase(tq2) &&
             Character.isLowerCase(tq3) && Character.isLowerCase(tq4))) {
            
                  url = "error.jsp";
         }

        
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
}