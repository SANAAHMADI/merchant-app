package com.sana.service.library;

import com.sana.dto.library.loan.LoanResponseDto;

import java.util.List;

public interface LoanService {

    LoanResponseDto borrowBook(Long bookId, Long memberId);

    LoanResponseDto returnBook(Long loanId);

    void validateBook(Long bookId);

    void validateMember(Long memberId);

    List<LoanResponseDto> getCurrentlyBorrowedBooks();

    List<LoanResponseDto> getBookBorrowingHistory(Long bookId);

    List<LoanResponseDto> getMemberBorrowingHistory(Long memberId);
}