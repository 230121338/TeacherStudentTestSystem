
package tut.ac.za.web;

import java.io.IOException;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import tut.ac.za.bl.StudentFacadeLocal;
import tut.ac.za.entities.Student;
import tut.ac.za.util.ServletUtils;

public class SeachStudentServlet extends HttpServlet {

    @EJB
    private StudentFacadeLocal sfl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String url = "seachstudent_outcome.jsp";

        if(name == null && !name.matches("[a-zA-Z]+")){

            url = "seach_error.jsp";
        }

        List<Student> list = sfl.seachStudent(name);

        ServletUtils.forwardWithList(request, response, url, list);
    }
}
