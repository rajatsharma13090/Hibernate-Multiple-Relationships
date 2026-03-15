package com.univ.bean;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class DepartmentM2M {
@Id
int depid;
String depname;
@ManyToMany(mappedBy = "department")
 List<EmployeeM2M> employee;

@ManyToMany(mappedBy = "departments")
 List<LibraryM2M> library;
}
