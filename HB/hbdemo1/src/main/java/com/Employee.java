package com;
 
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
 
@Getter
@Setter
@ToString
@Entity
@Table(name="myemp")
public class Employee {
	@Id
	private int id;
	private String name;
	private int age;
	private int salary;
	private String desig;
}