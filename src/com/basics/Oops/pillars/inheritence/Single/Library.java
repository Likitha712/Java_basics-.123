package com.basics.Oops.pillars.inheritence.Single;

public class Library {
        int id;
        String name;

        public Library(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

class Book extends Library{
    double price;
    Book(int id , String name ,double price ){
        super(id, name);
        this.price = price;
    }
    void bookDetails(){
        System.out.println(name  + " " + id + " " + price);
    }


    public static void main(String[] args) {
        Book book = new Book (123,"likitha",1234);
        book.bookDetails();
    }
}






