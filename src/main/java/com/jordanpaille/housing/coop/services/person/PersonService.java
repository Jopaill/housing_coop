package com.jordanpaille.housing.coop.services.person;

import com.jordanpaille.housing.coop.entity.CreatePerson;

public interface PersonService {
    boolean createPerson(CreatePerson createPerson);

    boolean deletePerson(String username);
}
