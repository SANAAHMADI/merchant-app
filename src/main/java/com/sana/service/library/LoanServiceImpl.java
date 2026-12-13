package com.sana.service.library;

import com.sana.datasource.library.BookRepository;
import com.sana.datasource.library.LoanRepository;
import com.sana.datasource.library.MemberRepository;
import com.sana.dto.library.loan.LoanResponseDto;
import com.sana.exception.library.LibraryExceptionHandler.LibraryException;
import com.sana.model.library.Loan;
import com.sana.util.LibraryIdGenerator;

import java.time.LocalDate;
import java.util.List;

public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final LibraryIdGenerator idGenerator;

    public LoanServiceImpl(
            LoanRepository loanRepository,
            BookRepository bookRepository,
            MemberRepository memberRepository,
            LibraryIdGenerator idGenerator) {

        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.idGenerator = idGenerator;
    }

    @Override
    public LoanResponseDto borrowBook(Long bookId, Long memberId) {

        bookRepository.findById(bookId)
                .orElseThrow(() ->
                        new LibraryException("Book not found with ID: " + bookId)
                );

        memberRepository.findById(memberId)
                .orElseThrow(() ->
                        new LibraryException("Member not found with ID: " + memberId)
                );

        if (loanRepository.findActiveLoanByBookId(bookId).isPresent()) {
            throw new LibraryException("Book is already borrowed.");
        }

        // Create new loan
        Loan loan = new Loan(
                idGenerator.nextId(),
                bookId,
                memberId,
                LocalDate.now(),
                null
        );

        loanRepository.save(loan);

        return new LoanResponseDto(
                loan.getId(),
                loan.getBookId(),
                loan.getMemberId(),
                loan.getBorrowDate(),
                loan.getReturnDate()
        );
    }

    @Override
    public LoanResponseDto returnBook(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new LibraryException("Loan not found with ID: " + loanId)
                );

        if (loan.getReturnDate() != null) {
            throw new LibraryException("This loan has already been returned.");
        }

        loan.setReturnDate(LocalDate.now());

        loanRepository.update(loan);

        return new LoanResponseDto(
                loan.getId(),
                loan.getBookId(),
                loan.getMemberId(),
                loan.getBorrowDate(),
                loan.getReturnDate()
        );
    }

    @Override
    public void validateBook(Long bookId) {

        bookRepository.findById(bookId)
                .orElseThrow(() ->
                        new LibraryException("Book not found with ID: " + bookId)
                );
    }

    @Override
    public void validateMember(Long memberId) {

        memberRepository.findById(memberId)
                .orElseThrow(() ->
                        new LibraryException("Member not found with ID: " + memberId )
                );
    }

    @Override
    public List<LoanResponseDto> getCurrentlyBorrowedBooks() {
        return loanRepository.findAll()
                .stream()
                .filter(loan -> loan.getReturnDate() == null)
                .map(loan -> new LoanResponseDto(
                        loan.getId(),
                        loan.getBookId(),
                        loan.getMemberId(),
                        loan.getBorrowDate(),
                        loan.getReturnDate()
                ))
                .toList();
    }

    @Override
    public List<LoanResponseDto> getBookBorrowingHistory(Long bookId) {

        validateBook(bookId);

        return loanRepository.findByBookId(bookId)
                .stream()
                .map(loan -> new LoanResponseDto(
                        loan.getId(),
                        loan.getBookId(),
                        loan.getMemberId(),
                        loan.getBorrowDate(),
                        loan.getReturnDate()
                ))
                .toList();
    }

    @Override
    public List<LoanResponseDto> getMemberBorrowingHistory(Long memberId) {

        validateMember(memberId);

        return loanRepository.findByMemberId(memberId)
                .stream()
                .map(loan -> new LoanResponseDto(
                        loan.getId(),
                        loan.getBookId(),
                        loan.getMemberId(),
                        loan.getBorrowDate(),
                        loan.getReturnDate()
                ))
                .toList();
    }
}