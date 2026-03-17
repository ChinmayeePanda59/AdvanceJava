package com.example;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

public static void main(String[] args) {

Configuration cfg = new Configuration().configure();

SessionFactory factory = cfg.buildSessionFactory();
Session session = factory.openSession();

Transaction t = session.beginTransaction();

User u = new User();
u.setId(1);
u.setName("Rahul");
u.setEmail("rahul@gmail.com");

Book b = new Book();
b.setId(1);
b.setTitle("Java Programming");
b.setAuthor("James");

Issue i = new Issue();
i.setId(1);
i.setUser(u);
i.setBook(b);
i.setIssue_date(new Date());

session.save(u);
session.save(b);
session.save(i);

t.commit();

session.close();

System.out.println("Data Inserted Successfully");
System.out.println("User: " + u.getName() + ", Email: " + u.getEmail());
System.out.println("Book: " + b.getTitle() + ", Author: " + b.getAuthor());
System.out.println("Issue Date: " + i.getIssue_date());

HQL Query: Fetch All Students
        // -------------------------------

        session = factory.openSession();
        session.beginTransaction();

        Query<Student> query = session.createQuery("FROM Student", Student.class);

        List<Student> students = query.getResultList();

        System.out.println("All Students:");

        for(Student s : students) {
            System.out.println(s.getId() + " " + s.getName() + " " + s.getAge());
        }

        session.getTransaction().commit();


}

}


// package com.example;

// import org.hibernate.Session;
// import org.hibernate.SessionFactory;
// import org.hibernate.cfg.Configuration;

// public class App {


//    public static void main(String[] args) {

//        try (SessionFactory factory = new Configuration()
//                .configure("hibernate.cfg.xml")
//                .addAnnotatedClass(User.class)
//                .addAnnotatedClass(BUser.class)
//                .addAnnotatedClass(Blog.class)
//                .addAnnotatedClass(Comments.class)
//                .buildSessionFactory()) {
//            Session session = factory.openSession();
           
//            session.beginTransaction();
           
//            BUser buser = new BUser(01,"Chinmayee");
           
           
           
           
//            Blog blog = new Blog(01,100,"A day in my life","....");
           
//            Comments comments = new Comments(01,100,"Nice blog!");
           
           
           
//            session.save(buser);
//            session.save(blog);
//            session.save(comments);
           
//            session.getTransaction().commit();
           
//            session.close();
//        }

//        System.out.println("Data inserted successfully");

//    }
// }





