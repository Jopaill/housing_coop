package com.jordanpaille.housing.coop.dao.apartment;

import com.jordanpaille.housing.coop.entity.ApartmentDto;

import java.util.List;

public interface ApartmentDao {
    List<ApartmentDto> getEmptyApartments();
}
