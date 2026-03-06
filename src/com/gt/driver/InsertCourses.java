package com.gt.driver;

import org.hibernate.Session;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.gt.entity.Course;
import com.gt.entity.Review;
import com.gt.entity.Teacher;
import com.gt.entity.TeacherDetails;



public class InsertCourses {

	public static void main(String[] args) {


		// create session factory
		SessionFactory factory = new Configuration()
				                 .configure("hibernate.cfg.xml")
				                 .addAnnotatedClass(Teacher.class)
				                 .addAnnotatedClass(TeacherDetails.class)
				                 .addAnnotatedClass(Course.class)
				                 .addAnnotatedClass(Review.class)
				                 .buildSessionFactory();

		// create session
		Session session = factory.getCurrentSession();

		try {


			
			// start transaction
			session.beginTransaction();

			//get the Teacher
			int theId = 2;
			Teacher tempTeacher =session.get(Teacher.class,theId);
			
			//create some course
			Course course1 = new Course("ReactJS");
			Course course2 = new Course("JavaFSD");
				 //add - Convenience
			//add course to Teacher (tempTeacher)
			tempTeacher.add(course1);
			tempTeacher.add(course2);
			
			//save the course
			session.save(course1);
			session.save(course2);
			
			session.getTransaction().commit();
			
			System.out.println("Completed Successfully");
			
		} finally {

			//add a clean up code
			session.close();
			
			factory.close();
		}
	}
}
