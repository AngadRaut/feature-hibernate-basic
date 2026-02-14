package org.example.studentManagement;

import org.example.addressManagement.Address;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.io.FileInputStream;
public class StudentMainApp {

    public static void main(String[] args) throws IOException {


        System.out.println("Project Start...");
        try (SessionFactory factory = new Configuration().configure().buildSessionFactory()) {
            Session session = factory.openSession();

            Transaction transaction = session.beginTransaction();

            Address ad = new Address();
            ad.setStreet("Street 1");
            ad.setCity("Ambad");
            ad.setOpen(true);
            ad.setX(1234.234);
            ad.setAddedDate(new Date());



            // Reading file


            FileInputStream fis = new FileInputStream("src/main/java/pic.png");
            byte[] data = new byte[fis.available()];
            fis.read(data);
            ad.setImage(data);

            Student s1 = new Student(101, "Sumit", "Jalna");
            Student s2 = new Student(102, "Avinash", "Beed");
            Student s3 = new Student(103, "Chandu", "Majalgaon");
            Student s4 = new Student(104, "Manish", "Bhopal");
            Student s5 = new Student(105, "Rushi", "Ambad");
            Student s6 = new Student(106, "Aagad", "Osa");
            Student s7 = new Student(107, "Sopan", "Hingoli");
            Student s8 = new Student(108, "Dl", "Umerga");
            Student s9 = new Student(109, "Kapil", "Parbhani");
            Student s10 = new Student(110, "Narsing", "Nanded");


            List<Student> list = new ArrayList<>(Arrays.asList(s1, s2, s3, s4, s5, s6, s7, s8, s9, s10));

            for (Student s : list){
                session.persist(s);
                session.persist(ad);
            }

            transaction.commit();



            session.close();
            System.out.println("Done");
        }

        // Creating org.example.studentManagement.Student


    }
}
