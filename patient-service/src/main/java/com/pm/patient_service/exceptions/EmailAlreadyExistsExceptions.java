package com.pm.patient_service.exceptions;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class EmailAlreadyExistsExceptions extends RuntimeException {
  public EmailAlreadyExistsExceptions(String message) {
    super(message);
  }
}
