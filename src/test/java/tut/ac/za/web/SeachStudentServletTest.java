package tut.ac.za.web;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tut.ac.za.bl.StudentFacadeLocal;
import tut.ac.za.entities.Student;

class SeachStudentServletTest {

    private SeachStudentServlet servlet;
    private StudentFacadeLocal facade;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private RequestDispatcher dispatcher;

    @BeforeEach
    void setUp() {
        servlet = new SeachStudentServlet();
        facade = mock(StudentFacadeLocal.class);
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        dispatcher = mock(RequestDispatcher.class);

        ServletTestSupport.injectField(servlet, "sfl", facade);
        when(request.getRequestDispatcher(any())).thenReturn(dispatcher);
    }

    @Test
    void searchesByNameAndForwardsResults() throws Exception {
        List<Student> matches = Arrays.asList(new Student(), new Student());
        when(request.getParameter("name")).thenReturn("Alice");
        when(facade.seachStudent("Alice")).thenReturn(matches);

        servlet.doPost(request, response);

        verify(facade).seachStudent("Alice");
        verify(request).setAttribute("list", matches);
        verify(request).getRequestDispatcher("seachstudent_outcome.jsp");
        verify(dispatcher).forward(request, response);
    }
}
