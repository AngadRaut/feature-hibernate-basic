package org.example.employeeManagement;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmployeeMain {
    public static void main(String[] args) {

        System.out.println("Project Started.......");

        try (SessionFactory factory = new Configuration().configure().buildSessionFactory()) {
            Session session = factory.openSession();

            Transaction transaction = session.beginTransaction();


            Employee e1 = new Employee(1111, "Sumit", "Shinde", "Ambad", 21, 108000.0, "Backend", "Developer");
            Employee e2 = new Employee(1112, "Ajit", "Biradar", "Warje", 27, 120000.0, "Backend", "Developer");
            Employee e3 = new Employee(1113, "Kapil", "Zute", "Parbhani", 24, 189000.0, "Backend", "Developer");
            Employee e4 = new Employee(1114, "Aagad", "Raut", "Wasaa", 27, 107000.0, "Backend", "Developer");
            Employee e5 = new Employee(1115, "Sopan", "Kute", "Wassa", 28, 106000.0, "Backend", "Developer");
            Employee e6 = new Employee(1116, "Yogesh", "Katare", "Selu", 27, 167000.0, "Backend", "Developer");
            Employee e7 = new Employee(1117, "Rushi", "Chepte", "Wadi", 22, 145000.0, "Backend", "Developer");
            Employee e8 = new Employee(1118, "Achyut", "Patewar", "Udgir", 25, 124000.0, "Backend", "Developer");
            Employee e9 = new Employee(1119, "Karan", "Gaikwad", "Bori", 21, 1230000.0, "Backend", "Developer");
            Employee e10 = new Employee(1120, "Chandrakant", "Khetri", "Mothewadi", 23, 120000.0, "Backend", "Developer");


            List<Employee> list = new ArrayList<>(Arrays.asList(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10));

            for (Employee e : list) {
                session.persist(e);
            }
            transaction.commit();

            System.out.println("Done");
        }


    }
}
