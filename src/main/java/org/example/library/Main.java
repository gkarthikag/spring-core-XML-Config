package org.example.library;

import org.example.library.Library;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // ✅ Correct usage of getBean
        Library library = context.getBean("library", Library.class);

        System.out.println("Library: " + library.getName());
        System.out.println("Member: " + library.getMember());
        System.out.println("Books:");
        library.getBooks().forEach(System.out::println);

        ((ClassPathXmlApplicationContext) context).close();
    }
}
