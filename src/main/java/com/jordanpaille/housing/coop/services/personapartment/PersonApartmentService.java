package com.jordanpaille.housing.coop.services.personapartment;

public interface PersonApartmentService {

    boolean createPersonApartment(long personId, long apartmentId);

    boolean deletePersonApartment(long personId, long apartmentId);
}
