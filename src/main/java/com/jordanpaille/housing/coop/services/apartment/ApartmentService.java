package com.jordanpaille.housing.coop.services.apartment;

import com.jordanpaille.housing.coop.entity.ApartmentDto;

import java.util.List;

public interface ApartmentService {
    List<ApartmentDto> getEmptyApartments();
}
