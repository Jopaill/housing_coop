package com.jordanpaille.housing.coop.services.personapartment;

import com.jordanpaille.housing.coop.dao.personapartment.PersonApartmentDao;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
@Slf4j
public class PersonApartmentServiceImpl implements PersonApartmentService {

    private final PersonApartmentDao personApartmentDao;

    @Override
    @Transactional
    public boolean createPersonApartment(long personId, long apartmentId) {
        return personApartmentDao.createPersonApartment(personId, apartmentId) == 1;
    }

    @Override
    @Transactional
    public boolean deletePersonApartment(long personId, long apartmentId) {
        return personApartmentDao.deletePersonApartment(personId, apartmentId) == 1;
    }
}
