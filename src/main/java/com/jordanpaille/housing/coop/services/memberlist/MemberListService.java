package com.jordanpaille.housing.coop.services.memberlist;

import com.jordanpaille.housing.coop.entity.CommitteeWithMembersDoc;
import com.jordanpaille.housing.coop.entity.MemberDoc;

import java.util.List;

public interface MemberListService {

    List<MemberDoc> getMemberList();

    List<MemberDoc> getMembersWithoutApartment();

    List<CommitteeWithMembersDoc> getCommitteeWithMembers();
}
