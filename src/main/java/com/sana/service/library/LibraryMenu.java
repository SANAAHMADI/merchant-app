
package com.sana.service.library;

import com.sana.dto.library.book.BookCreateRequestDto;
import com.sana.dto.library.book.BookUpdateRequestDto;
import com.sana.dto.library.book.BookResponseDto;
import com.sana.dto.library.loan.LoanResponseDto;
import com.sana.dto.library.member.MemberResponseDto;
import com.sana.dto.library.member.MemberUpdateRequestDto;
import com.sana.dto.library.member.MemberCreateRequestDto;
import com.sana.exception.library.LibraryExceptionHandler.LibraryException;
import com.sana.exception.library.LibraryExceptionHandler;
import com.sana.exception.library.LibraryExceptionHandler.InvalidBookException;


import java.util.List;
import java.util.Scanner;

public class LibraryMenu {

    private final Scanner scanner;

    private final BookService bookService;
    private final MemberService memberService;
    private final LoanService loanService;

    private final LibraryExceptionHandler exceptionHandler;

    public LibraryMenu(BookService bookService, MemberService memberService, LoanService loanService, LibraryExceptionHandler exceptionHandler) {
        this.loanService = loanService;
        this.exceptionHandler = exceptionHandler;
        this.scanner = new Scanner(System.in);
        this.bookService = bookService;
        this.memberService = memberService;
    }

