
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

public class ViewAllStudentsServlet extends HttpServlet {

    @EJB
    private StudentFacadeLocal sfl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Student> list;
        try {
            list = sfl.findAll();
        } catch (RuntimeException ex) {
            throw new ServletException("Unable to load the students.", ex);
        }

        request.setAttribute("list", list);

        RequestDispatcher disp = request.getRequestDispatcher("viewallstudents_outcome.jsp");
        disp.forward(request, response);
    }
}
