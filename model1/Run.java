package model1;

import java.util.Calendar;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import model.Booking;
import model.HibernateConnection;

public class Run {
	public static void main(String[] args) {

		SessionFactory sessionFactory = HibernateConnection.doHibernateConnection();
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();

		try {

			// ---------------- Customer ----------------
			Customer c1 = new Customer("Apple", "081", "a@mail");
			Customer c2 = new Customer("Banana", "082", "b@mail");
			Customer c3 = new Customer("Cherry", "083", "c@mail");
			Customer c4 = new Customer("Mango", "084", "d@mail");
			Customer c5 = new Customer("Orange", "085", "e@mail");

			session.save(c1);
			session.save(c2);
			session.save(c3);
			session.save(c4);
			session.save(c5);

			// ---------------- Employee ----------------
			Employee e1 = new Employee("John", "091", "Instructor", 15000);
			Employee e2 = new Employee("Mike", "092", "Instructor", 16000);
			Employee e3 = new Employee("David", "093", "Instructor", 17000);
			Employee e4 = new Employee("Chris", "094", "Instructor", 15500);
			Employee e5 = new Employee("Alex", "095", "Instructor", 16500);

			session.save(e1);
			session.save(e2);
			session.save(e3);
			session.save(e4);
			session.save(e5);

			// ---------------- BoardGame (10 ตัว) ----------------
			BoardGame g1 = new BoardGame(0, "Catan", "Strategy", 3, 4, "Medium", 120, 5);
			BoardGame g2 = new BoardGame(0, "UNO", "Party", 2, 10, "Easy", 50, 10);
			BoardGame g3 = new BoardGame(0, "Monopoly", "Family", 2, 6, "Easy", 80, 4);
			BoardGame g4 = new BoardGame(0, "Exploding Kittens", "Card", 2, 5, "Easy", 60, 7);
			BoardGame g5 = new BoardGame(0, "Ticket to Ride", "Strategy", 2, 5, "Medium", 100, 3);

			BoardGame g6 = new BoardGame(0, "Carcassonne", "Tile", 2, 5, "Easy", 90, 6);
			BoardGame g7 = new BoardGame(0, "Pandemic", "Co-op", 2, 4, "Medium", 110, 4);
			BoardGame g8 = new BoardGame(0, "Dixit", "Story", 3, 6, "Easy", 95, 5);
			BoardGame g9 = new BoardGame(0, "7 Wonders", "Strategy", 3, 7, "Medium", 130, 3);
			BoardGame g10 = new BoardGame(0, "Splendor", "Strategy", 2, 4, "Easy", 85, 6);

			session.save(g1);
			session.save(g2);
			session.save(g3);
			session.save(g4);
			session.save(g5);
			session.save(g6);
			session.save(g7);
			session.save(g8);
			session.save(g9);
			session.save(g10);

			// ---------------- GameTable ----------------
			GameTable t1 = new GameTable("T1", 4, "A", "Available");
			GameTable t2 = new GameTable("T2", 4, "A", "Available");
			GameTable t3 = new GameTable("T3", 6, "B", "Available");
			GameTable t4 = new GameTable("T4", 6, "B", "Available");
			GameTable t5 = new GameTable("T5", 8, "VIP", "Available");

			session.save(t1);
			session.save(t2);
			session.save(t3);
			session.save(t4);
			session.save(t5);

			// ---------------- PlaySession (20 แถว = ตารางหลัก) ----------------

			Calendar date = Calendar.getInstance();

			Booking b1 = new Booking(date, date, 2, "BOOKED");
			b1.setCustomer(c1);
			b1.setGameTable(t1);
			session.save(b1);

			PlaySession ps1 = new PlaySession(date, date, 2, 2, "DONE");
			ps1.setBooking(b1);
			ps1.setBoardGame(g1);
			ps1.setGameTable(t1);
			ps1.setEmployee(e1);
			session.save(ps1);

			Booking b2 = new Booking(date, date, 3, "BOOKED");
			b2.setCustomer(c2);
			b2.setGameTable(t2);
			session.save(b2);

			PlaySession ps2 = new PlaySession(date, date, 2, 3, "DONE");
			ps2.setBooking(b2);
			ps2.setBoardGame(g2);
			ps2.setGameTable(t2);
			ps2.setEmployee(e2);
			session.save(ps2);

			Booking b3 = new Booking(date, date, 4, "BOOKED");
			b3.setCustomer(c3);
			b3.setGameTable(t3);

			session.save(b3);
			PlaySession ps3 = new PlaySession(date, date, 2, 4, "DONE");
			ps3.setBooking(b3);
			ps3.setBoardGame(g3);
			ps3.setGameTable(t3);
			ps3.setEmployee(e3);
			session.save(ps3);

			Booking b4 = new Booking(date, date, 2, "BOOKED");
			b4.setCustomer(c4);
			b4.setGameTable(t4);
			session.save(b4);

			PlaySession ps4 = new PlaySession(date, date, 2, 2, "DONE");
			ps4.setBooking(b4);
			ps4.setBoardGame(g4);
			ps4.setGameTable(t4);
			ps4.setEmployee(e4);

			session.save(ps4);

			Booking b5 = new Booking(date, date, 3, "BOOKED");
			b5.setCustomer(c5);
			b5.setGameTable(t5);
			session.save(b5);

			PlaySession ps5 = new PlaySession(date, date, 2, 3, "DONE");
			ps5.setBooking(b5);
			ps5.setBoardGame(g5);
			ps5.setGameTable(t5);
			ps5.setEmployee(e5);
			session.save(ps5);

			Booking b6 = new Booking(date, date, 2, "BOOKED");
			b6.setCustomer(c1);
			b6.setGameTable(t2);
			session.save(b6);

			PlaySession ps6 = new PlaySession(date, date, 2, 2, "DONE");
			ps6.setBooking(b6);
			ps6.setBoardGame(g6);
			ps6.setGameTable(t2);
			ps6.setEmployee(e1);
			session.save(ps6);

			Booking b7 = new Booking(date, date, 3, "BOOKED");
			b7.setCustomer(c2);
			b7.setGameTable(t3);
			session.save(b7);

			PlaySession ps7 = new PlaySession(date, date, 2, 3, "DONE");
			ps7.setBooking(b7);
			ps7.setBoardGame(g7);
			ps7.setGameTable(t3);
			ps7.setEmployee(e2);
			session.save(ps7);

			Booking b8 = new Booking(date, date, 4, "BOOKED");
			b8.setCustomer(c3);
			b8.setGameTable(t4);
			session.save(b8);

			PlaySession ps8 = new PlaySession(date, date, 2, 4, "DONE");
			ps8.setBooking(b8);
			ps8.setBoardGame(g8);
			ps8.setGameTable(t4);
			ps8.setEmployee(e3);
			session.save(ps8);

			Booking b9 = new Booking(date, date, 2, "BOOKED");
			b9.setCustomer(c4);
			b9.setGameTable(t5);
			session.save(b9);

			PlaySession ps9 = new PlaySession(date, date, 2, 2, "DONE");
			ps9.setBooking(b9);
			ps9.setBoardGame(g9);
			ps9.setGameTable(t5);
			ps9.setEmployee(e4);
			session.save(ps9);

			Booking b10 = new Booking(date, date, 3, "BOOKED");
			b10.setCustomer(c5);
			b10.setGameTable(t1);
			session.save(b10);
			PlaySession ps10 = new PlaySession(date, date, 2, 3, "DONE");
			ps10.setBooking(b10);
			ps10.setBoardGame(g10);
			ps10.setGameTable(t1);
			ps10.setEmployee(e5);
			session.save(ps10);

			// ทำต่อจน ps20 (pattern เดิม)
			Booking b11 = new Booking(date, date, 2, "BOOKED");
			b11.setCustomer(c1);
			b11.setGameTable(t3);
			session.save(b11);

			PlaySession ps11 = new PlaySession(date, date, 2, 2, "DONE");
			ps11.setBooking(b11);
			ps11.setBoardGame(g1);
			ps11.setGameTable(t3);
			ps11.setEmployee(e1);
			session.save(ps11);

			Booking b12 = new Booking(date, date, 3, "BOOKED");
			b12.setCustomer(c2);
			b12.setGameTable(t4);
			session.save(b12);

			PlaySession ps12 = new PlaySession(date, date, 2, 3, "DONE");
			ps12.setBooking(b12);
			ps12.setBoardGame(g2);
			ps12.setGameTable(t4);
			ps12.setEmployee(e2);
			session.save(ps12);

			Booking b13 = new Booking(date, date, 4, "BOOKED");
			b13.setCustomer(c3);
			b13.setGameTable(t5);
			session.save(b13);

			PlaySession ps13 = new PlaySession(date, date, 2, 4, "DONE");
			ps13.setBooking(b13);
			ps13.setBoardGame(g3);
			ps13.setGameTable(t5);
			ps13.setEmployee(e3);
			session.save(ps13);

			Booking b14 = new Booking(date, date, 2, "BOOKED");
			b14.setCustomer(c4);
			b14.setGameTable(t1);
			session.save(b14);
			PlaySession ps14 = new PlaySession(date, date, 2, 2, "DONE");
			ps14.setBooking(b14);
			ps14.setBoardGame(g4);
			ps14.setGameTable(t1);
			ps14.setEmployee(e4);
			session.save(ps14);

			Booking b15 = new Booking(date, date, 3, "BOOKED");
			b15.setCustomer(c5);
			b15.setGameTable(t2);
			session.save(b15);
			PlaySession ps15 = new PlaySession(date, date, 2, 3, "DONE");
			ps15.setBooking(b15);
			ps15.setBoardGame(g5);
			ps15.setGameTable(t2);
			ps15.setEmployee(e5);
			session.save(ps15);

			Booking b16 = new Booking(date, date, 2, "BOOKED");
			b16.setCustomer(c1);
			b16.setGameTable(t4);
			session.save(b16);

			PlaySession ps16 = new PlaySession(date, date, 2, 2, "DONE");
			ps16.setBooking(b16);
			ps16.setBoardGame(g6);
			ps16.setGameTable(t4);
			ps16.setEmployee(e1);
			session.save(ps16);

			Booking b17 = new Booking(date, date, 3, "BOOKED");
			b17.setCustomer(c2);
			b17.setGameTable(t5);
			session.save(b17);

			PlaySession ps17 = new PlaySession(date, date, 2, 3, "DONE");
			ps17.setBooking(b17);
			ps17.setBoardGame(g7);
			ps17.setGameTable(t5);
			ps17.setEmployee(e2);
			session.save(ps17);

			Booking b18 = new Booking(date, date, 4, "BOOKED");
			b18.setCustomer(c3);
			b18.setGameTable(t1);
			session.save(b18);

			PlaySession ps18 = new PlaySession(date, date, 2, 4, "DONE");
			ps18.setBooking(b18);
			ps18.setBoardGame(g8);
			ps18.setGameTable(t1);
			ps18.setEmployee(e3);
			session.save(ps18);

			Booking b19 = new Booking(date, date, 2, "BOOKED");
			b19.setCustomer(c4);
			b19.setGameTable(t2);
			session.save(b19);

			PlaySession ps19 = new PlaySession(date, date, 2, 2, "DONE");
			ps19.setBooking(b19);
			ps19.setBoardGame(g9);
			ps19.setGameTable(t2);
			ps19.setEmployee(e4);
			session.save(ps19);

			Booking b20 = new Booking(date, date, 3, "BOOKED");
			b20.setCustomer(c5);
			b20.setGameTable(t3);
			session.save(b20);

			PlaySession ps20 = new PlaySession(date, date, 2, 3, "DONE");
			ps20.setBooking(b20);
			ps20.setBoardGame(g10);
			ps20.setGameTable(t3);
			ps20.setEmployee(e5);
			session.save(ps20);

			// ---------------- Payment ----------------
			Payment p1 = new Payment(240, date, "Cash", "PAID");
			p1.setPlaySession(ps1);
			ps1.setPayment(p1);
			session.save(p1);
			
			
			Payment p2 = new Payment(150, date, "PromptPay", "PAID");
			p2.setPlaySession(ps2);
			ps2.setPayment(p2);
			session.save(p2);
			
			
			Payment p3 = new Payment(200, date, "Cash", "PAID");
			p3.setPlaySession(ps3);
			ps3.setPayment(p3);
			session.save(p3);
			
			
			Payment p4 = new Payment(120, date, "PromptPay", "PAID");
			p4.setPlaySession(ps4);
			ps4.setPayment(p4);
			session.save(p4);
			
			
			Payment p5 = new Payment(180, date, "Cash", "PAID");
			p5.setPlaySession(ps5);
			ps5.setPayment(p5);
			session.save(p5);

			Payment p6 = new Payment(300, date, "PromptPay", "PAID");
			p6.setPlaySession(ps6);
			ps6.setPayment(p6);
			session.save(p6);
			
			
			Payment p7 = new Payment(160, date, "Cash", "PAID");
			p7.setPlaySession(ps7);
			ps7.setPayment(p7);
			session.save(p7);
			
			
			Payment p8 = new Payment(220, date, "PromptPay", "PAID");
			p8.setPlaySession(ps8);
			ps8.setPayment(p8);
			session.save(p8);
			
			
			Payment p9 = new Payment(140, date, "Cash", "PAID");
			p9.setPlaySession(ps9);
			ps9.setPayment(p9);
			session.save(p9);
			
			
			Payment p10 = new Payment(260, date, "PromptPay", "PAID");
			p10.setPlaySession(ps10);
			ps10.setPayment(p10);
			session.save(p10);

			Payment p11 = new Payment(120, date, "Cash", "PAID");
			p11.setPlaySession(ps11);
			ps11.setPayment(p11);
			session.save(p11);
			
			
			Payment p12 = new Payment(150, date, "PromptPay", "PAID");
			p12.setPlaySession(ps12);
			ps12.setPayment(p12);
			session.save(p12);
			
			
			Payment p13 = new Payment(200, date, "Cash", "PAID");
			p13.setPlaySession(ps13);
			ps13.setPayment(p13);
			session.save(p13);
			
			
			Payment p14 = new Payment(130, date, "PromptPay", "PAID");
			p14.setPlaySession(ps14);
			ps14.setPayment(p14);
			session.save(p14);
			
			
			Payment p15 = new Payment(180, date, "Cash", "PAID");
			p15.setPlaySession(ps15);
			ps15.setPayment(p15);
			session.save(p15);

			Payment p16 = new Payment(300, date, "PromptPay", "PAID");
			p16.setPlaySession(ps16);
			ps16.setPayment(p16);
			session.save(p16);
			
			
			Payment p17 = new Payment(160, date, "Cash", "PAID");
			p17.setPlaySession(ps17);
			ps17.setPayment(p17);
			session.save(p17);
			
			
			Payment p18 = new Payment(220, date, "PromptPay", "PAID");
			p18.setPlaySession(ps18);
			ps18.setPayment(p18);
			session.save(p18);
			
			
			Payment p19 = new Payment(140, date, "Cash", "PAID");
			p19.setPlaySession(ps19);
			ps19.setPayment(p19);
			session.save(p19);
			
			
			Payment p20 = new Payment(260, date, "PromptPay", "PAID");
			p20.setPlaySession(ps20);
			ps20.setPayment(p20);
			session.save(p20);

			tx.commit();

		} catch (Exception e) {
			tx.rollback();
			e.printStackTrace();
		}

		session.close();
	}
}