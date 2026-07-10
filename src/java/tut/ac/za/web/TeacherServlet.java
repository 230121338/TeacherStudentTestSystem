
package tut.ac.za.web;

import java.io.IOException;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import tut.ac.za.util.ServletUtils;

public class TeacherServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "teacher_ans_outcome.jsp" ;

        Character[] answers = ServletUtils.readAnswers(request, "tq", 4);

        boolean allLowerCase = true;
        for (Character answer : answers) {
            if (!Character.isLowerCase(answer)) {
                allLowerCase = false;
            }
        }
        if (!allLowerCase) {
            url = "error.jsp";
        }

        ServletContext context = getServletContext();
        for (int i = 0; i < answers.length; i++) {
            context.setAttribute("tq" + (i + 1), answers[i]);
        }

        ServletUtils.setAnswerAttributes(request, "tq", answers);

        ServletUtils.forward(request, response, url);
    }
}
