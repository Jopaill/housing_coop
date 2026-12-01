package com.jordanpaille.housing.coop.services.apartment;

import com.jordanpaille.housing.coop.dao.apartment.ApartmentDao;
import com.jordanpaille.housing.coop.entity.ApartmentDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class ApartmentServiceImpl implements ApartmentService {

    private final ApartmentDao apartmentDao;

    @Override
    public List<ApartmentDto> getEmptyApartments() {
        return apartmentDao.getEmptyApartments();
    }
}
