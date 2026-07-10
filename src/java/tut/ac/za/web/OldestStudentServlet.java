
package tut.ac.za.web;

import java.io.IOException;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import tut.ac.za.bl.StudentFacadeLocal;
import tut.ac.za.entities.Student;

public class OldestStudentServlet extends HttpServlet {

    @EJB
    private StudentFacadeLocal sfl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Student> list;
        try {
            list = sfl.oldestStudent();
        } catch (RuntimeException ex) {
            throw new ServletException("Unable to load the oldest student.", ex);
        }
        String url = "oldeststudent_outcome.jsp";

        request.setAttribute("list", list);

        RequestDispatcher disp = request.getRequestDispatcher(url);
        disp.forward(request, response);
    }
}
