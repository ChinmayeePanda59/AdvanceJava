package com.example;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="blog")
public class Blog {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)

   
   private int Bid;
   private int uid;
   private String title;
   private String content;
   public Blog() {}

   public Blog(int Bid , int uid , String title, String content)
   {
    this.uid = uid;
    this.Bid = Bid;
    this.title = title;
    this.content = content;
   }



   public String getTitle() {
       return title;
   }

    public int getBid() {
         return Bid;
    }

    public int getUid() {
        return uid;
    }

    public String getContent() {
        return content;
    }
     

  
   public void setTitle(String title) {
       this.title = title;
   }

   public void setAge(int Bid) {
       this.Bid = Bid;
   }

    public void setUid(int uid) {
         this.uid = uid;
    }

    public void setContent(String content) {
        this.content = content;
    }
}


