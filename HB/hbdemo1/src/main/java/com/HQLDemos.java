package com;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HQLDemos {

	public static void main(String[] args) {
		
		Configuration cfg= new Configuration(); cfg.configure("hibernate.cfg.xml");
		SessionFactory factory= cfg.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tx= session.beginTransaction();
		Employee e= new Employee();
		
		System.out.println("====SELECT ALL EMPLOYEES====");
		List allEmp = session.createQuery("from Employee").list();
		Iterator i1 = allEmp.iterator();
		while(i1.hasNext()) {
			System.out.println(i1.next());
		}
		
		System.out.println("\n\n\n");
		System.out.println("====SELECT EMPLOYEEE SALARY > 68000======");
		List highsalary = session.createQuery("from Employee e where e.salary > 68000").list();
		Iterator i2 = highsalary.iterator();
		while(i2.hasNext()) {
			System.out.println(i2.next());
		}
		
		System.out.println("\n\n\n");
		System.out.println("=====ORDER EMPLOYEES BY SALARY======");
		List order = session.createQuery("from Employee e order by e.salary").list();
		Iterator i3 = order.iterator();
		while(i3.hasNext()) {
			System.out.println(i3.next());
		}
		
		System.out.println("\n\n\n");
		System.out.println("=====COUNT EMPLOYEES======");
		List count = session.createQuery("select count(e.id) from Employee e ").list();
		Iterator i4 = count.iterator();
		while(i4.hasNext()) {
			System.out.println(i4.next());
		}
		
		System.out.println("\n\n\n");
		System.out.println("=====FIND MAX SALARY======");
		List maxsalary = session.createQuery("select max(e.salary) from Employee e ").list();
		Iterator i5 = maxsalary.iterator();
		while(i5.hasNext()) {
			System.out.println(i5.next());
		}
		
		System.out.println("\n\n\n");
		System.out.println("=====EMPLOYEES WITH DESIGNATION 'DEVELOPER'======");
		List desigdev = session.createQuery("from Employee e where e.desig = 'Developer'").list();
		Iterator i6 = desigdev.iterator();
		while(i6.hasNext()) {
			System.out.println(i6.next());
		}
		
		
		
		
	}

}
