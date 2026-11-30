package com.jordanpaille.housing.coop.services.responsibility;

import com.jordanpaille.housing.coop.dao.responsibility.ResponsibilityDao;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class ResponsibilityServiceImpl implements ResponsibilityService {

    private final ResponsibilityDao responsibilityDao;

    @Override
    @Transactional
    public boolean createResponsibility(String responsibilityName, String committeeName) {
        return responsibilityDao.createResponsibility(responsibilityName, committeeName) == 1;
    }
}
