package com.firstproject.demo.run;

import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(org.springframework.http.HttpStatus.NOT_FOUND)
public class RunNotFoundException extends RuntimeException {
    public RunNotFoundException(Integer id) {
        super("Run with ID " + id + " not found.");
    }
    
}
