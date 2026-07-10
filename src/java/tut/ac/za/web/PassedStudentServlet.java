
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

public class PassedStudentServlet extends HttpServlet {

    @EJB
    private StudentFacadeLocal sfl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "passedstudent_outcome.jsp" ;

        List<Student> list;
        try {
            list = sfl.passedStudents();
        } catch (RuntimeException ex) {
            throw new ServletException("Unable to load the students who passed.", ex);
        }

        request.setAttribute("list", list);

        RequestDispatcher disp = request.getRequestDispatcher(url);
        disp.forward(request, response);
    }
}
