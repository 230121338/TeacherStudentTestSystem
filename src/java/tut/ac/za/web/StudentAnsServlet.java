
package tut.ac.za.web;

import java.io.IOException;
import java.io.PrintWriter;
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
        
        String url  = "results_outcome.jsp" ;
        
        String name = request.getParameter("name");
        String a1 = request.getParameter("sq1");
        String a2 = request.getParameter("sq2");
        String a3 = request.getParameter("sq3");
        String a4 = request.getParameter("sq4");
        
        if(name == null || !name.matches("[a-zA-Z ]{1,50}")
                || !isSingleLetter(a1) || !isSingleLetter(a2)
                || !isSingleLetter(a3) || !isSingleLetter(a4)){
            
            RequestDispatcher err = request.getRequestDispatcher("error_name.jsp");
            err.forward(request, response);
            return;
        }
        
        Character sq1 = a1.charAt(0);
        Character sq2 = a2.charAt(0);
        Character sq3 = a3.charAt(0);
        Character sq4 = a4.charAt(0);
        
        ServletContext context = getServletContext();
        Character tq1 = (Character) context.getAttribute("tq1");
        Character tq2 = (Character) context.getAttribute("tq2");
        Character tq3 = (Character) context.getAttribute("tq3");
        Character tq4 = (Character) context.getAttribute("tq4");
        
        Double number = 0.0 ;
        String results = "Fail" ;
        
        if(sq1 == tq1){
            
            number = number + 1 ;
        }
        if(sq2 == tq2){
            
            number = number + 1 ;
        }
        if(sq3 == tq3){
            
            number = number + 1 ;
        }
        if(sq4 == tq4){
            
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
        sfl.create(stud);
        
        RequestDispatcher dis = request.getRequestDispatcher(url);
        dis.forward(request, response);
    }

    private boolean isSingleLetter(String value) {
        
        return value != null && value.matches("[a-zA-Z]");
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