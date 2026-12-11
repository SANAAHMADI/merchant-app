package com.sana.datasource.library;

import com.sana.model.library.Loan;

import java.util.List;
import java.util.Optional;

public interface LoanRepository {

    void save(Loan loan);

    List<Loan> findAll();

    Optional<Loan> findById(Long id);

    List<Loan> findByBookId(Long bookId);

    List<Loan> findByMemberId(Long memberId);

    Optional<Loan> findActiveLoanByBookId(Long bookId);

    boolean update(Loan loan);
}
