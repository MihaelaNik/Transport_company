package dao;

import org.example.dao.TransportCompanyDao;
import org.example.dto.TransportCompanyDto;
import org.example.entity.TransportCompany;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TransportCompanyDaoTest {

    @Test
    void testCreateAndGetCompany() {
        TransportCompany company = new TransportCompany();
        company.setName("SpeedTrans");

        // Създаваме компания
        TransportCompanyDao.createCompany(company);

        // Взимаме companyDto
        TransportCompanyDto dto = TransportCompanyDao.getCompany(company.getId());

        assertNotNull(dto);
        assertEquals("SpeedTrans", dto.getName());
    }

    @Test
    void testUpdateCompany() {
        TransportCompany company = new TransportCompany();
        company.setName("OldName");
        TransportCompanyDao.createCompany(company);

        company.setName("NewName");
        TransportCompanyDao.updateCompany(company.getId(), company);

        TransportCompanyDto updated = TransportCompanyDao.getCompany(company.getId());
        assertEquals("NewName", updated.getName());
    }

    @Test
    void testDeleteCompany() {
        TransportCompany company = new TransportCompany();
        company.setName("ToDelete");
        TransportCompanyDao.createCompany(company);

        long id = company.getId();
        TransportCompanyDao.deleteCompany(id);

        List<TransportCompanyDto> companies = TransportCompanyDao.getCompanies();
        assertTrue(companies.stream().noneMatch(c -> c.getId() == id));
    }
}
