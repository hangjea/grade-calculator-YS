package com.demo.demo.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    private String C_type;
    private String C_code;
    private String C_name;
    private Integer C_credits;
}
