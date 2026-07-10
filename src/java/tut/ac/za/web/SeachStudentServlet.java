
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

public class SeachStudentServlet extends HttpServlet {

    @EJB
    private StudentFacadeLocal sfl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        if (name == null || !name.matches("[a-zA-Z]+")) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.getRequestDispatcher("seach_error.jsp").forward(request, response);
            return;
        }

        List<Student> list;
        try {
            list = sfl.seachStudent(name);
        } catch (RuntimeException ex) {
            throw new ServletException("Unable to search for the student.", ex);
        }

        request.setAttribute("list", list);

        RequestDispatcher disp = request.getRequestDispatcher("seachstudent_outcome.jsp");
        disp.forward(request, response);
    }
}
