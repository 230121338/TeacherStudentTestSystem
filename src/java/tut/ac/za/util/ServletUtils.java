
package tut.ac.za.util;

import java.io.IOException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Shared helpers for the servlets in this application. These methods capture
 * the request-handling patterns that were previously duplicated across every
 * servlet (dispatching to a JSP, exposing a result list, and reading/exposing
 * the four answer parameters).
 */
public final class ServletUtils {

    private ServletUtils() {
    }

    /**
     * Forwards the current request to the given view (JSP or HTML page).
     */
    public static void forward(HttpServletRequest request, HttpServletResponse response, String url)
            throws ServletException, IOException {

        RequestDispatcher dispatcher = request.getRequestDispatcher(url);
        dispatcher.forward(request, response);
    }

    /**
     * Exposes {@code list} under the request attribute {@code "list"} and then
     * forwards to the given view.
     */
    public static void forwardWithList(HttpServletRequest request, HttpServletResponse response,
            String url, List<?> list) throws ServletException, IOException {

        request.setAttribute("list", list);
        forward(request, response, url);
    }

    /**
     * Reads {@code count} answer parameters named {@code prefix + n}
     * (1-indexed) and returns the first character of each value.
     */
    public static Character[] readAnswers(HttpServletRequest request, String prefix, int count) {

        Character[] answers = new Character[count];
        for (int i = 0; i < count; i++) {
            answers[i] = request.getParameter(prefix + (i + 1)).charAt(0);
        }
        return answers;
    }

    /**
     * Exposes each answer under the request attribute {@code prefix + n}
     * (1-indexed), matching {@link #readAnswers}.
     */
    public static void setAnswerAttributes(HttpServletRequest request, String prefix, Character[] answers) {

        for (int i = 0; i < answers.length; i++) {
            request.setAttribute(prefix + (i + 1), answers[i]);
        }
    }
}
