
package tut.ac.za.web;

import java.io.IOException;
import java.util.Date;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import tut.ac.za.bl.StudentFacadeLocal;
import tut.ac.za.entities.Student;

public class StudentAnsServlet extends HttpServlet {

    @EJB
    private StudentFacadeLocal sfl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.getRequestDispatcher("error_name.jsp").forward(request, response);
            return;
        }
        name = name.trim();

        String sq1Parameter = request.getParameter("sq1");
        String sq2Parameter = request.getParameter("sq2");
        String sq3Parameter = request.getParameter("sq3");
        String sq4Parameter = request.getParameter("sq4");

        if (!(isValidAnswer(sq1Parameter) && isValidAnswer(sq2Parameter)
                && isValidAnswer(sq3Parameter) && isValidAnswer(sq4Parameter))) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        Character sq1 = sq1Parameter.charAt(0);
        Character sq2 = sq2Parameter.charAt(0);
        Character sq3 = sq3Parameter.charAt(0);
        Character sq4 = sq4Parameter.charAt(0);

        ServletContext context = getServletContext();
        Character tq1 = (Character) context.getAttribute("tq1");
        Character tq2 = (Character) context.getAttribute("tq2");
        Character tq3 = (Character) context.getAttribute("tq3");
        Character tq4 = (Character) context.getAttribute("tq4");

        if (tq1 == null || tq2 == null || tq3 == null || tq4 == null) {
            response.sendError(HttpServletResponse.SC_CONFLICT,
                    "The teacher must set the answers before students take the test.");
            return;
        }

        Double number = 0.0 ;
        String results = "Fail" ;

        if(sq1.equals(tq1)){

            number = number + 1 ;
        }
        if(sq2.equals(tq2)){

            number = number + 1 ;
        }
        if(sq3.equals(tq3)){

            number = number + 1 ;
        }
        if(sq4.equals(tq4)){

            number = number + 1 ;
        }

        Double per = (number / 4) * 100 ;

        if(per >= 50){

            results = "Pass" ;
        }

        request.setAttribute("sq1", sq1);
        request.setAttribute("sq2", sq2);
        request.setAttribute("sq3", sq3);
        request.setAttribute("sq4", sq4);

        request.setAttribute("tq1", tq1);
        request.setAttribute("tq2", tq2);
        request.setAttribute("tq3", tq3);
        request.setAttribute("tq4", tq4);

        request.setAttribute("per", per);
        request.setAttribute("number", number);
        request.setAttribute("results", results);
        request.setAttribute("name", name);

        Student stud = createStudent(name , results , number , per , sq1 , sq2 , sq3 , sq4);
        try {
            sfl.create(stud);
        } catch (RuntimeException ex) {
            throw new ServletException("Unable to save the student test result.", ex);
        }

        RequestDispatcher dis = request.getRequestDispatcher("results_outcome.jsp");
        dis.forward(request, response);
    }

    private boolean isValidAnswer(String answer) {
        return answer != null && answer.matches("[a-d]");
    }

    private Student createStudent(String name, String results, Double number, Double per, Character sq1, Character sq2, Character sq3, Character sq4) {

        Student s = new Student();

        s.setName(name);
        s.setResults(results);
        s.setMarks(number);
        s.setPercentage(per);
        s.setQuetion1(sq1);
        s.setQuetion2(sq2);
        s.setQuetion3(sq3);
        s.setQuetion4(sq4);
        s.setCreationDate(new Date());

        return s;
    }
}
