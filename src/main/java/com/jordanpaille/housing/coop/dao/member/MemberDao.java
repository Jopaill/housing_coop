package com.jordanpaille.housing.coop.dao.member;

import com.jordanpaille.housing.coop.entity.MemberDetails;

import java.util.Optional;

public interface MemberDao {

    Optional<MemberDetails> getMemberDetails(Long personId);
}
