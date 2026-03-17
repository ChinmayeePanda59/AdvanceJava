package com.example;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="buser")
public class BUser {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)

   private String name;
   private int uid;

   public BUser() {}

   public BUser(int uid ,String name) {
       this.uid = uid;
       this.name = name;
   }


   public String getName() {
       return name;
   }

    public int getUid() {
         return uid;
    }

  
   public void setName(String name) {
       this.name = name;
   }

   public void setUid(int uid) {
       this.uid = uid;
   }
}
