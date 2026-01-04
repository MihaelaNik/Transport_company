package org.example.dao;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.example.configuration.SessionFactoryUtil;
import org.example.dto.TransportCompanyDto;
import org.example.entity.Employee;
import org.example.entity.TransportCompany;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class TransportCompanyDao {

    public static void createCompany(TransportCompany company) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(company);
            tx.commit();
        }
    }

    public static TransportCompanyDto getCompany(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new org.example.dto.TransportCompanyDto(t.id, t.name,t.initialCapital,t.foundationDate) " +
                            "FROM TransportCompany t WHERE t.id = :id", TransportCompanyDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static List<TransportCompanyDto> getCompanies() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new org.example.dto.TransportCompanyDto(t.id,t.name,t.initialCapital,t.foundationDate)" +
                    " FROM TransportCompany t", TransportCompanyDto.class).getResultList();
        }
    }

    public static void updateCompany(long id, TransportCompany company) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            TransportCompany company1 = session.find(TransportCompany.class, id);
            if (company1 != null && company.getName() != null) {
                company1.setName(company.getName());
            }
            session.persist(company1);
            transaction.commit();
        }
    }


    public static void addEmployeeToCompany(TransportCompany company, Employee employee) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            // Вземи компанията от сесията
            TransportCompany managedCompany = session.find(TransportCompany.class, company.getId());

            // Добави служителя
            employee.setCompany(managedCompany);
            managedCompany.getEmployees().add(employee);

            // persist само за новия служител
            session.persist(employee);

            tx.commit();
        }
    }


    public static void deleteCompany(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            TransportCompany company = session.find(TransportCompany.class, id);
            session.remove(company);
            transaction.commit();
        }
    }

    public static List<TransportCompanyDto> companiesWithNameLike(String pattern) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.TransportCompanyDto(t.id, t.name,t.initialCapital,t.foundationDate) " +
                                    "FROM TransportCompany t WHERE t.name LIKE :pattern", TransportCompanyDto.class)
                    .setParameter("pattern", "%" + pattern + "%")
                    .getResultList();
        }
    }

    public static List<TransportCompanyDto> companiesWithNameStartingWith(String prefix) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.TransportCompanyDto(t.id, t.name,t.initialCapital,t.foundationDate) " +
                                    "FROM TransportCompany t WHERE t.name LIKE :prefix", TransportCompanyDto.class)
                    .setParameter("prefix", prefix + "%")
                    .getResultList();
        }
    }

    public static long countEmployees(long companyId) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT COUNT(e) FROM Employee e WHERE e.company.id = :companyId", Long.class)
                    .setParameter("companyId", companyId)
                    .getSingleResult();
        }
    }

    public static List<String> getEmployeeNames(long companyId) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT e.name FROM Employee e WHERE e.company.id = :companyId", String.class)
                    .setParameter("companyId", companyId)
                    .getResultList();
        }
    }

    public static List<TransportCompanyDto> findCompaniesByCapitalBetween(double minCapital, double maxCapital) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<TransportCompanyDto> cq = cb.createQuery(TransportCompanyDto.class);
            Root<TransportCompany> root = cq.from(TransportCompany.class);

            // SELECT new TransportCompanyDto(...)
            cq.select(cb.construct(
                    TransportCompanyDto.class,
                    root.get("id"),
                    root.get("name"),
                    root.get("initialCapital"),
                    root.get("foundationDate")
            ));

            // WHERE initialCapital BETWEEN minCapital AND maxCapital
            cq.where(cb.between(root.get("initialCapital"), minCapital, maxCapital));

            Query<TransportCompanyDto> query = session.createQuery(cq);
            return query.getResultList();
        }
    }

    public static List<TransportCompanyDto> findCompaniesFoundedAfter(java.time.LocalDate date) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<TransportCompanyDto> cq = cb.createQuery(TransportCompanyDto.class);
            Root<TransportCompany> root = cq.from(TransportCompany.class);

            // SELECT new TransportCompanyDto(...)
            cq.select(cb.construct(
                    TransportCompanyDto.class,
                    root.get("id"),
                    root.get("name"),
                    root.get("initialCapital"),
                    root.get("foundationDate")
            ));

            // WHERE foundationDate > date
            cq.where(cb.greaterThan(root.get("foundationDate"), date));

            Query<TransportCompanyDto> query = session.createQuery(cq);
            return query.getResultList();
        }
    }

    public static List<TransportCompanyDto> findCompaniesByCapitalAndDate(double minCapital, double maxCapital, java.time.LocalDate date) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<TransportCompanyDto> cq = cb.createQuery(TransportCompanyDto.class);
            Root<TransportCompany> root = cq.from(TransportCompany.class);

            cq.select(cb.construct(
                    TransportCompanyDto.class,
                    root.get("id"),
                    root.get("name"),
                    root.get("initialCapital"),
                    root.get("foundationDate")
            ));

            // WHERE initialCapital BETWEEN ... AND ... AND foundationDate > ...
            Predicate capitalPredicate = cb.between(root.get("initialCapital"), minCapital, maxCapital);
            Predicate datePredicate = cb.greaterThan(root.get("foundationDate"), date);
            cq.where(cb.and(capitalPredicate, datePredicate));

            Query<TransportCompanyDto> query = session.createQuery(cq);
            return query.getResultList();
        }
    }
}
