package com.sana.datasource.library;

import com.sana.model.library.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {

    void save(Member member);

    List<Member> findAll();

    Optional<Member> findById(Long id);

    boolean update(Member member);

    boolean deleteById(Long id);
}
