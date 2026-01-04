package org.example.dao;

import org.example.configuration.SessionFactoryUtil;
import org.example.dto.EmployeeDto;
import org.example.entity.Employee;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EmployeeDao {

    // ======= CREATE =======
    public static void createEmployee(Employee employee) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(employee);
            tx.commit();
        }
    }

    // ======= READ =======
    public static EmployeeDto getEmployee(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.EmployeeDto(e.id, e.name, e.salary, e.qualification) " +
                                    "FROM Employee e WHERE e.id = :id", EmployeeDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static List<EmployeeDto> getEmployees() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.EmployeeDto(e.id, e.name, e.salary, e.qualification) FROM Employee e",
                            EmployeeDto.class)
                    .getResultList();
        }
    }

    // ======= UPDATE =======
    public static void updateEmployee(long id, Employee employee) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Employee emp = session.find(Employee.class, id);
            if (emp != null) {
                if (employee.getName() != null) emp.setName(employee.getName());
                if (employee.getSalary() != 0) emp.setSalary(employee.getSalary());
                if (employee.getQualification() != null) emp.setQualification(employee.getQualification());
            }
            session.persist(emp);
            tx.commit();
        }
    }

    // ======= DELETE =======
    public static void deleteEmployee(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Employee emp = session.find(Employee.class, id);
            if (emp != null) {
                session.remove(emp);
            }
            tx.commit();
        }
    }

    // ======= FILTERS =======
    public static List<EmployeeDto> findEmployeesByName(String name) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.EmployeeDto(e.id, e.name, e.salary, e.qualification) " +
                                    "FROM Employee e WHERE e.name LIKE :name", EmployeeDto.class)
                    .setParameter("name", "%" + name + "%")
                    .getResultList();
        }
    }

    public static List<EmployeeDto> findEmployeesByQualification(org.example.entity.Qualification qualification) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.EmployeeDto(e.id, e.name, e.salary, e.qualification) " +
                                    "FROM Employee e WHERE e.qualification = :qual", EmployeeDto.class)
                    .setParameter("qual", qualification)
                    .getResultList();
        }
    }
}
