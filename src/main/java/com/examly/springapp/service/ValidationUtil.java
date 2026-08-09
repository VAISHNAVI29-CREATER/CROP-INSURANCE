package com.examly.springapp.service;

import com.examly.springapp.exception.InvalidNameException;
import com.examly.springapp.exception.InvalidPhoneException;
import org.springframework.stereotype.Component;

/**
 * Shared field validation rules, per SRS Appendix C (Validation Rules Summary).
 */
@Component
public class ValidationUtil {

    private static final String NAME_PATTERN = "^[a-zA-Z ]{2,100}$";
    private static final String PHONE_PATTERN = "^[0-9]{10}$";

    public void validateName(String name) {
        if (name == null || !name.matches(NAME_PATTERN)) {
            throw new InvalidNameException("Name must not contain numbers or special characters");
        }
    }

    public void validatePhone(String phone) {
        if (phone == null || !phone.matches(PHONE_PATTERN)) {
            throw new InvalidPhoneException("Phone Number must be exactly 10 digits long");
        }
    }
}
