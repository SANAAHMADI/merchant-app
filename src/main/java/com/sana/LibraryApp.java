
package com.sana;

import com.sana.datasource.library.BookRepository;
import com.sana.datasource.library.MemberRepository;
import com.sana.datasource.library.LoanRepository;

import com.sana.datasource.library.memory.InMemoryBookRepository;
import com.sana.datasource.library.memory.InMemoryMemberRepository;
import com.sana.datasource.library.memory.InMemoryLoanRepository;

import com.sana.datasource.library.csv.CsvBookRepository;
import com.sana.datasource.library.csv.CsvMemberRepository;
import com.sana.datasource.library.csv.CsvLoanRepository;

import com.sana.exception.library.LibraryExceptionHandler;
import com.sana.model.library.Book;
import com.sana.model.library.Member;
import com.sana.model.library.Loan;

import com.sana.service.library.*;
import com.sana.util.LibraryIdGenerator;

import java.nio.file.Path;
import java.util.Scanner;

public class LibraryApp {

    static void main() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SELECT DATA SOURCE ===");
        System.out.println("1. In-Memory");
        System.out.println("2. CSV");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        BookRepository bookRepository;
        MemberRepository memberRepository;
        LoanRepository loanRepository;

        LibraryIdGenerator bookIdGenerator;
        LibraryIdGenerator memberIdGenerator;
        LibraryIdGenerator loanIdGenerator;

        LibraryExceptionHandler exceptionHandler =
                new LibraryExceptionHandler();

        if (choice == 1) {

            bookRepository = new InMemoryBookRepository();
            memberRepository = new InMemoryMemberRepository();
            loanRepository = new InMemoryLoanRepository();

            bookIdGenerator = new LibraryIdGenerator(1);
            memberIdGenerator = new LibraryIdGenerator(1);
            loanIdGenerator = new LibraryIdGenerator(1);

        } else if (choice == 2) {

            System.out.print("Enter CSV directory path: ");
            String csvPath = scanner.nextLine().trim();

            Path directory;

            try {
                directory = Path.of(csvPath);

                if (!java.nio.file.Files.exists(directory)
                        || !java.nio.file.Files.isDirectory(directory)
                        || !java.nio.file.Files.isWritable(directory)) {

                    System.out.println("Invalid directory path!");
                    return;
                }

            } catch (java.nio.file.InvalidPathException e) {
                System.out.println("Invalid directory path!");
                return;
            }

            bookRepository = new CsvBookRepository(csvPath);
            memberRepository = new CsvMemberRepository(csvPath);
            loanRepository = new CsvLoanRepository(csvPath);

            long nextBookId = bookRepository.findAll().stream()
                    .mapToLong(Book::getId).max().orElse(0L) + 1;

            long nextMemberId = memberRepository.findAll().stream()
                    .mapToLong(Member::getId).max().orElse(0L) + 1;

            long nextLoanId = loanRepository.findAll().stream()
                    .mapToLong(Loan::getId).max().orElse(0L) + 1;

            bookIdGenerator = new LibraryIdGenerator(
                    nextBookId, directory.resolve("book-sequence.txt"));

            memberIdGenerator = new LibraryIdGenerator(
                    nextMemberId, directory.resolve("member-sequence.txt"));

            loanIdGenerator = new LibraryIdGenerator(
                    nextLoanId, directory.resolve("loan-sequence.txt"));

        } else {
            System.out.println("Invalid data source selection.");
            return;
        }

        BookService bookService = new BookServiceImpl(
                bookRepository,
                bookIdGenerator,
                exceptionHandler
        );

        MemberService memberService = new MemberServiceImpl(
                memberRepository,
                memberIdGenerator
        );

        LoanService loanService = new LoanServiceImpl(
                loanRepository,
                bookRepository,
                memberRepository,
                loanIdGenerator
        );

        LibraryMenu libraryMenu = new LibraryMenu(
                bookService,
                memberService,
                loanService,
                exceptionHandler
        );

        libraryMenu.start();
    }
}
