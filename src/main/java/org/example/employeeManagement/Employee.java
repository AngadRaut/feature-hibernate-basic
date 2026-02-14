package org.example.employeeManagement;

import jakarta.persistence.*;


@Entity
@Table(name = "employee_info")
public class Employee {

    @Id
    @Column(name = "emp_id")
    private Integer empId;

    @Column(name ="first_name")
   private String fName;

    @Column(name ="last_name")
   private String lName;

    @Column(name = "city")
    private String city;

    @Column(name = "age")
   private int age;

    @Column(name = "salary")
    private double salary;

    @Column(name = "department")
    private String department;

    @Column(name = "designation")
    private String designation;

    /*@Column(name = "Date")
    LocalDate date = new ;*/

    public Employee() {
    }

    public Employee(int empId, String fName, String lName, String city, int age, double salary, String department, String designation){
        this.empId = empId;
        this.fName = fName;
        this.lName = lName;
        this.city = city;
        this.age = age;
        this.salary = salary;
        this.department = department;
        this.designation = designation;
        //this.date = date;

    }



    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }



    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", fName='" + fName + '\'' +
                ", lName='" + lName + '\'' +
                ", city='" + city + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                ", designation='" + designation + '\'' +
                '}';
    }


}
