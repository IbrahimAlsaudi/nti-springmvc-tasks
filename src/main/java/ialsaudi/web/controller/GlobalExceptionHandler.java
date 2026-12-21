package ialsaudi.web.controller;

import ialsaudi.exception.AnimeNotFoundException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(AnimeNotFoundException.class)
    public ProblemDetail handleAnimeNotFound(AnimeNotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);

        problem.setTitle("Anime Not Found :(");
        problem.setDetail(ex.getMessage());

        return problem;
    }


//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
//        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
//
//        problem.setTitle("Validation Failed !");
//        problem.setDetail("One or more fields contain invalid values");
//
//        Map<String, String> errors = new HashMap<>();
//
//        ex.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
//
//        problem.setProperty("errors", errors);
//        return problem;
//    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {
        ProblemDetail problem = ProblemDetail.forStatus(status);
        problem.setTitle("Validation Failed!");
        problem.setDetail("One or more fields contain invalid values");
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(
                        error.getField(),
                        error.getDefaultMessage()
                )
        );
        problem.setProperty("errors", errors);
        return handleExceptionInternal(
                ex, problem, headers, status, request
        );
    }
}
