package com.jordanpaille.housing.coop.services.adminperson;

public interface AdminPersonService {

    boolean createAdminPerson(long personId, long adminId);

    boolean deleteAdminPerson(long personId, long adminId);
}
