package com.sana.dto.library.member;

import jakarta.validation.constraints.NotNull;

public class MemberCreateRequestDto {

    @NotNull
    private final String name;

    @NotNull
    private final String family;

    @NotNull
    private final int age;

    public MemberCreateRequestDto(
            String name,
            String family,
            int age) {

        this.name = name;
        this.family = family;
        this.age = age;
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
}