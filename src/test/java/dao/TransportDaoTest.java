package dao;

import org.example.dao.TransportCompanyDao;
import org.example.dao.TransportDao;
import org.example.dto.TransportDto;
import org.example.entity.Employee;
import org.example.entity.Qualification;
import org.example.entity.Transport;
import org.example.entity.TransportCompany;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class TransportDaoTest {

    private TransportCompany company;
    private Employee driver;

    @BeforeEach
    void setUp() {
        // Създаваме компания
        company = new TransportCompany();
        company.setName("FastTransport");
        TransportCompanyDao.createCompany(company);

        // Създаваме шофьор
        driver = new Employee();
        driver.setName("Petar Petrov");
        driver.setSalary(2500);
        driver.setQualification(Qualification.FLAMMABLE_CARGO);
        TransportCompanyDao.addEmployeeToCompany(company, driver);
    }

    @Test
    void testCreateAndGetTransport() {
        Transport transport = createTransport("Sofia", "Plovdiv", "Electronics", 1200, 500, false);
        TransportDao.createTransport(transport);

        TransportDto tDto = TransportDao.getTransport(transport.getId());
        assertEquals("Electronics", tDto.getCargo());
        assertFalse(tDto.isPaid());
    }

    @Test
    void testUpdateTransport() {
        Transport t = createTransport("Sofia", "Plovdiv", "Cargo1", 500, 300, false);
        TransportDao.createTransport(t);

        Transport update = new Transport();
        update.setCargo("UpdatedCargo");
        update.setPrice(600);

        TransportDao.updateTransport(t.getId(), update);
        TransportDto updated = TransportDao.getTransport(t.getId());
        assertEquals("UpdatedCargo", updated.getCargo());
        assertEquals(600, updated.getPrice());
    }
    

    @Test
    void testMarkAsPaidAndPaidFilter() {
        Transport t = createTransport("Sofia", "Plovdiv", "Cargo1", 500, 300, false);
        TransportDao.createTransport(t);

        TransportDao.updateTransport(t.getId(), new Transport() {{ setPaid(true); }});
        List<TransportDto> paid = TransportDao.findTransportsByPaidStatus(true);
        assertTrue(paid.stream().anyMatch(tr -> Objects.equals(tr.getId(), t.getId())));
    }

    @Test
    void testReports() {
        Transport t1 = createTransport("Sofia", "Plovdiv", "Cargo1", 500, 300, true);
        Transport t2 = createTransport("Varna", "Burgas", "Cargo2", 200, 150, true);
        TransportDao.createTransport(t1);
        TransportDao.createTransport(t2);

        long count = TransportDao.countTransports();
        assertTrue(count >= 2);

        double sum = TransportDao.sumTransportPrices();
        assertTrue(sum >= 450);

        double driverSum = TransportDao.sumTransportPricesByDriver(driver.getId());
        assertTrue(driverSum >= 450);

        List<Object[]> countByDriver = TransportDao.countTransportsByDriver();
        assertTrue(countByDriver.stream().anyMatch(arr -> arr[0].equals(driver.getName())));
    }

    // --------- Помощен метод за бързо създаване на транспорт ---------
    private Transport createTransport(String start, String end, String cargo, double weight, double price, boolean paid) {
        Transport transport = new Transport();
        transport.setStartPoint(start);
        transport.setEndPoint(end);
        transport.setDepartureDate(LocalDate.now());
        transport.setArrivalDate(LocalDate.now().plusDays(1));
        transport.setCargo(cargo);
        transport.setCargoWeight(weight);
        transport.setPrice(price);
        transport.setPaid(paid);
        transport.setDriver(driver);
        transport.setCompany(company);
        return transport;
    }
}
