package com.sana.dto.library.loan;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.LocalDate;

public class LoanResponseDto {

    @NotNull
    private final Long id;

    @NotNull
    private final Long bookId;

    @NotNull
    private final Long memberId;

    @NotNull
    private final LocalDate borrowDate;

    @Nullable
    private final LocalDate returnDate;

    public LoanResponseDto(@NotNull Long id,@NotNull Long bookId,@NotNull Long memberId,@NotNull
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

    @NotNull public Long getBookId() {
        return bookId;
    }

    @NotNull public Long getMemberId() {
        return memberId;
    }

    @NotNull public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public @Nullable LocalDate getReturnDate() {
        return returnDate;
    }
}