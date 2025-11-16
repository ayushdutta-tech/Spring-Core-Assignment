package com.example;

import java.util.List;

public class Library {
    private String libraryName;
    private List<Book> books;
    private Member member;

    public void setLibraryName(String libraryName) {
        this.libraryName = libraryName;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public void printDetails(){
        System.out.println("Library : " + libraryName);
        System.out.println("Member : " + member);
        System.out.println("Books : ");
        for(Book b : books){
            System.out.println(b);
        }
    }
}
