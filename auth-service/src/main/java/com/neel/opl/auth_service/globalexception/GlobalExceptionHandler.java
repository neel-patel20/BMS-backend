package com.neel.opl.auth_service.globalexception;


import com.neel.opl.auth_service.exception.Response;
import com.neel.opl.auth_service.myexceptions.AccountLockedException;
import com.neel.opl.auth_service.myexceptions.AccountNotApprovedException;
import com.neel.opl.auth_service.myexceptions.NotFoundException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Response> nofoundException(NotFoundException ex, HttpServletRequest req)
    {
        Response rs = new Response();
        rs.setMessage(ex.getErrorMsg());
        rs.setStatus(String.valueOf(HttpStatus.NOT_FOUND));
        rs.setDateTime(ex.getLocalDateTime());
        rs.setPath(req.getRequestURI());
        return new ResponseEntity<>(rs, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AccountLockedException.class)
    public ResponseEntity<Response> handleAccountLocked(AccountLockedException ex, HttpServletRequest req) {
        Response rs = new Response();
        rs.setMessage("Account is locked. Try again in " + ex.getRemainingMinutes() + " min " + ex.getRemainingSeconds() + " sec.");
        rs.setStatus(String.valueOf(HttpStatus.LOCKED));
        rs.setDateTime(LocalDateTime.now());
        rs.setPath(req.getRequestURI());
        return new ResponseEntity<>(rs, HttpStatus.LOCKED);
    }

    @ExceptionHandler(AccountNotApprovedException.class)
    public ResponseEntity<Response> handleAccountNotApproved(AccountNotApprovedException ex, HttpServletRequest req) {
        // PENDING → 403 Forbidden, REJECTED → 403 Forbidden
        Response rs = new Response();
        rs.setMessage(ex.getMessage());
        rs.setStatus(String.valueOf(HttpStatus.FORBIDDEN));
        rs.setDateTime(LocalDateTime.now());
        rs.setPath(req.getRequestURI());
        return new ResponseEntity<>(rs, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Response> handleEntityValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->  {
            String field = error.getField();
            String defaultMessage = error.getDefaultMessage();
            errors.put(field,defaultMessage);
        });

        Response rs = new Response();
        rs.setMessage("Validation failed");
        rs.setStatus(String.valueOf(HttpStatus.NOT_FOUND));
        rs.setDateTime(LocalDateTime.now());
        rs.setPath(req.getRequestURI());
        rs.setErrors(errors);

        return new ResponseEntity<>(rs, HttpStatus.BAD_REQUEST);
    }

    // ----------------------------
    // JPA / Entity Exceptions
    // ----------------------------

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Response> handleEntityNotFound(EntityNotFoundException ex) {
        Response rs = new Response();
        rs.setMessage(ex.getMessage());
        rs.setStatus(String.valueOf(HttpStatus.NOT_FOUND));
        rs.setDateTime(LocalDateTime.now());
        return new ResponseEntity<>(rs, HttpStatus.BAD_REQUEST);
    }

    // ----------------------------
    // HTTP / Framework Exceptions
    // ----------------------------

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<Response> handleNoHandlerFound(NoHandlerFoundException ex) {
        Response rs = new Response();
        rs.setMessage("URL not found");
        rs.setStatus(String.valueOf(HttpStatus.NOT_FOUND));
        rs.setDateTime(LocalDateTime.now());
        return new ResponseEntity<>(rs, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Response> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex, HttpServletRequest req) {
        Response rs = new Response();
        rs.setMessage(ex.getMessage());
        rs.setStatus(String.valueOf(HttpStatus.METHOD_NOT_ALLOWED));
        rs.setDateTime(LocalDateTime.now());
        rs.setPath(req.getRequestURI());
        return new ResponseEntity<>(rs, HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Response> handleHttpMessageNotReadable(HttpMessageNotReadableException ex, HttpServletRequest req) {
        Response rs = new Response();
        rs.setMessage("Malformed JSON request: " + ex.getMostSpecificCause().getMessage());
        rs.setStatus(String.valueOf(HttpStatus.BAD_REQUEST));
        rs.setDateTime(LocalDateTime.now());
        rs.setPath(req.getRequestURI());
        return new ResponseEntity<>(rs, HttpStatus.BAD_REQUEST);
    }

    // ----------------------------
    // Runtime Exceptions
    // ----------------------------

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Response> handleRuntimeException(RuntimeException ex, HttpServletRequest req) {
        Response rs = new Response();
        rs.setMessage(ex.getMessage());
        rs.setStatus(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR));
        rs.setDateTime(LocalDateTime.now());
        rs.setPath(req.getRequestURI());
        return new ResponseEntity<>(rs, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // ----------------------------
    // Fallback / Generic Exception
    // ----------------------------

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response> handleAllExceptions(Exception ex, HttpServletRequest req) {
        Response rs = new Response();
        rs.setMessage("Internal server error");
        rs.setStatus(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR));
        rs.setDateTime(LocalDateTime.now());
        rs.setPath(req.getRequestURI());
        // Log internally for debugging
        ex.printStackTrace();
        return new ResponseEntity<>(rs, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
