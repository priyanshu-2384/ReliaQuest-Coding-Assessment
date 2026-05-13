package com.challenge.api.model;

import java.time.Instant;
import lombok.Data;

@Data
public class CreateEmployeeRequest {

    private String firstName;
    private String lastName;
    private Integer salary;
    private Integer age;
    private String jobTitle;
    private String email;
    // optional — defaults to now() if not provided
    private Instant contractHireDate;
}
