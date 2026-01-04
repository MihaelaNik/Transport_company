package org.example.dao;

import org.example.configuration.SessionFactoryUtil;
import org.example.dto.ClientDto;
import org.example.entity.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ClientDao {

    // ======= CREATE =======
    public static void createClient(Client client) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(client);
            tx.commit();
        }
    }

    // ======= READ =======
    public static ClientDto getClient(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.ClientDto(c.id, c.name, c.phone, c.email) " +
                                    "FROM Client c WHERE c.id = :id", ClientDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static List<ClientDto> getClients() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.ClientDto(c.id, c.name, c.phone, c.email) FROM Client c",
                            ClientDto.class)
                    .getResultList();
        }
    }

    // ======= UPDATE =======
    public static void updateClient(long id, Client client) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Client client1 = session.find(Client.class, id);
            if (client1 != null) {
                if (client.getName() != null) client1.setName(client.getName());
                if (client.getPhone() != null) client1.setPhone(client.getPhone());
                if (client.getEmail() != null) client1.setEmail(client.getEmail());
            }
            session.persist(client1);
            tx.commit();
        }
    }

    // ======= DELETE =======
    public static void deleteClient(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Client client = session.find(Client.class, id);
            if (client != null) {
                session.remove(client);
            }
            tx.commit();
        }
    }

    // ======= FILTERS =======
    public static List<ClientDto> findClientsByName(String name) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.ClientDto(c.id, c.name, c.phone, c.email) " +
                                    "FROM Client c WHERE c.name LIKE :name", ClientDto.class)
                    .setParameter("name", "%" + name + "%")
                    .getResultList();
        }
    }

    public static List<ClientDto> findClientsByEmail(String email) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "SELECT new org.example.dto.ClientDto(c.id, c.name, c.phone, c.email) " +
                                    "FROM Client c WHERE c.email LIKE :email", ClientDto.class)
                    .setParameter("email", "%" + email + "%")
                    .getResultList();
        }
    }
}
