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
public class LibraryM2M {
@Id
 int libid;
 String libname;

@ManyToMany(mappedBy = "library")
List<EmployeeM2M> employee;

@ManyToMany
@JoinTable(name = "lib_dep",joinColumns = {@JoinColumn(name="libid")},
inverseJoinColumns = {@JoinColumn(name="depid")})
List<DepartmentM2M> departments; 
}
