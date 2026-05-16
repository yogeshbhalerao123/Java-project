package com.yogesh.sevices;


import com.yogesh.exception.BookNotAvailableException;
import com.yogesh.exception.invalidStudentException;
import com.yogesh.exception.IssueLimitExceededException;
import com.yogesh.model.Book;
import com.yogesh.model.Student;

public class LibraryService {
    private static final int ISSUELIMIT = 3;

    public void issueBook(Student student, Book book) throws 
    invalidStudentException, 
    BookNotAvailableException, 
    IssueLimitExceededException {

        if(student.getStudentId()==null || 
           student.getStudentId().trim().isEmpty() || 
           student.getStudentId().length()>5) {
            throw new invalidStudentException("Invalid studentId "
            +student.getStudentId()+
            " studentId should not be empty or more than 5 characters");
        }

        if(!book.isAvailable()) {
            throw new BookNotAvailableException("The Book "
            +"'"+book.getTitle()+"' is not available");
        }

        if(student.getBooksAlreadyIssued()>=ISSUELIMIT) {
            throw new IssueLimitExceededException("Issue Limit Exceeded. "
            +"Return a Book before issuing a new one");
        }

        book.setAvailable(false);
        System.out.println("Book '"+book.getTitle()+"' issued successfully to "
        +"student '"+student.getStudentId()+"'");
    }
}