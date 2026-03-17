package com.example;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="comments")
public class Comments {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   
   private int uid;
   private int Bid;
   private String comments;

   public Comments() {}

   public Comments( int uid , int Bid,String comments ) {
       
       this.uid = uid;
       this.Bid = Bid;
       this.comments = comments;
   }

   public String getComments() {
       return comments;}

    public int getUid() {
         return uid;
    }

    public int getBid() {
        return Bid;
    }
   
    public void setComments(String comments) {
       this.comments = comments;
    }

    public void setUid(int uid) {
         this.uid = uid;
    }

    public void setBid(int Bid) {
       this.Bid = Bid;
    }

   
}
