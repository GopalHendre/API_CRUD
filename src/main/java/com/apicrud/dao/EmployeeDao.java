package com.apicrud.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.apicrud.entity.Employee;

@Repository
public class EmployeeDao {
	
	@Autowired
	private SessionFactory sf;
	
	public Employee addemp(Employee employee) {
		Session session = null;
		Transaction tr = null; 
		Employee emp=null;	
		try {
			session = sf.openSession();
			tr = session.beginTransaction();
			session.persist(employee);
			tr.commit();
			emp = employee;
		}catch(Exception e){
			if(tr!=null) {
				tr.rollback();
			}
			e.printStackTrace();	
		}finally{
			if(session !=null) {
			   session.close();
			}
		}
		
		return emp;
	}
	
	public List<Employee> getall(){
		Session session = null;
		Transaction tr = null;
		List<Employee> list = null;
		String hqlquery = "FROM Employee";
		
		try{
			session = sf.openSession();
			tr = session.beginTransaction();
			Query query = session.createQuery(hqlquery, Employee.class);
			list = query.getResultList();
			tr.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			session.close();
		}
		return list;
	}
	
	public Employee getbyid(int id) {
		Session session = null;
		Transaction tr = null;
		Employee emp = null;
		
		try {
			session = sf.openSession();
			tr = session.beginTransaction();
			emp = session.get(Employee.class, id);
			tr.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			session.close();
		}
		return emp;
	}
	
	public Employee updateemp(Employee employee) {
		Session session = null;
		Transaction tr = null;
		Employee empl = null;
		
		try {
			session = sf.openSession();
			tr = session.beginTransaction();
			Employee emp = session.get(Employee.class, employee.getId());
			emp.setName(employee.getName());
			emp.setDepartment(employee.getDepartment());
			emp.setSalary(employee.getSalary());
			
			session.merge(emp);
			tr.commit();
			empl = employee;
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			session.close();
		}
		return empl;
	}
	
	public String deleteemp(int id) {
		Session session = null;
		Transaction tr = null;
		String msg = null;
		
		try {
			session = sf.openSession();
			tr = session.beginTransaction();
			Employee emp = session.get(Employee.class, id);
			
			if(tr != null) {
				session.remove(emp);
				tr.commit();
				msg = "RECORD IS DELETED....";
			}else {
				msg = "NOT EXISTS";
			}
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			session.close();
		}
		return msg;
	}
 

}
