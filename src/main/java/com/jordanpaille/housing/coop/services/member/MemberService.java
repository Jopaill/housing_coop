package com.jordanpaille.housing.coop.services.member;

import com.jordanpaille.housing.coop.entity.MemberDetails;

public interface MemberService {
    MemberDetails getMemberDetails(Long personId);
}
