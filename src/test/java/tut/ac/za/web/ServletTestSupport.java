package tut.ac.za.web;

import java.lang.reflect.Field;

/**
 * Small helpers shared by the servlet unit tests.
 */
final class ServletTestSupport {

    private ServletTestSupport() {
    }

    /**
     * Injects a value into a private field (used to satisfy the {@code @EJB}
     * facade dependencies that are normally wired by the container).
     */
    static void injectField(Object target, String fieldName, Object value) {
        try {
            Field field = target.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(target, value);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to inject field '" + fieldName + "'", e);
        }
    }
}
