package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class AppBlog {


   public static void main(String[] args) {

       SessionFactory factory =
               new Configuration()
               .configure("hibernate.cfg.xml")
               .addAnnotatedClass(User.class)
               .buildSessionFactory();

       Session session = factory.openSession();

       session.beginTransaction();

       BUser user = new BUser(01,"Chinmayee");
       



       Blog blog = new Blog(01,100,"A day in my life","....");

       Comments comments = new Comments(01,100,"Nice blog!");



       session.save(user);
       session.save(blog);
       session.save(comments);

       session.getTransaction().commit();

       session.close();
       factory.close();

       System.out.println("Data inserted successfully");

   }
}

