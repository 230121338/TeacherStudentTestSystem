package tut.ac.za.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tut.ac.za.bl.StudentFacadeLocal;
import tut.ac.za.entities.Student;

class StudentAnsServletTest {

    private StudentAnsServlet servlet;
    private StudentFacadeLocal facade;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private ServletContext context;
    private RequestDispatcher dispatcher;

    @BeforeEach
    void setUp() {
        servlet = spy(new StudentAnsServlet());
        facade = mock(StudentFacadeLocal.class);
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        context = mock(ServletContext.class);
        dispatcher = mock(RequestDispatcher.class);

        ServletTestSupport.injectField(servlet, "sfl", facade);
        doReturn(context).when(servlet).getServletContext();
        when(request.getRequestDispatcher(any())).thenReturn(dispatcher);
    }

    private void stubStudentAnswers(String a1, String a2, String a3, String a4, String name) {
        when(request.getParameter("sq1")).thenReturn(a1);
        when(request.getParameter("sq2")).thenReturn(a2);
        when(request.getParameter("sq3")).thenReturn(a3);
        when(request.getParameter("sq4")).thenReturn(a4);
        when(request.getParameter("name")).thenReturn(name);
    }

    private void stubTeacherAnswers(char t1, char t2, char t3, char t4) {
        when(context.getAttribute("tq1")).thenReturn(t1);
        when(context.getAttribute("tq2")).thenReturn(t2);
        when(context.getAttribute("tq3")).thenReturn(t3);
        when(context.getAttribute("tq4")).thenReturn(t4);
    }

    @Test
    void allCorrectAnswersProduceFullMarksAndPass() throws Exception {
        stubStudentAnswers("a", "b", "c", "d", "Alice");
        stubTeacherAnswers('a', 'b', 'c', 'd');

        servlet.doPost(request, response);

        verify(request).setAttribute("number", 4.0);
        verify(request).setAttribute("per", 100.0);
        verify(request).setAttribute("results", "Pass");
        verify(request).setAttribute("name", "Alice");
        verify(request).getRequestDispatcher("results_outcome.jsp");
        verify(dispatcher).forward(request, response);
    }

    @Test
    void halfCorrectAnswersScoreFiftyPercentAndPass() throws Exception {
        stubStudentAnswers("a", "b", "x", "y", "Bob");
        stubTeacherAnswers('a', 'b', 'c', 'd');

        servlet.doPost(request, response);

        verify(request).setAttribute("number", 2.0);
        verify(request).setAttribute("per", 50.0);
        verify(request).setAttribute("results", "Pass");
    }

    @Test
    void oneCorrectAnswerScoresTwentyFivePercentAndFails() throws Exception {
        stubStudentAnswers("a", "x", "y", "z", "Carol");
        stubTeacherAnswers('a', 'b', 'c', 'd');

        servlet.doPost(request, response);

        verify(request).setAttribute("number", 1.0);
        verify(request).setAttribute("per", 25.0);
        verify(request).setAttribute("results", "Fail");
    }

    @Test
    void createdStudentReflectsSubmittedAnswers() throws Exception {
        stubStudentAnswers("a", "b", "c", "d", "Dave");
        stubTeacherAnswers('a', 'b', 'c', 'd');

        servlet.doPost(request, response);

        ArgumentCaptor<Student> captor = ArgumentCaptor.forClass(Student.class);
        verify(facade).create(captor.capture());
        Student saved = captor.getValue();
        assertEquals("Dave", saved.getName());
        assertEquals("Pass", saved.getResults());
        assertEquals(4.0, saved.getMarks());
        assertEquals(100.0, saved.getPercentage());
        assertEquals('a', saved.getQuetion1());
        assertEquals('d', saved.getQuetion4());
    }

    @Test
    void missingNameForwardsToErrorNamePage() throws Exception {
        stubStudentAnswers("a", "b", "c", "d", null);
        stubTeacherAnswers('a', 'b', 'c', 'd');

        servlet.doPost(request, response);

        verify(request).getRequestDispatcher("error_name.jsp");
    }
}
