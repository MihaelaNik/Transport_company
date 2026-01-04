package org.example;

import org.example.dao.TransportCompanyDao;
import org.example.dao.TransportDao;
import org.example.entity.*;
import org.example.dto.*;
import org.example.configuration.SessionFactoryUtil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // ======== Създаваме компания ========
        TransportCompany company = new TransportCompany();
        company.setName("Speedy Transport");
        company.setInitialCapital(BigDecimal.valueOf(125677));
        company.setFoundationDate(LocalDate.of(2015, 5, 10));
        TransportCompanyDao.createCompany(company);

        // ======== Създаваме служител ========
        Employee driver = new Employee();
        driver.setName("Ivan Ivanov");
        driver.setSalary(2000);
        driver.setQualification(Qualification.PASSENGER_TRANSPORT); // пример
        driver.setCompany(company);
        TransportCompanyDao.addEmployeeToCompany(company, driver);

        // ======== Създаваме клиент ========
        Client client = new Client();
        client.setName("Petar Petrov");
        client.setPhone("0888123456");
        client.setEmail("petar@example.com");
        // Тук можеш да добавиш DAO за клиент, ако имаш

        // ======== Създаваме превозно средство ========
        Bus bus = new Bus();
        bus.setRegistrationNumber("CA1234AB");
        bus.setCompany(company);
        // Тук можеш да добавиш DAO за vehicle, ако имаш

        // ======== Създаваме транспорт ========
        Transport transport = new Transport();
        transport.setStartPoint("Sofia");
        transport.setEndPoint("Plovdiv");
        transport.setDepartureDate(LocalDate.of(2026, 1, 5));
        transport.setArrivalDate(LocalDate.of(2026, 1, 5));
        transport.setCargo("Passengers");
        transport.setCargoWeight(0); // за пътници
        transport.setPrice(120.0);
        transport.setPaid(true);

        transport.setClient(client);
        transport.setDriver(driver);
        transport.setVehicle(bus);
        transport.setCompany(company);

        TransportDao.createTransport(transport);

        // ======== Вземане на всички компании ========
        List<TransportCompanyDto> companies = TransportCompanyDao.getCompanies();
        System.out.println("=== Всички компании ===");
        companies.forEach(System.out::println);

        // ======== Вземане на всички превози ========
        List<TransportDto> transports = TransportDao.getTransports();
        System.out.println("\n=== Всички превози ===");
        transports.forEach(System.out::println);

        // ======== Справка: общ брой превози ========
        long totalTransports = TransportDao.countTransports();
        System.out.println("\nОбщ брой превози: " + totalTransports);

        // ======== Справка: общ приход ========
        double totalRevenue = TransportDao.sumTransportPrices();
        System.out.println("Общ приход от превози: " + totalRevenue);

        // ======== Справка: брой превози по шофьор ========
        List<Object[]> driverStats = TransportDao.countTransportsByDriver();
        System.out.println("\n=== Брой превози по шофьор ===");
        driverStats.forEach(stat -> {
            String driverName = (String) stat[0];
            long count = (Long) stat[1];
            System.out.println(driverName + ": " + count + " превоза");
        });

        // ======== Затваряме SessionFactory ========
        SessionFactoryUtil.shutdown();
    }
}
