package crud;


import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import student.entity.Student;
import studetn.utility.Hiber_Utility;

public class Operation {
	
	SessionFactory factory=Hiber_Utility.getSessionFactory();
	Session session=factory.openSession();
	Transaction transaction=session.beginTransaction();
	
	public void createStd() {
		
	Student s=new Student();
	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter ID :");
	int i=sc.nextInt();
	s.setId(i);
	
	System.out.println("Enter Student Name :");
	String n=sc.next();
	s.setName(n);
	
	System.out.println("Enter Student Email");
	String e=sc.next();
	s.setEmail(e);
	
	System.out.println("Enter Course :");
	String c=sc.next();
	s.setCourse(c);
	
	System.out.println("Enter Student Marks");
	int m=sc.nextInt();
	s.setMarks(m);
	
	
	session.persist(s);
	transaction.commit();
	session.close();
	
	}
	
	
	public void getAllData() {
		
		
		SessionFactory factory=Hiber_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		List<Student> studentList= session.createQuery("select s FROM Student s ", Student.class).getResultList();
		
		studentList.stream().forEach(k->System.out.println(k));
		transaction.commit();
		session.close();
		
		
	}
	
	public void updateData() {
		
		SessionFactory factory=Hiber_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter ID");
		int i=sc.nextInt();
		Student s=session.find(Student.class, i);
		
		System.out.println("Enter Name :");
		String n=sc.next();
		s.setName(n);
		
		System.out.println("Enter Email");
		String m=sc.next();
		s.setEmail(m);
		
		System.out.println("Enter Course");
		String c=sc.next();
		s.setCourse(c);
		
		System.out.println("Enter Marks");
		int r=sc.nextInt();
		s.setMarks(r);
		
		session.persist(s);
		transaction.commit();
		session.close();
	}
	
	public void deleteData() {
		
		Student a=new Student();
		
		SessionFactory factory =Hiber_Utility.getSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter ID :");
		int i=sc.nextInt();
		Student s=session.find(Student.class,i);
		
	    session.remove(s);
	    transaction.commit();
	    session.close();
	}

}
