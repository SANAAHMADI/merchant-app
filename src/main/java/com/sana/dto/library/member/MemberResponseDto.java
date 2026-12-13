package com.sana.dto.library.member;

import jakarta.validation.constraints.NotNull;

public class MemberResponseDto {

    @NotNull
    private final Long id;

    @NotNull
    private final String name;

    @NotNull
    private final String family;

    @NotNull
    private final int age;

    public MemberResponseDto(
            Long id,
            String name,
            String family,
            int age) {

        this.id = id;
        this.name = name;
        this.family = family;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getFamily() {
        return family;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Member ID: " + id +
                "\nName: " + name +
                "\nFamily: " + family +
                "\nAge: " + age;
    }
}

