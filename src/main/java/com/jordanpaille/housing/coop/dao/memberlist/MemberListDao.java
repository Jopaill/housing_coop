package com.jordanpaille.housing.coop.dao.memberlist;

import com.jordanpaille.housing.coop.entity.CommitteeWithMembersDto;
import com.jordanpaille.housing.coop.entity.Contact;
import com.jordanpaille.housing.coop.entity.MemberDto;

import java.util.List;

public interface MemberListDao {

    List<MemberDto> getMemberList();

    List<MemberDto> getMembersWithoutApartment();

    List<CommitteeWithMembersDto> getCommitteeWithMembers();

    List<Contact> getContacts();
}
