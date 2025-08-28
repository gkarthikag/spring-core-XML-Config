package org.example.library;
import java.util.List;

public class Library {



        private String name;
        private Member member;
        private List<Book> books;

        public Library() { }

        // Setter injection for all properties
        public void setName(String name) {
            this.name = name;
        }

        public void setMember(Member member) {
            this.member = member;
        }

        public void setBooks(List<Book> books) {
            this.books = books;
        }

        public String getName() { return name; }
        public Member getMember() { return member; }
        public List<Book> getBooks() { return books; }
    }


