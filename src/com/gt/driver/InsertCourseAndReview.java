
package com.gt.driver;

import org.hibernate.Session;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.gt.entity.Course;
import com.gt.entity.Review;
import com.gt.entity.Teacher;
import com.gt.entity.TeacherDetails;


public class InsertCourseAndReview {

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



			//start a transaction
			session.beginTransaction();

			// create the objects
			Course tempCourse = new Course("Html");
			Course tempCourse1 = new Course("SpringBoot");
			int x=2;
			Teacher tempTeacher =session.get(Teacher.class, x);

			//add some review
			tempCourse1.addReview(new Review("Nice"));
			tempCourse1.addReview(new Review("  loved it"));
			tempCourse1.addReview(new Review("Amazing"));
			tempCourse1.addReview(new Review(" Valuable"));

			
			tempTeacher.add(tempCourse);
			//save course and leverage the cascade all
			System.out.println("Saving Course");
			System.out.println(tempCourse1);
			System.out.println(tempCourse1.getReviews());
			session.save(tempCourse1);

			//commit transaction
			session.getTransaction().commit();

			System.out.println("Done");

		} finally {


			//add a clean up code
			session.close();

			factory.close();
		}
	}
}


