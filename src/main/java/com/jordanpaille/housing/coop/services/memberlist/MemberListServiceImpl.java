package com.jordanpaille.housing.coop.services.memberlist;

import com.jordanpaille.housing.coop.dao.memberlist.MemberListDao;
import com.jordanpaille.housing.coop.entity.CommitteeWithMembersDoc;
import com.jordanpaille.housing.coop.entity.CommitteeWithMembersDto;
import com.jordanpaille.housing.coop.entity.MemberDoc;
import com.jordanpaille.housing.coop.entity.MemberDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Slf4j
@Service
public class MemberListServiceImpl implements MemberListService {

    private final MemberListDao memberListDao;
    private final MemberDtoTransformer memberDtoTransformer;
    private final CommitteeMemberTransformer committeeMemberTransformer;

    @Override
    public List<MemberDoc> getMemberList() {

        List<MemberDto> rawMemberList = memberListDao.getMemberList();

        List<MemberDoc> toReturn = memberDtoTransformer.transformMemberDtoList(rawMemberList);
        log.debug("MemberListServiceImpl getMemberList: rawMemberList={}", rawMemberList);

        return toReturn;
    }

    @Override
    public List<MemberDoc> getMembersWithoutApartment() {
        List<MemberDto> rawMemberList = memberListDao.getMembersWithoutApartment();
        List<MemberDoc> members = memberDtoTransformer.transformMemberDtoListWithoutApartment(rawMemberList);
        log.debug("MemberListServiceImpl getMembersWithoutApartment: rawMemberList={}", rawMemberList);
        return members;
    }

    @Override
    public List<CommitteeWithMembersDoc> getCommitteeWithMembers() {

        List<CommitteeWithMembersDto> rawCommitteeMemberList = memberListDao.getCommitteeWithMembers();
        log.debug("CommitteeWithMembersDoc getCommitteeWithMembers: rawCommitteeMemberList={}", rawCommitteeMemberList);

        List<CommitteeWithMembersDoc> committeeWithMembersDocs = committeeMemberTransformer.transformCommitteeMemberList(rawCommitteeMemberList);
        log.debug("CommitteeWithMembersDoc getCommitteeWithMembers: committeeWithMembersDocs={}", committeeWithMembersDocs);

        return committeeWithMembersDocs;
    }
}
