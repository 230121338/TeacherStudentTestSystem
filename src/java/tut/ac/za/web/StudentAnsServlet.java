
package tut.ac.za.web;

import java.io.IOException;
import java.util.Date;
import javax.ejb.EJB;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import tut.ac.za.bl.StudentFacadeLocal;
import tut.ac.za.entities.Student;
import tut.ac.za.util.ServletUtils;

public class StudentAnsServlet extends HttpServlet {

    @EJB
    private StudentFacadeLocal sfl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url  = "results_outcome.jsp" ;

        Character[] studentAnswers = ServletUtils.readAnswers(request, "sq", 4);
        String name = request.getParameter("name");

        if(name == null){

            url = "error_name.jsp" ;
        }

        ServletContext context = getServletContext();
        Character[] teacherAnswers = {
            (Character) context.getAttribute("tq1"),
            (Character) context.getAttribute("tq2"),
            (Character) context.getAttribute("tq3"),
            (Character) context.getAttribute("tq4")
        };

        Double number = 0.0 ;
        String results = "Fail" ;

        for (int i = 0; i < studentAnswers.length; i++) {
            if (studentAnswers[i] == teacherAnswers[i]) {

                number = number + 1 ;
            }
        }

        Double per = (number / 4) * 100 ;

        if(per >= 50){

            results = "Pass" ;
        }

        ServletUtils.setAnswerAttributes(request, "sq", studentAnswers);
        ServletUtils.setAnswerAttributes(request, "tq", teacherAnswers);

        request.setAttribute("per", per);
        request.setAttribute("number", number);
        request.setAttribute("results", results);
        request.setAttribute("name", name);

        Student stud = createStudent(name , results , number , per ,
                studentAnswers[0] , studentAnswers[1] , studentAnswers[2] , studentAnswers[3]);
        sfl.create(stud);

        ServletUtils.forward(request, response, url);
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
