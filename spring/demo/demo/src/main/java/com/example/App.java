// package com.example;

// import org.springframework.context.ApplicationContext;
// import org.springframework.context.support.ClassPathXmlApplicationContext;

// public class App {

//     public static void main(String[] args) {

//         ApplicationContext context =
//                 new ClassPathXmlApplicationContext("applicationContext.xml");

//         Customer customer = (Customer) context.getBean("customer1");

//         customer.displayCustomer();
//     }
// }


package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Student student = (Student) context.getBean("student");

        student.study();
    }
}