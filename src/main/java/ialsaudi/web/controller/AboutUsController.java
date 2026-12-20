package ialsaudi.web.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.HttpRequestHandler;

import java.io.IOException;

public class AboutUsController implements HttpRequestHandler {
    @Override
    public void handleRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("HELLOOOOOOOOOOOOOOOOOOOOOHFJLADFJSOPDSHFOISDFSOIPI");

        request.getRequestDispatcher("WEB-INF/views/about-us.jsp")
                .forward(request, response);
    }
}
