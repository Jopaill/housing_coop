package com.jordanpaille.housing.coop.dao.adminperson;

public interface AdminPersonDao {

    int createAdminPerson(long personId, long adminId);

    int deleteAdminPerson(long personId, long adminId);
}
