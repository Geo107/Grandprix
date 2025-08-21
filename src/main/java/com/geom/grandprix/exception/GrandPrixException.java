package com.geom.grandprix.exception;

import org.springframework.http.HttpStatus;

public class GrandPrixException extends RuntimeException {
   private HttpStatus httpStatus;
   private String message;
}
