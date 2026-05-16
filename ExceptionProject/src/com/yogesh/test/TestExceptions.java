package com.yogesh.test;
import com.yogesh.exception.BookNotAvailableException;
import com.yogesh.exception.invalidStudentException;
import com.yogesh.exception.IssueLimitExceededException;
import com.yogesh.model.Book;
import com.yogesh.model.Student;
import com.yogesh.sevices.LibraryService;

public class TestExceptions {

    public static void main(String[] args) {
        Book b1 = new Book("Java Programming", false);
        Student student = new Student("00001", "Ameya Joshi", 1);
        LibraryService libraryService = new LibraryService();

        try {
            libraryService.issueBook(student, b1);
        } catch (invalidStudentException e) {
            e.printStackTrace();
        } catch (BookNotAvailableException e) {
            e.printStackTrace();
        } catch (IssueLimitExceededException e) {
            e.printStackTrace();
        }
    }
}