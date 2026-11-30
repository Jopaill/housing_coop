package com.jordanpaille.housing.coop.dao.personapartment;

public interface PersonApartmentDao {

    int createPersonApartment(long personId, long apartmentId);

    int deletePersonApartment(long personId, long apartmentId);
}
