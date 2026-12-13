package com.sana.dto.library.loan;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.LocalDate;

public class LoanResponseDto {

    @NotNull
    private final Long id;

    private final Long bookId;

    private final Long memberId;

    private final LocalDate borrowDate;

    @Nullable
    private final LocalDate returnDate;

    public LoanResponseDto(@NotNull Long id, Long bookId, Long memberId,
                           LocalDate borrowDate, @Nullable LocalDate returnDate) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    @NotNull public Long getId() {
        return id;
    }

    public Long getBookId() {
        return bookId;
    }

    public Long getMemberId() {
        return memberId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public @Nullable LocalDate getReturnDate() {
        return returnDate;
    }
}