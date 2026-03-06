
package com.gt.driver;

import java.util.List;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.gt.entity.Course;
import com.gt.entity.Review;
import com.gt.entity.Teacher;
import com.gt.entity.TeacherDetails;




public class RetrieveTeacherAndCourse {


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
			int theId = 4;
			Teacher tempTeacher =session.get(Teacher.class,theId);
			System.out.println("Teacher :" + tempTeacher);
			
			//get courses of Teacher (tempTeacher)
			System.out.println("Courses "+tempTeacher.getCourses());
			
			//--------------
			
			//----------------
			session.getTransaction().commit();

			System.out.println("Completed Successfully");



		} finally {

			//add a clean up code
			session.close();

			factory.close();
		}
	}
}


