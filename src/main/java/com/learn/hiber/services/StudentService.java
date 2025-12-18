package com.learn.hiber.services;

import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;

import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import com.learn.hiber.entities.Student;
import com.learn.hiber.util.HibernateUtil;

import java.util.List; 

public class StudentService {

	private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
	
	//save student
	
	public void saveStudent(Student student)
	{
		Transaction beginTransaction = null;
		try(Session session = sessionFactory.openSession()) {
			 beginTransaction = session.beginTransaction();
			session.persist(student);
			beginTransaction.commit();
		}catch(Exception e)
		{
			if(beginTransaction != null) beginTransaction.rollback();
			e.printStackTrace();
		}
	}
	
	public Student getStudentById(long studentId) {
		try(Session session = sessionFactory.openSession()) {
			Student student = session.get(Student.class, studentId);
			return student;
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public Student updateStudent(long studentId,Student student)
	{
		Transaction transaction = null;
		Student oldStudent  = null;
		try (Session session = sessionFactory.openSession()){
			transaction = session.beginTransaction();
			oldStudent = session.get(Student.class,studentId);
			if(oldStudent != null) {
				oldStudent.setName(student.getName());
				oldStudent.setCollage(student.getCollage());
				oldStudent.setFatherName(student.getFatherName());
				oldStudent.setPhone(student.getPhone());
			    session.merge(oldStudent);
			}
			transaction.commit();
			return oldStudent;
		}catch(Exception e){
			if(transaction != null) transaction.rollback();
			e.printStackTrace();
			return null;
		}
	}
	
	public void deleteStudent(long studentId) {
		 
		Transaction transaction = null;		
	    try (Session session = sessionFactory.openSession()){
	    	transaction = session.beginTransaction();
	    	Student student = session.get(Student.class, studentId);
	    	
	    	if(student != null)
	    	{
	    		session.remove(student);
	    		transaction.commit();
	    	}else {
	    		transaction.rollback();
	    	}
	    
	    }
	
	}
	
	//HQL[JPA] --> native query
    // database independent
	public List<Student> getAllStudentHQL(){
		
		try(Session session = sessionFactory.openSession()){
			String getHQl = "FROM Student";
			Query<Student> query = session.createQuery(getHQl,Student.class);
			return query.list();
		}
	}
	
	public Student getStudentByName(String studentName) {
		try(Session session = sessionFactory.openSession())
		{
			String getByNameHQL = "FROM Student WHERE name =: studentName";
			Query<Student> query = session.createQuery(getByNameHQL,Student.class);
			query.setParameter("studentName", studentName);
			return query.uniqueResult();
		}
	}
	
	public List<Student> getStudentByCollegeCriteria(String college){
		try(Session session = sessionFactory.openSession())
		{
			HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Student> query = criteriaBuilder.createQuery(Student.class);
			Root<Student> root = query.from(Student.class);
			query.select(root).where(criteriaBuilder.equal(root.get("collage"), college));
			Query<Student> query2 = session.createQuery(query);
			return query2.getResultList();
			
		}
	}
	
	public List<Student> getStudentListByPagination(int pageNo, int pageSize){
		try(Session session = sessionFactory.openSession())
		{
			String pagiQuery = "FROM Student";
			
			Query<Student> query = session.createQuery(pagiQuery,Student.class);
			
			query.setFirstResult((pageNo -1) * pageSize);
			
			query.setMaxResults(pageSize);
			
			return query.list();
		}
	}
}
