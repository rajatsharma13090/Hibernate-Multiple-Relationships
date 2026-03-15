package com.univ.bean;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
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
public class EmployeeM2M {
@Id
int eid;
String ename;
String epost;
String ecity;

@ManyToMany
@JoinTable(name = "emp_lib",joinColumns = {@JoinColumn(name="empid")},
   inverseJoinColumns = {@JoinColumn(name="libid")})
List<LibraryM2M> library;

@ManyToMany
@JoinTable(name = "emp_dep",joinColumns = {@JoinColumn(name="empid")},
inverseJoinColumns = {@JoinColumn(name="depid")})
List<DepartmentM2M> department;


}
