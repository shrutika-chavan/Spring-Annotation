package com.cjc.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cjc.model.Employee;
import com.cjc.model.Student;

public class Test {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
		
		Student stu1=context.getBean("student",Student.class);
		Employee emp1=context.getBean("employee",Employee.class);
		
		System.out.println(stu1.hashCode());
		System.out.println(emp1.hashCode());
		
	}

}
