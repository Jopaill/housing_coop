package com.jordanpaille.housing.coop.services.person;

import com.jordanpaille.housing.coop.dao.authority.AuthorityDao;
import com.jordanpaille.housing.coop.dao.person.PersonDao;
import com.jordanpaille.housing.coop.dao.user.UserDao;
import com.jordanpaille.housing.coop.entity.CreatePerson;
import com.jordanpaille.housing.coop.entity.ModifyPerson;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@AllArgsConstructor
@Slf4j
@Service
public class PersonServiceImpl implements PersonService {

    private final UserDao userDao;
    private final AuthorityDao authorityDao;
    private final PersonDao personDao;

    @Override
    @Transactional
    public boolean createPerson(CreatePerson createPerson) {

        if (userDao.createUser(createPerson.username()) != 1) {
            log.warn("User {} already exists", createPerson.username());
            throw new IllegalStateException("User " + createPerson.username() + " already exists");
        }

        if (authorityDao.createUsernameAuthority(createPerson.username(), "ROLE_USER") != 1) {
            log.warn("Authority [{}, ROLE_USER] already exists", createPerson.username());
            throw new IllegalStateException("Authority [" + createPerson.username() + ", ROLE_USER] already exists");
        }

        if (personDao.createPerson(createPerson) != 1) {
            log.warn("Person [{}] already exists", createPerson);
            throw new IllegalStateException("Person [" + createPerson + "] already exists");
        }
        return true;
    }

    @Override
    @Transactional
    public boolean deletePerson(String username) {
        return userDao.deleteUser(username) == 1;
    }

    @Override
    @Transactional
    public boolean modifyPerson(ModifyPerson modifyPerson) {
        String previousUsername = modifyPerson.previousUsername();
        String newUsername = modifyPerson.newUsername();

        if (personDao.modifyPerson(modifyPerson) != 1) {
            return false;
        }

        if (newUsername != null && !newUsername.equals(previousUsername)) {
            return userDao.modifyUsername(previousUsername, newUsername) == 1;
        }

        return true;
    }
}
