package com.jordanpaille.housing.coop.services.committee;

import com.jordanpaille.housing.coop.dao.committee.CommitteeDao;
import com.jordanpaille.housing.coop.entity.Committee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CommitteeServiceImpl implements CommitteeService {

    private final CommitteeDao committeeDao;

    @Override
    public List<Committee> getAllCommittees() {
        return committeeDao.getAllCommittees();
    }
}
