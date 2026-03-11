package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
public static void main(String[] args)
{
Configuration cfg = new Configuration();
cfg.configure();
cfg.addAnnotatedClass(Department.class);

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

// Insert Record
Department d = new Department();
d.setName("CSE");
d.setDescription("Computer Science Department");
d.setDate(new Date());
d.setStatus("Active");

session.save(d);

tx.commit();

System.out.println("Record Inserted with ID : " + d.getId());

// Delete Record
session = sf.openSession();
tx = session.beginTransaction();

Department dep = session.get(Department.class, d.getId());

if(dep != null)
{
session.delete(dep);
System.out.println("Record Deleted Successfully");
}

tx.commit();

session.close();
sf.close();
}
}
