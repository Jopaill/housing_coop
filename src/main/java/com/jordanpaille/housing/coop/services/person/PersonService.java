package com.jordanpaille.housing.coop.services.person;

import com.jordanpaille.housing.coop.entity.CreatePerson;
import com.jordanpaille.housing.coop.entity.ModifyPerson;

public interface PersonService {
    boolean createPerson(CreatePerson createPerson);

    boolean deletePerson(String username);

    boolean modifyPerson(ModifyPerson modifyPerson);
}
