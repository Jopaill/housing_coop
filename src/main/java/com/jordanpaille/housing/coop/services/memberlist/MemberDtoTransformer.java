package com.jordanpaille.housing.coop.services.memberlist;

import com.jordanpaille.housing.coop.entity.MemberDoc;
import com.jordanpaille.housing.coop.entity.MemberDto;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MemberDtoTransformer {
    List<MemberDoc> transformMemberDtoList(List<MemberDto> memberDocList) {
        Map<String, MemberDoc> civicNumberToEntityMap = new LinkedHashMap<>();

        for (MemberDto memberDto : memberDocList) {

            MemberDoc currentMemberDoc = civicNumberToEntityMap.computeIfAbsent(
                    memberDto.civicNumber(),
                    ignored -> createMemberDoc(memberDto)
            );

            currentMemberDoc.addCommitteeIfNotNullAndNotAlreadyPresent(memberDto.committee());
            currentMemberDoc.addResponsibilityIfNotNullAndNotAlreadyPresent(memberDto.responsibility(), memberDto.responsibilityCommittee());
        }

        return new ArrayList<>(civicNumberToEntityMap.values());
    }

    List<MemberDoc> transformMemberDtoListWithoutApartment(List<MemberDto> memberDtoList) {
        List<MemberDoc> members = new ArrayList<>();

        for (MemberDto memberDto : memberDtoList) {
            MemberDoc memberDoc = createMemberDoc(memberDto);
            memberDoc.addCommitteeIfNotNullAndNotAlreadyPresent(memberDto.committee());
            memberDoc.addResponsibilityIfNotNullAndNotAlreadyPresent(
                    memberDto.responsibility(),
                    memberDto.responsibilityCommittee());
            members.add(memberDoc);
        }

        return members;
    }

    private MemberDoc createMemberDoc(MemberDto memberDto) {
        return MemberDoc.builder()
                .personId(memberDto.personId())
                .apartmentId(memberDto.apartmentId())
                .civicNumber(memberDto.civicNumber())
                .firstName(memberDto.firstName())
                .lastName(memberDto.lastName())
                .phone(memberDto.phone())
                .email(memberDto.email())
                .isMember(memberDto.isMember())
                .hasEmail(memberDto.hasEmail())
                .isEmpty(null == memberDto.firstName()) // Empty apartments have no joined person.
                .admin(memberDto.adminName())
                .adminId(memberDto.adminId())
                .committeeResponsibilityMap(new HashMap<>())
                .build();
    }
}
