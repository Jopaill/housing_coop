package com.jordanpaille.housing.coop.dao.person;

import com.jordanpaille.housing.coop.entity.CreatePerson;
import com.jordanpaille.housing.coop.entity.ModifyPerson;
import com.jordanpaille.housing.coop.entity.PersonName;

import java.util.Optional;

public interface PersonDao {

    Optional<PersonName> findMemberNameByUsername(String username);

    int createPerson(CreatePerson createPerson);

    int modifyPerson(ModifyPerson modifyPerson);
}
