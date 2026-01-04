package org.example.dao;

import org.example.configuration.SessionFactoryUtil;
import org.example.dto.TransportDto;
import org.example.entity.Transport;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class TransportDao {

    // ======= CREATE =======
    public static void createTransport(Transport transport) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(transport); // cascade записва връзките към други entity-та
            tx.commit();
        }
    }

    // ======= READ =======
    public static TransportDto getTransport(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.TransportDto(" +
                                    "t.id, t.startPoint, t.endPoint, t.departureDate, t.arrivalDate, " +
                                    "t.cargo, t.cargoWeight, t.price, t.paid) " +
                                    "FROM Transport t WHERE t.id = :id", TransportDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static List<TransportDto> getTransports() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.TransportDto(" +
                                    "t.id, t.startPoint, t.endPoint, t.departureDate, t.arrivalDate, " +
                                    "t.cargo, t.cargoWeight, t.price, t.paid) FROM Transport t",
                            TransportDto.class)
                    .getResultList();
        }
    }

    // ======= UPDATE =======
    public static void updateTransport(long id, Transport transport) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Transport t = session.find(Transport.class, id);
            if (t != null) {
                if (transport.getStartPoint() != null) t.setStartPoint(transport.getStartPoint());
                if (transport.getEndPoint() != null) t.setEndPoint(transport.getEndPoint());
                if (transport.getDepartureDate() != null) t.setDepartureDate(transport.getDepartureDate());
                if (transport.getArrivalDate() != null) t.setArrivalDate(transport.getArrivalDate());
                if (transport.getCargo() != null) t.setCargo(transport.getCargo());
                if (transport.getCargoWeight() != 0) t.setCargoWeight(transport.getCargoWeight());
                if (transport.getPrice() != 0) t.setPrice(transport.getPrice());
                t.setPaid(transport.isPaid());

                // връзки
                if (transport.getClient() != null) t.setClient(transport.getClient());
                if (transport.getDriver() != null) t.setDriver(transport.getDriver());
                if (transport.getVehicle() != null) t.setVehicle(transport.getVehicle());
                if (transport.getCompany() != null) t.setCompany(transport.getCompany());
            }
            session.persist(t);
            tx.commit();
        }
    }

    // ======= DELETE =======
    public static void deleteTransport(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Transport t = session.find(Transport.class, id);
            if (t != null) {
                session.remove(t);
            }
            tx.commit();
        }
    }

    // ======= FILTERS =======
    public static List<TransportDto> findTransportsByDestination(String destination) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.TransportDto(" +
                                    "t.id, t.startPoint, t.endPoint, t.departureDate, t.arrivalDate, " +
                                    "t.cargo, t.cargoWeight, t.price, t.paid) " +
                                    "FROM Transport t WHERE t.endPoint LIKE :dest", TransportDto.class)
                    .setParameter("dest", "%" + destination + "%")
                    .getResultList();
        }
    }

    public static List<TransportDto> findTransportsByPaidStatus(boolean paid) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.TransportDto(" +
                                    "t.id, t.startPoint, t.endPoint, t.departureDate, t.arrivalDate, " +
                                    "t.cargo, t.cargoWeight, t.price, t.paid) " +
                                    "FROM Transport t WHERE t.paid = :paid", TransportDto.class)
                    .setParameter("paid", paid)
                    .getResultList();
        }
    }

    public static List<TransportDto> findTransportsByDriver(long driverId) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.TransportDto(" +
                                    "t.id, t.startPoint, t.endPoint, t.departureDate, t.arrivalDate, " +
                                    "t.cargo, t.cargoWeight, t.price, t.paid) " +
                                    "FROM Transport t WHERE t.driver.id = :driverId", TransportDto.class)
                    .setParameter("driverId", driverId)
                    .getResultList();
        }
    }

    public static List<TransportDto> findTransportsByCompany(long companyId) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.TransportDto(" +
                                    "t.id, t.startPoint, t.endPoint, t.departureDate, t.arrivalDate, " +
                                    "t.cargo, t.cargoWeight, t.price, t.paid) " +
                                    "FROM Transport t WHERE t.company.id = :companyId", TransportDto.class)
                    .setParameter("companyId", companyId)
                    .getResultList();
        }
    }

    // ======= REPORTS =======
    public static long countTransports() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT COUNT(t) FROM Transport t", Long.class)
                    .getSingleResult();
        }
    }

    public static double sumTransportPrices() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Double total = session.createQuery("SELECT SUM(t.price) FROM Transport t", Double.class)
                    .getSingleResult();
            return total != null ? total : 0;
        }
    }

    public static double sumTransportPricesByDriver(long driverId) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Double total = session.createQuery(
                            "SELECT SUM(t.price) FROM Transport t WHERE t.driver.id = :driverId", Double.class)
                    .setParameter("driverId", driverId)
                    .getSingleResult();
            return total != null ? total : 0;
        }
    }

    public static List<Object[]> countTransportsByDriver() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT t.driver.name, COUNT(t) FROM Transport t GROUP BY t.driver.name", Object[].class)
                    .getResultList();
        }
    }
}
