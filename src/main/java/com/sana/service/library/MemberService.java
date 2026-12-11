package com.sana.service.library;

import com.sana.dto.library.member.MemberCreateRequestDto;
import com.sana.dto.library.member.MemberResponseDto;
import com.sana.dto.library.member.MemberUpdateRequestDto;

import java.util.List;

public interface MemberService {

    MemberResponseDto registerMember(MemberCreateRequestDto request);

    List<MemberResponseDto> getAllMembers();

    MemberResponseDto getMemberById(Long id);

    MemberResponseDto updateMember(MemberUpdateRequestDto request);

    void deleteMember(Long id);
}
