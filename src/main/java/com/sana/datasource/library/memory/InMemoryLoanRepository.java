package com.sana.datasource.library.memory;

import com.sana.datasource.library.LoanRepository;
import com.sana.model.library.Loan;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryLoanRepository implements LoanRepository {

    private final Map<Long, Loan> loans = new LinkedHashMap<>();

    @Override
    public void save(Loan loan) {
        if (loans.putIfAbsent(loan.getId(), loan) != null) {
            throw new IllegalArgumentException("Loan ID already exists.");
        }
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(loans.values());
    }

    @Override
    public Optional<Loan> findById(Long id) {
        return Optional.ofNullable(loans.get(id));
    }

    @Override
    public List<Loan> findByBookId(Long bookId) {
        return loans.values()
                .stream()
                .filter(loan -> loan.getBookId().equals(bookId))
                .toList();
    }

    @Override
    public List<Loan> findByMemberId(Long memberId) {
        return loans.values()
                .stream()
                .filter(loan -> loan.getMemberId().equals(memberId))
                .toList();
    }

    @Override
    public Optional<Loan> findActiveLoanByBookId(Long bookId) {
        return loans.values()
                .stream()
                .filter(loan -> loan.getBookId().equals(bookId))
                .filter(loan -> loan.getReturnDate() == null)
                .findFirst();
    }

    @Override
    public boolean update(Loan loan) {
        if (!loans.containsKey(loan.getId())) {
            return false;
        }

        loans.put(loan.getId(), loan);
        return true;
    }
}