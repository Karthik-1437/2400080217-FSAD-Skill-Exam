package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

 public static void main(String[] args) {

  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

 
  Invoice inv = new Invoice();
  inv.setId(1);
  inv.setName("Laptop Purchase");
  inv.setDate("2026-03-12");
  inv.setStatus("Paid");
  inv.setAmount(50000);

  session.save(inv);

  tx.commit();

 
  Query q = session.createQuery("from Invoice");
  List<Invoice> list = q.list();

  for(Invoice i : list) {
   System.out.println(i.getId()+" "+i.getName()+" "+i.getDate()+" "+i.getStatus()+" "+i.getAmount());
  }

  session.close();
  sf.close();
 }
}
