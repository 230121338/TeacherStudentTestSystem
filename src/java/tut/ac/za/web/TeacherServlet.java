
package tut.ac.za.web;

import java.io.IOException;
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

        String tq1Parameter = request.getParameter("tq1");
        String tq2Parameter = request.getParameter("tq2");
        String tq3Parameter = request.getParameter("tq3");
        String tq4Parameter = request.getParameter("tq4");

        if (!(isValidAnswer(tq1Parameter) && isValidAnswer(tq2Parameter)
                && isValidAnswer(tq3Parameter) && isValidAnswer(tq4Parameter))) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        Character tq1 = tq1Parameter.charAt(0);
        Character tq2 = tq2Parameter.charAt(0);
        Character tq3 = tq3Parameter.charAt(0);
        Character tq4 = tq4Parameter.charAt(0);


        ServletContext context = getServletContext();
        context.setAttribute("tq1", tq1);
        context.setAttribute("tq2", tq2);
        context.setAttribute("tq3", tq3);
        context.setAttribute("tq4", tq4);

        request.setAttribute("tq1", tq1);
        request.setAttribute("tq2", tq2);
        request.setAttribute("tq3", tq3);
        request.setAttribute("tq4", tq4);

        RequestDispatcher disp = request.getRequestDispatcher("teacher_ans_outcome.jsp");
        disp.forward(request, response);
    }

    private boolean isValidAnswer(String answer) {
        return answer != null && answer.matches("[a-d]");
    }
}
