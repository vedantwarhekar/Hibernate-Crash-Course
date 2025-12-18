package com.learn.hiber;


import org.hibernate.SessionFactory;
import com.learn.hiber.util.HibernateUtil;
import com.learn.hiber.entities.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.learn.hiber.services.StudentService;
import com.learn.hiber.entities.Certificate;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        System.out.println("Wa are learning Hibernate!");
        
        Student student = new Student();
        StudentService studentServicer = new StudentService();
        student.setName("vedant arhekar");
        student.setPhone("7057313103");
        student.setCollage("DRGITR");
        student.setFatherName("Gorakhanath warhekar");
        
        Certificate certificate = new Certificate();
        certificate.setTitle("Java Programming");
        certificate.setAbout("Complete Java course certificate");
        certificate.setLink("https://example.com/java-cert");
        certificate.setStudent(student); 

        Certificate certificate1 = new Certificate();
        certificate1.setTitle("Web Development");
        certificate1.setAbout("Full-stack web development certificate");
        certificate1.setLink("https://example.com/web-cert");
        certificate1.setStudent(student);
        
        student.addCertificate(certificate);
        student.addCertificate(certificate1);
        
        
       
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        System.out.println("Session Establish:- "+sessionFactory);
        
        Session session = sessionFactory.openSession();
        
        Transaction transaction = null;
        
        try {
        	transaction = session.beginTransaction();
        	
        	studentServicer.saveStudent(student);
        	
        	transaction.commit();
        	
        	System.out.println("Transaction created successfully!");
        }catch(Exception e)
        {
        	if(transaction != null) {
        		transaction.rollback();
        	}
        	e.printStackTrace();
        }finally {
        	session.close();
        }
        
        
    }
    
}
