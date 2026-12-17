package com.demo.exceptions;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

public class GlobalExceptionHandler extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void service(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Throwable exception = (Throwable) request.getAttribute(
                "javax.servlet.error.exception");

        if (exception != null) {
            request.setAttribute("errorMessage",
                    "Something went wrong. Please try again.");
        }

        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

        request.getRequestDispatcher("/error.jsp")
                .forward(request, response);
    }
}