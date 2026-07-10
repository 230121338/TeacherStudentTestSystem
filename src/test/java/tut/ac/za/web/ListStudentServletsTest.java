package tut.ac.za.web;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tut.ac.za.bl.StudentFacadeLocal;
import tut.ac.za.entities.Student;

/**
 * Covers the four servlets that simply query the facade, expose the result
 * as the {@code list} request attribute and forward to a fixed JSP.
 */
class ListStudentServletsTest {

    private StudentFacadeLocal facade;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private RequestDispatcher dispatcher;
    private final List<Student> students = Arrays.asList(new Student(), new Student());

    @BeforeEach
    void setUp() {
        facade = mock(StudentFacadeLocal.class);
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        dispatcher = mock(RequestDispatcher.class);
        when(request.getRequestDispatcher(any())).thenReturn(dispatcher);
    }

    private void invoke(HttpServlet servlet) throws Exception {
        ServletTestSupport.injectField(servlet, "sfl", facade);
        HttpServlet spied = servlet;
        // doPost is protected but accessible from the same package.
        callDoPost(spied);
    }

    private void callDoPost(HttpServlet servlet) throws Exception {
        if (servlet instanceof ViewAllStudentsServlet) {
            ((ViewAllStudentsServlet) servlet).doPost(request, response);
        } else if (servlet instanceof PassedStudentServlet) {
            ((PassedStudentServlet) servlet).doPost(request, response);
        } else if (servlet instanceof FailedStudentServlet) {
            ((FailedStudentServlet) servlet).doPost(request, response);
        } else if (servlet instanceof OldestStudentServlet) {
            ((OldestStudentServlet) servlet).doPost(request, response);
        }
    }

    @Test
    void viewAllStudentsForwardsFindAll() throws Exception {
        when(facade.findAll()).thenReturn(students);

        invoke(new ViewAllStudentsServlet());

        verify(facade).findAll();
        verify(request).setAttribute("list", students);
        verify(request).getRequestDispatcher("viewallstudents_outcome.jsp");
        verify(dispatcher).forward(request, response);
    }

    @Test
    void passedStudentsForwardsPassedList() throws Exception {
        when(facade.passedStudents()).thenReturn(students);

        invoke(new PassedStudentServlet());

        verify(facade).passedStudents();
        verify(request).setAttribute("list", students);
        verify(request).getRequestDispatcher("passedstudent_outcome.jsp");
        verify(dispatcher).forward(request, response);
    }

    @Test
    void failedStudentsForwardsFailedList() throws Exception {
        when(facade.failStudents()).thenReturn(students);

        invoke(new FailedStudentServlet());

        verify(facade).failStudents();
        verify(request).setAttribute("list", students);
        verify(request).getRequestDispatcher("failedstudent_outcome.jsp");
        verify(dispatcher).forward(request, response);
    }

    @Test
    void oldestStudentForwardsOldestList() throws Exception {
        when(facade.oldestStudent()).thenReturn(students);

        invoke(new OldestStudentServlet());

        verify(facade).oldestStudent();
        verify(request).setAttribute("list", students);
        verify(request).getRequestDispatcher("oldeststudent_outcome.jsp");
        verify(dispatcher).forward(request, response);
    }
}
