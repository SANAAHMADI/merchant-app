package com.sana.datasource.library.memory;

import com.sana.datasource.library.MemberRepository;
import com.sana.model.library.Member;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryMemberRepository implements MemberRepository {

    private final Map<Long, Member> members = new LinkedHashMap<>();

    @Override
    public void save(Member member) {

        if (members.putIfAbsent(member.getId(), member) != null) {
            throw new IllegalArgumentException(
                    "Member ID already exists"
            );
        }
    }

    @Override
    public List<Member> findAll() {
        return new ArrayList<>(members.values());
    }

    @Override
    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(members.get(id));
    }

    @Override
    public boolean update(Member book) {
        if (!members.containsKey(book.getId())) {
            return false;
        }

        members.put(book.getId(), book);
        return true;
    }

    @Override
    public boolean deleteById(Long id) {
        return members.remove(id) != null;
    }
}


