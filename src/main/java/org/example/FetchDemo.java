package org.example;

import org.example.studentManagement.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FetchDemo {
    public static void main(String[] args) {

        System.out.println("Project Started.....!");

        try (SessionFactory factory = new Configuration().configure().buildSessionFactory()) {

            Session session = factory.openSession();

            Student student = session.load(Student.class, 120);

            System.out.println(student);

            Student student1 =session.get(Student.class, 120);
            System.out.println(student1);

            session.close();
        }
    }
}