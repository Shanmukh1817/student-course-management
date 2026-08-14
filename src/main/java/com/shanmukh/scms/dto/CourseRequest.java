package com.shanmukh.scms.dto;

import jakarta.validation.constraints.NotBlank;

public class CourseRequest {
    @NotBlank
    private String code;

    @NotBlank
    private String title;

    private Integer credits;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }
}