    public void start() {

        boolean running = true;

        while (running) {

            showMainMenu();

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1" -> registerBook();

                case "2" -> showAllBooks();

                case "3" -> findBook();

                case "4" -> updateBook();

                case "5" -> deleteBook();

                case "6" -> registerMember();

                case "7" -> showAllMembers();

                case "8" -> findMember();

                case "9" -> updateMember();

                case "10" -> deleteMember();

                case "11" -> borrowBook();

                case "12" -> returnBook();

                case "13" -> showCurrentlyBorrowedBooks();

                case "14" -> showBookBorrowingHistory();

                case "15" -> showMemberBorrowingHistory();

                case "0" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void showMainMenu() {

        System.out.println("\n========== MAIN MENU ==========");

        System.out.println("--- BOOK MANAGEMENT ---");
        System.out.println("1. Register a Book");
        System.out.println("2. Show All Books");
        System.out.println("3. Find a Book");
        System.out.println("4. Update a Book");
        System.out.println("5. Delete a Book");

        System.out.println("\n--- MEMBER MANAGEMENT ---");
        System.out.println("6. Register a Member");
        System.out.println("7. Show All Members");
        System.out.println("8. Find a Member");
        System.out.println("9. Update a Member");
        System.out.println("10. Delete a Member");

        System.out.println("\n--- LOAN MANAGEMENT ---");
        System.out.println("11. Borrow a Book");
        System.out.println("12. Return a Book");

        System.out.println("\n--- HISTORY ---");
        System.out.println("13. Show Currently Borrowed Books");
        System.out.println("14. Show Book Borrowing History");
        System.out.println("15. Show Member Borrowing History");

        System.out.println("\n0. Exit");

        System.out.println("===============================");
    }

    private String readTitle() {

        while (true) {

            System.out.print("Enter book title: ");
            String title = scanner.nextLine();

            try {
                exceptionHandler.validateRequiredField(title, "Title");
                exceptionHandler.validateLength(title, 150, "Title");

                return title.trim();

            } catch (InvalidBookException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }


    private String readAuthor() {

        while (true) {

            System.out.print("Enter author name: ");
            String author = scanner.nextLine();

            try {
                exceptionHandler.validateRequiredField(author, "Author");
                exceptionHandler.validateLength(author, 100, "Author");

                return author.trim();

            } catch (InvalidBookException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private String readIsbn() {

        while (true) {

            System.out.print("Enter ISBN: ");
            String isbn = scanner.nextLine();

            try {
                exceptionHandler.validateIsbn(isbn);
                bookService.validateIsbnForRegistration(isbn);

                return isbn;

            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private int readPublicationYear() {

        while (true) {

            System.out.print("Enter publication year: ");
            String yearInput = scanner.nextLine();

            try {
                int year = exceptionHandler.validateInteger(
                        yearInput, "Publication year"
                );

                exceptionHandler.validatePublicationYear(year);

                return year;

            } catch (InvalidBookException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void registerBook() {

        System.out.println("\n========== REGISTER BOOK ==========");

        String title = readTitle();
        String author = readAuthor();
        String isbn = readIsbn();
        int publicationYear = readPublicationYear();

        try {
            BookCreateRequestDto request = new BookCreateRequestDto(
                    title,
                    author,
                    isbn,
                    publicationYear
            );

            BookResponseDto response = bookService.registerBook(request);

            System.out.println("\nBook registered successfully!");
            System.out.println(response);

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showAllBooks() {

        System.out.println("\n========== ALL BOOKS ==========");

        List<BookResponseDto> books = bookService.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (BookResponseDto book : books) {
            System.out.println("-------------------------------");
            System.out.println(book);
        }

        System.out.println("-------------------------------");
        System.out.println("Total Books: " + books.size());
    }

    private void findBook() {
        System.out.println("\n========== FIND BOOK ==========");

        try {
            System.out.print("Enter book ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            BookResponseDto book = bookService.getBookById(id);

            System.out.println("\nBook found successfully!");
            System.out.println(book);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private String readIsbnForUpdate() {

        while (true) {

            System.out.print("Enter new ISBN: ");
            String isbn = scanner.nextLine();

            try {
                exceptionHandler.validateIsbn(isbn);
                return isbn;

            } catch (InvalidBookException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void updateBook() {

        System.out.println("\n========== UPDATE BOOK ==========");

        try {
            System.out.print("Enter book ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            BookResponseDto existingBook = bookService.getBookById(id);

            System.out.println("\nCurrent Book Information:");
            System.out.println(existingBook);

            System.out.println("\nEnter new book information:");

            String title = readTitle();
            String author = readAuthor();
            String isbn = readIsbnForUpdate();
            int publicationYear = readPublicationYear();

            BookUpdateRequestDto request = new BookUpdateRequestDto(
                    id,
                    title,
                    author,
                    isbn,
                    publicationYear
            );

            BookResponseDto updatedBook = bookService.updateBook(request);

            System.out.println("\nBook updated successfully!");
            System.out.println(updatedBook);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteBook() {

        System.out.println("\n========== DELETE BOOK ==========");

        try {
            System.out.print("Enter book ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            BookResponseDto book = bookService.getBookById(id);

            System.out.println("\nBook Information:");
            System.out.println(book);

            System.out.print("\nAre you sure you want to delete this book? (Y/N): ");
            String confirmation = scanner.nextLine();

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Book deletion cancelled.");
                return;
            }

            bookService.deleteBook(id);

            System.out.println("\nBook deleted successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private String readMemberName() {

        while (true) {

            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            try {
                exceptionHandler.validateRequiredField(name, "Name");
                exceptionHandler.validateLength(name, 150, "Name");

                return name.trim();

            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private String readMemberFamily() {

        while (true) {

            System.out.print("Enter family : ");
            String family = scanner.nextLine();

            try {
                exceptionHandler.validateRequiredField(family, "Family");
                exceptionHandler.validateLength(family, 100, "Family");

                return family.trim();

            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private int readMemberAge() {

        while (true) {

            System.out.print("Enter age: ");
            String input = scanner.nextLine();

            try {
                int age = Integer.parseInt(input);

                if (age < 18) {
                    throw new LibraryException("Age cannot be less than 18.");
                }

                return age;

            } catch (NumberFormatException e) {
                System.out.println("Error: Age must be a valid number.");
            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void registerMember() {

        System.out.println("\n========== REGISTER MEMBER ==========");

        String name = readMemberName();
        String family = readMemberFamily();
        int age = readMemberAge();

        try {
            MemberCreateRequestDto request = new MemberCreateRequestDto(
                    name,
                    family,
                    age
            );

            com.sana.dto.library.member.MemberResponseDto response = memberService.registerMember(request);

            System.out.println("\nMember registered successfully!");
            System.out.println(response);

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showAllMembers() {

        System.out.println("\n========== ALL MEMBERS ==========");

        List<com.sana.dto.library.member.MemberResponseDto> members = memberService.getAllMembers();

        if (members.isEmpty()) {
            System.out.println("No members found.");
            return;
        }

        for (com.sana.dto.library.member.MemberResponseDto member: members) {
            System.out.println("-------------------------------");
            System.out.println(member);
        }

        System.out.println("-------------------------------");
        System.out.println("Total Members: " + members.size());
    }


    private void findMember() {
        System.out.println("\n========== FIND MEMBER ==========");

        try {
            System.out.print("Enter member ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            com.sana.dto.library.member.MemberResponseDto member = memberService.getMemberById(id);

            System.out.println("\nMember found successfully!");
            System.out.println(member);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateMember() {

        System.out.println("\n========== UPDATE MEMBER ==========");

        try {
            System.out.print("Enter member ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            com.sana.dto.library.member.MemberResponseDto existingmember = memberService.getMemberById(id);

            System.out.println("\nCurrent Member Information:");
            System.out.println(existingmember);

            System.out.println("\nEnter new Member information:");

            String name = readMemberName();
            String family = readMemberFamily();
            int age = readMemberAge();

            MemberUpdateRequestDto request = new MemberUpdateRequestDto(
                    id,
                    name,
                    family,
                    age
            );

            com.sana.dto.library.member.MemberResponseDto updatedMember = memberService.updateMember(request);

            System.out.println("\nMember updated successfully!");
            System.out.println(updatedMember);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteMember() {

        System.out.println("\n========== DELETE MEMBER ==========");

        try {
            System.out.print("Enter member ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            com.sana.dto.library.member.MemberResponseDto member = memberService.getMemberById(id);

            System.out.println("\nMember Information:");
            System.out.println(member);

            System.out.print("\nAre you sure you want to delete this member? (Y/N): ");
            String confirmation = scanner.nextLine();

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Member deletion cancelled.");
                return;
            }

            memberService.deleteMember(id);

            System.out.println("\nMember deleted successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void borrowBook() {

        System.out.println("\n--- BORROW A BOOK ---");

        try {
            System.out.print("Enter Book ID: ");
            Long bookId = Long.parseLong(scanner.nextLine());

            loanService.validateBook(bookId);

            System.out.print("Enter Member ID: ");
            Long memberId = Long.parseLong(scanner.nextLine());

            loanService.validateMember(memberId);

            LoanResponseDto loan = loanService.borrowBook(bookId, memberId);

            System.out.println("\nBook borrowed successfully!");
            System.out.println("Loan ID: " + loan.getId());
            System.out.println("Book ID: " + loan.getBookId());
            System.out.println("Member ID: " + loan.getMemberId());
            System.out.println("Borrow Date: " + loan.getBorrowDate());

        } catch (LibraryException | NumberFormatException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }

    private void returnBook() {

        System.out.println("\n--- RETURN A BOOK ---");

        try {
            System.out.print("Enter Loan ID: ");
            Long loanId = Long.parseLong(scanner.nextLine());

            LoanResponseDto loan = loanService.returnBook(loanId);

            System.out.println("\nBook returned successfully!");
            System.out.println("Loan ID: " + loan.getId());
            System.out.println("Return Date: " + loan.getReturnDate());

        } catch (LibraryException | NumberFormatException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }

    private void showCurrentlyBorrowedBooks() {

        List<LoanResponseDto> loans = loanService.getCurrentlyBorrowedBooks();

        if (loans.isEmpty()) {
            System.out.println("\nNo books are currently borrowed.");
            return;
        }

        System.out.println("\n--- CURRENTLY BORROWED BOOKS ---");

        for (LoanResponseDto loan : loans) {

            BookResponseDto book = bookService.getBookById(loan.getBookId());

            MemberResponseDto member = memberService.getMemberById(loan.getMemberId());

            System.out.println("----------------------------------------");
            System.out.println("Loan ID: " + loan.getId());
            System.out.println("Book ID: " + book.getId());
            System.out.println("Book Title: " + book.getTitle());
            System.out.println("Member ID: " + member.getId());
            System.out.println("Member Name: " + member.getName() + " " + member.getFamily());
            System.out.println("Borrow Date: " + loan.getBorrowDate());
        }

        System.out.println("----------------------------------------");
    }

    private void showBookBorrowingHistory() {

        try {
            System.out.print("\nEnter Book ID: ");
            Long bookId = Long.parseLong(scanner.nextLine());

            List<LoanResponseDto> loans = loanService.getBookBorrowingHistory(bookId);

            if (loans.isEmpty()) {
                System.out.println("\nNo borrowing history found for this book.");
                return;
            }

            BookResponseDto book = bookService.getBookById(bookId);

            System.out.println("\n--- BOOK BORROWING HISTORY ---");
            System.out.println("Book ID: " + book.getId());
            System.out.println("Book Title: " + book.getTitle());

            for (LoanResponseDto loan : loans) {

                MemberResponseDto member = memberService.getMemberById(loan.getMemberId());

                System.out.println("----------------------------------------");
                System.out.println("Loan ID: " + loan.getId());
                System.out.println("Member: " + member.getName() + " " + member.getFamily());
                System.out.println("Borrow Date: " + loan.getBorrowDate());
                System.out.println("Return Date: " +
                        (loan.getReturnDate() == null ? "Not Returned Yet" : loan.getReturnDate()));
            }

            System.out.println("----------------------------------------");

        } catch (NumberFormatException | LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showMemberBorrowingHistory() {

        try {
            System.out.print("\nEnter Member ID: ");
            Long memberId = Long.parseLong(scanner.nextLine());

            List<LoanResponseDto> loans = loanService.getMemberBorrowingHistory(memberId);

            if (loans.isEmpty()) {
                System.out.println("\nNo borrowing history found for this member.");
                return;
            }

            MemberResponseDto member = memberService.getMemberById(memberId);

            System.out.println("\n--- MEMBER BORROWING HISTORY ---");
            System.out.println("Member ID: " + member.getId());
            System.out.println("Member Name: " + member.getName() + " " + member.getFamily());

            for (LoanResponseDto loan : loans) {

                BookResponseDto book = bookService.getBookById(loan.getBookId());

                System.out.println("----------------------------------------");
                System.out.println("Loan ID: " + loan.getId());
                System.out.println("Book ID: " + book.getId());
                System.out.println("Book Title: " + book.getTitle());
                System.out.println("Borrow Date: " + loan.getBorrowDate());
                System.out.println("Return Date: " +
                        (loan.getReturnDate() == null ? "Not Returned Yet" : loan.getReturnDate()));
            }

            System.out.println("----------------------------------------");

        } catch (NumberFormatException | LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
