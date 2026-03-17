package org.example;

public class Library {
    private String name;
    public class Book{
        private String title;
        private String author;
        public String bookLabel(){
            return name + ": " + title;
        }
    }
    public String getName(){
        return name;
    }
}
