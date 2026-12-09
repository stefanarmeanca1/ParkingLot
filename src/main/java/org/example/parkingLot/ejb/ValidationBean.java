package org.example.parkingLot.ejb;

import jakarta.ejb.Stateless;
import jakarta.validation.ConstraintViolationException;
import java.util.List;

@Stateless
public class ValidationBean
{
    public List<String> getValidationErrors(Throwable ex)
    {
        Throwable cause = ex;

        while (cause != null)
        {
            if (cause instanceof ConstraintViolationException validationException)
            {
                return validationException.getConstraintViolations()
                        .stream()
                        .map(violation -> violation.getMessage())
                        .toList();
            }

            cause = cause.getCause();
        }

        return List.of();
    }
}
