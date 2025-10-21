package com.blog.exceptions;

import java.time.LocalDateTime;
import java.util.List;

public record ValidationErrorResponse (int status, String message, List<String> errors, LocalDateTime timestamp){

}
