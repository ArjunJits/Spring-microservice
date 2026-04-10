package com.learn.app.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({"salary"})
public record Employee(int empId, String name, Double salary) {
    public Employee() {
        this(0, null, null);
    }

    public Integer id() {
        return empId;
    }
    // this is new way of creating record done tq
}
