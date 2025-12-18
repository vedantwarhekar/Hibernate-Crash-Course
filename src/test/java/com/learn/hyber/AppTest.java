package com.learn.hyber;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

import com.learn.hiber.services.StudentService;
import com.learn.hiber.entities.Student;

import java.util.List;

/**
 * Unit test for simple App.
 */
public class AppTest 
    extends TestCase
{

   StudentService studentService = new StudentService();
   
 
    public void testGetStudentById() {
    	Student student = studentService.getStudentById(1);
    	System.out.println(student.getName());
    	
    }
    
    public void testUpdateStudent() {
    	 long studentId = 1;

         Student updatedData = new Student();
         updatedData.setName("Vedant Warhekar");
         updatedData.setPhone("7057311303");
         updatedData.setFatherName("Gorakahanath Warhekar");
         updatedData.setCollage("DRGITR");
         
         Student updatedStudent = studentService.updateStudent(studentId, updatedData);
         
         System.out.println("Updated Student: " + updatedStudent.getName());
         System.out.println("Updated Student: " + updatedStudent.getFatherName());
         System.out.println("Updated Student: " + updatedStudent.getCollage());
         System.out.println("Updated Student: " + updatedStudent.getPhone());
    }
    
    public void testGetStudentByName() {
        String name = "Vedant Warhekar"; // Replace with existing student name
        Student student = studentService.getStudentByName(name);
        System.out.println("Student by Name: " + (student != null ? student.getName() : "Not Found"));
    }
    
    public void testGetStudentByCollegeCriteria() {
        String college = "DRGITR";
        List<Student> students = studentService.getStudentByCollegeCriteria(college);
        System.out.println("Students from College: " + college);
        for (Student s : students) {
            System.out.println(" - " + s.getName());
        }
    }
    
    public void testGetStudentListByPagination() {
        int pageNo = 1;
        int pageSize = 5;
        List<Student> students = studentService.getStudentListByPagination(pageNo, pageSize);
        System.out.println("Students (Page " + pageNo + ", Size " + pageSize + "):");
        for (Student s : students) {
            System.out.println(" - " + s.getName());
        }
    }
    
    public static Test suite() {
        return new TestSuite(AppTest.class);
    }
}
