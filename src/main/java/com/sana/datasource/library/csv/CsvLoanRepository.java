
package com.sana.datasource.library.csv;

import com.sana.datasource.library.LoanRepository;
import com.sana.model.library.Loan;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

public class CsvLoanRepository implements LoanRepository {

    private final File file;

    public CsvLoanRepository(String directoryPath) {
        File directory = new File(directoryPath);

        if (!directory.exists() && !directory.mkdirs()) {
            throw new IllegalStateException(
                    "Could not create directory: " + directory.getAbsolutePath()
            );
        }

        this.file = new File(directory, "loans.csv");

        initializeFile();
    }

    private void initializeFile() {
        if (!file.exists()) {
            try {
                CsvFileHandler.write(
                        new FileWriter(file),
                        java.util.Collections.singletonList(
                                new String[]{
                                        "id", "bookId", "memberId",
                                        "borrowDate", "returnDate"
                                }
                        )
                );
            } catch (Exception e) {
                throw new RuntimeException(
                        "Could not initialize loans.csv", e
                );
            }
        }
    }

    @Override
    public void save(Loan loan) {
        List<Loan> loans = findAll();
        loans.add(loan);
        writeAll(loans);
    }

    @Override
    public List<Loan> findAll() {
        List<Loan> loans = new ArrayList<>();

        try {
            List<String[]> rows = CsvFileHandler.read(
                    new FileReader(file)
            );

            for (int i = 1; i < rows.size(); i++) {
                String[] data = rows.get(i);

                Loan loan = new Loan(
                        Long.parseLong(data[0]),
                        Long.parseLong(data[1]),
                        Long.parseLong(data[2]),
                        LocalDate.parse(data[3]),
                        data[4].isBlank()
                                ? null
                                : LocalDate.parse(data[4])
                );

                loans.add(loan);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Could not read loans.csv", e
            );
        }

        return loans;
    }

    @Override
    public Optional<Loan> findById(Long id) {
        return findAll().stream()
                .filter(loan -> loan.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Loan> findByBookId(Long bookId) {
        return findAll().stream()
                .filter(loan -> loan.getBookId().equals(bookId))
                .toList();
    }

    @Override
    public List<Loan> findByMemberId(Long memberId) {
        return findAll().stream()
                .filter(loan -> loan.getMemberId().equals(memberId))
                .toList();
    }

    @Override
    public Optional<Loan> findActiveLoanByBookId(Long bookId) {
        return findAll().stream()
                .filter(loan -> loan.getBookId().equals(bookId))
                .filter(loan -> loan.getReturnDate() == null)
                .findFirst();
    }

    @Override
    public boolean update(Loan loan) {
        List<Loan> loans = findAll();

        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getId().equals(loan.getId())) {
                loans.set(i, loan);
                writeAll(loans);
                return true;
            }
        }

        return false;
    }

    private void writeAll(List<Loan> loans) {
        List<String[]> rows = new ArrayList<>();

        rows.add(new String[]{
                "id", "bookId", "memberId",
                "borrowDate", "returnDate"
        });

        for (Loan loan : loans) {
            rows.add(new String[]{
                    String.valueOf(loan.getId()),
                    String.valueOf(loan.getBookId()),
                    String.valueOf(loan.getMemberId()),
                    loan.getBorrowDate().toString(),
                    loan.getReturnDate() == null
                            ? ""
                            : loan.getReturnDate().toString()
            });
        }

        try {
            CsvFileHandler.write(
                    new FileWriter(file),
                    rows
            );
        } catch (Exception e) {
            throw new RuntimeException(
                    "Could not write loans.csv", e
            );
        }
    }
}
