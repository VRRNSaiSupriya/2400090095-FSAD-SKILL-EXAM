package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{

public static void main(String[] args)
{

Configuration cfg=new Configuration();
cfg.configure();

SessionFactory sf=cfg.buildSessionFactory();
Session session=sf.openSession();

Transaction tx=session.beginTransaction();

Booking b1=new Booking("Sruthi","2026-03-10","Confirmed");
Booking b2=new Booking("Ram","2026-03-11","Pending");
Booking b3=new Booking("Ravi","2026-03-12","Cancelled");

session.save(b1);
session.save(b2);
session.save(b3);

tx.commit();

System.out.println("Records Inserted");

Session session2=sf.openSession();

Query<Booking> query=session2.createQuery("from Booking",Booking.class);

List<Booking> list=query.list();

System.out.println("All Booking Records");

for(Booking b:list)
{
System.out.println(b.getId()+" "+b.getName()+" "+b.getDate()+" "+b.getStatus());
}

session2.close();
sf.close();

}

}