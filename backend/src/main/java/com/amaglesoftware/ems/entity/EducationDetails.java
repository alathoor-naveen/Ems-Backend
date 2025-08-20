package com.amaglesoftware.ems.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "education_details")
public class EducationDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "education_id")
    private Integer educationId;

    @Column(name = "employee_id", nullable = false)
    private Integer employeeId;

    @Column(name = "qualification", length = 100, nullable = false)
    private String qualification;

    @Column(name = "institution", length = 150, nullable = false)
    private String institution;

    @Column(name = "year_of_passing", nullable = false)
    private Integer yearOfPassing; 
    // MySQL YEAR can be stored as Integer in JPA

    @Column(name = "grade_percentage", precision = 5, scale = 2)
    private BigDecimal gradePercentage;
    // ✅ BigDecimal is correct for DECIMAL(5,2)

    // --- Getters and Setters ---

    public Integer getEducationId() {
        return educationId;
    }

    public void setEducationId(Integer educationId) {
        this.educationId = educationId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public Integer getYearOfPassing() {
        return yearOfPassing;
    }

    public void setYearOfPassing(Integer yearOfPassing) {
        this.yearOfPassing = yearOfPassing;
    }

    public BigDecimal getGradePercentage() {
        return gradePercentage;
    }

    public void setGradePercentage(BigDecimal gradePercentage) {
        this.gradePercentage = gradePercentage;
    }
}
