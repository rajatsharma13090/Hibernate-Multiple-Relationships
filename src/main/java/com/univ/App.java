package com.univ;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.univ.bean.DepartmentM2M;
import com.univ.bean.EmployeeM2M;
import com.univ.bean.LibraryM2M;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Configuration cfg =new Configuration();
        cfg.configure();
        SessionFactory sf =cfg.buildSessionFactory();
        Session ses=sf.openSession();
        Transaction ts =ses.beginTransaction();
       
        
             EmployeeM2M emp1=new EmployeeM2M();
             emp1.setEid(1);
             emp1.setEname("Rajat");
             emp1.setEpost("Java");
             emp1.setEcity("Mumbai");
             
             LibraryM2M lib1=new LibraryM2M();
             lib1.setLibid(10);
             lib1.setLibname("Avantika");
             
             DepartmentM2M dep=new DepartmentM2M();
             dep.setDepid(101);
             dep.setDepname("C.S");
             
             List<EmployeeM2M> lst1=new ArrayList<EmployeeM2M>();
             List<LibraryM2M> lst2 =new ArrayList<LibraryM2M>();
             List<DepartmentM2M> lst3 =new ArrayList<DepartmentM2M>();
             
             lst1.add(emp1);
             lst2.add(lib1);
             lst3.add(dep);
             
             emp1.setLibrary(lst2);
             emp1.setDepartment(lst3);
             
             lib1.setEmployee(lst1);
             lib1.setDepartments(lst3);
             
             ses.persist(emp1);
             ses.persist(lib1);
             ses.persist(dep);
             
             
             ts.commit();
             ses.close();
             sf.close();
             
           
       
        
    }
}
