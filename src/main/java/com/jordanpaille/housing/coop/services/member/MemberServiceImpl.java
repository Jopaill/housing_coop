package com.jordanpaille.housing.coop.services.member;

import com.jordanpaille.housing.coop.dao.member.MemberDao;
import com.jordanpaille.housing.coop.entity.MemberDetails;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@AllArgsConstructor
@Service
public class MemberServiceImpl implements MemberService {

    private final MemberDao memberDao;

    @Override
    @Transactional(readOnly = true)
    public MemberDetails getMemberDetails(Long personId) {
        if (personId == null) {
            throw new IllegalArgumentException("personId is required");
        }

        return memberDao.getMemberDetails(personId)
                .orElseThrow(() -> new NoSuchElementException("Member not found for personId " + personId));
    }
}
