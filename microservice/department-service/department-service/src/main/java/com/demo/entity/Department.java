package com.demo.entity;



import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String departmentName;

    private String departmentHead;

    public Department() {
    }

    public Department(Long id, String departmentName, String departmentHead) {
        this.id = id;
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    public void setDepartmentHead(String departmentHead) {
        this.departmentHead = departmentHead;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, departmentHead, departmentName);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Department))
            return false;

        Department other = (Department) obj;

        return Objects.equals(id, other.id)
                && Objects.equals(departmentName, other.departmentName)
                && Objects.equals(departmentHead, other.departmentHead);
    }
}