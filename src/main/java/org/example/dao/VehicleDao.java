package org.example.dao;

import org.example.configuration.SessionFactoryUtil;
import org.example.dto.VehicleDto;
import org.example.entity.Vehicle;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class VehicleDao {

    // ======= CREATE =======
    public static void createVehicle(Vehicle vehicle) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(vehicle);
            tx.commit();
        }
    }

    // ======= READ =======
    public static VehicleDto getVehicle(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.VehicleDto(v.id, v.registrationNumber) " +
                                    "FROM Vehicle v WHERE v.id = :id", VehicleDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static List<VehicleDto> getVehicles() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.VehicleDto(v.id, v.registrationNumber) FROM Vehicle v",
                            VehicleDto.class)
                    .getResultList();
        }
    }

    // ======= UPDATE =======
    public static void updateVehicle(long id, Vehicle vehicle) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Vehicle v = session.find(Vehicle.class, id);
            if (v != null) {
                if (vehicle.getRegistrationNumber() != null) v.setRegistrationNumber(vehicle.getRegistrationNumber());
                // ако искаш, можеш да добавиш и специфични полета за наследниците
            }
            session.persist(v);
            tx.commit();
        }
    }

    // ======= DELETE =======
    public static void deleteVehicle(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Vehicle v = session.find(Vehicle.class, id);
            if (v != null) {
                session.remove(v);
            }
            tx.commit();
        }
    }

    // ======= FILTERS =======
    public static List<VehicleDto> findVehiclesByRegistration(String registration) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.VehicleDto(v.id, v.registrationNumber) " +
                                    "FROM Vehicle v WHERE v.registrationNumber LIKE :reg", VehicleDto.class)
                    .setParameter("reg", "%" + registration + "%")
                    .getResultList();
        }
    }

    // ======= FILTER BY TYPE =======
    public static List<VehicleDto> findBuses() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.VehicleDto(v.id, v.registrationNumber) " +
                                    "FROM Vehicle v WHERE TYPE(v) = Bus", VehicleDto.class)
                    .getResultList();
        }
    }

    public static List<VehicleDto> findTrucks() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.VehicleDto(v.id, v.registrationNumber) " +
                                    "FROM Vehicle v WHERE TYPE(v) = Truck", VehicleDto.class)
                    .getResultList();
        }
    }

    public static List<VehicleDto> findTankers() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.VehicleDto(v.id, v.registrationNumber) " +
                                    "FROM Vehicle v WHERE TYPE(v) = Tanker", VehicleDto.class)
                    .getResultList();
        }
    }
}
