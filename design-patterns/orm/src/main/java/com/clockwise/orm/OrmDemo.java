package com.clockwise.orm;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class OrmDemo {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("orm-demo")) {
            Long id = createEmployee(emf);
            readEmployee(emf, id);
            updateEmployee(emf, id);
            findEmployeesBySalary(emf, 80000);
            deleteEmployee(emf, id);
        }
    }

    private static Long createEmployee(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Employee employee = new Employee("Alice", "alice@example.com", 75000);
            em.persist(employee);
            em.getTransaction().commit();
            System.out.println("Created: " + employee);
            return employee.getId();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally { em.close(); }
    }

    private static void readEmployee(EntityManagerFactory emf, Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            System.out.println("Read: " + em.find(Employee.class, id));
        } finally { em.close(); }
    }

    private static void updateEmployee(EntityManagerFactory emf, Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Employee employee = em.find(Employee.class, id);
            if (employee != null) employee.setSalary(85000);
            // JPA tracks changes to managed entities; an explicit update() is unnecessary.
            em.getTransaction().commit();
            System.out.println("Updated employee " + id);
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally { em.close(); }
    }

    private static void findEmployeesBySalary(EntityManagerFactory emf, double minimumSalary) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Employee> employees = em.createQuery(
                    "SELECT e FROM Employee e WHERE e.salary >= :minimum", Employee.class)
                    .setParameter("minimum", minimumSalary)
                    .getResultList();
            System.out.println("Employees earning at least " + minimumSalary + ":");
            employees.forEach(System.out::println);
        } finally { em.close(); }
    }

    private static void deleteEmployee(EntityManagerFactory emf, Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Employee employee = em.find(Employee.class, id);
            if (employee != null) em.remove(employee);
            em.getTransaction().commit();
            System.out.println("Deleted employee " + id);
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally { em.close(); }
    }
}
