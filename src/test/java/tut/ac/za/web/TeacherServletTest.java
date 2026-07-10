package tut.ac.za.web;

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

class TeacherServletTest {

    private TeacherServlet servlet;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private ServletContext context;
    private RequestDispatcher dispatcher;

    @BeforeEach
    void setUp() {
        servlet = spy(new TeacherServlet());
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        context = mock(ServletContext.class);
        dispatcher = mock(RequestDispatcher.class);

        doReturn(context).when(servlet).getServletContext();
        when(request.getRequestDispatcher(any())).thenReturn(dispatcher);
    }

    private void stubAnswers(String q1, String q2, String q3, String q4) {
        when(request.getParameter("tq1")).thenReturn(q1);
        when(request.getParameter("tq2")).thenReturn(q2);
        when(request.getParameter("tq3")).thenReturn(q3);
        when(request.getParameter("tq4")).thenReturn(q4);
    }

    @Test
    void lowercaseAnswersForwardToOutcomeAndStoreContextAttributes() throws Exception {
        stubAnswers("a", "b", "c", "d");

        servlet.doPost(request, response);

        verify(context).setAttribute("tq1", 'a');
        verify(context).setAttribute("tq4", 'd');
        verify(request).setAttribute("tq1", 'a');
        verify(request).getRequestDispatcher("teacher_ans_outcome.jsp");
        verify(dispatcher).forward(request, response);
    }

    @Test
    void uppercaseAnswerForwardsToErrorPage() throws Exception {
        stubAnswers("A", "b", "c", "d");

        servlet.doPost(request, response);

        verify(request).getRequestDispatcher("error.jsp");
    }

    @Test
    void contextAttributesUseFirstCharacterOfEachParameter() throws Exception {
        stubAnswers("abc", "def", "ghi", "jkl");

        servlet.doPost(request, response);

        ArgumentCaptor<Character> captor = ArgumentCaptor.forClass(Character.class);
        verify(context).setAttribute(org.mockito.ArgumentMatchers.eq("tq2"), captor.capture());
        org.junit.jupiter.api.Assertions.assertEquals('d', captor.getValue());
    }
}
