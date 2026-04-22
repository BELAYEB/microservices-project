package com.microservices.evaluation.config;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RoleInterceptorTest {

    private final RoleInterceptor interceptor = new RoleInterceptor();

    @Test
    void shouldRejectWhenRoleHeaderMissing() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setMethod("GET");
        MockHttpServletResponse response = new MockHttpServletResponse();

        boolean allowed = interceptor.preHandle(request, response, new Object());

        assertFalse(allowed);
        assertTrue(response.getStatus() == HttpStatus.FORBIDDEN.value());
    }

    @Test
    void shouldAllowGetForAnyAuthenticatedRole() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setMethod("GET");
        request.addHeader("X-User-Role", "STUDENT");
        MockHttpServletResponse response = new MockHttpServletResponse();

        boolean allowed = interceptor.preHandle(request, response, new Object());

        assertTrue(allowed);
    }

    @Test
    void shouldAllowPutForTeacher() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setMethod("PUT");
        request.addHeader("X-User-Role", "TEACHER");
        MockHttpServletResponse response = new MockHttpServletResponse();

        boolean allowed = interceptor.preHandle(request, response, new Object());

        assertTrue(allowed);
    }

    @Test
    void shouldRejectPutForStudent() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setMethod("PUT");
        request.addHeader("X-User-Role", "STUDENT");
        MockHttpServletResponse response = new MockHttpServletResponse();

        boolean allowed = interceptor.preHandle(request, response, new Object());

        assertFalse(allowed);
        assertTrue(response.getStatus() == HttpStatus.FORBIDDEN.value());
    }

    @Test
    void shouldAllowDeleteForAdminOnly() {
        MockHttpServletRequest adminRequest = new MockHttpServletRequest();
        adminRequest.setMethod("DELETE");
        adminRequest.addHeader("X-User-Role", "ADMIN");
        MockHttpServletResponse adminResponse = new MockHttpServletResponse();

        boolean adminAllowed = interceptor.preHandle(adminRequest, adminResponse, new Object());

        assertTrue(adminAllowed);

        MockHttpServletRequest teacherRequest = new MockHttpServletRequest();
        teacherRequest.setMethod("DELETE");
        teacherRequest.addHeader("X-User-Role", "TEACHER");
        MockHttpServletResponse teacherResponse = new MockHttpServletResponse();

        boolean teacherAllowed = interceptor.preHandle(teacherRequest, teacherResponse, new Object());

        assertFalse(teacherAllowed);
        assertTrue(teacherResponse.getStatus() == HttpStatus.FORBIDDEN.value());
    }
}
