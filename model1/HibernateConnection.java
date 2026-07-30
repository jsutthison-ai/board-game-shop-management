package model1;

import java.io.FileInputStream;
import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

import model.Booking;

/**
 * Loads MySQL credentials from an external "db.properties" file instead of
 * hard-coding them, so no password is committed to GitHub.
 * Copy db.properties.example -> db.properties and fill in your own values.
 */
public class HibernateConnection {
	public static SessionFactory sessionFactory;

	public static SessionFactory doHibernateConnection() {
		// --- read credentials from db.properties (not committed to git) ---
		Properties app = new Properties();
		try (FileInputStream in = new FileInputStream("db.properties")) {
			app.load(in);
		} catch (Exception e) {
			throw new RuntimeException(
				"Cannot read db.properties. Copy db.properties.example to db.properties and set your DB values.", e);
		}

		Properties database = new Properties();
		database.setProperty("hibernate.hbm2ddl.auto", "update");
		database.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
		database.setProperty("hibernate.connection.username", app.getProperty("db.user"));
		database.setProperty("hibernate.connection.password", app.getProperty("db.password"));
		database.setProperty("hibernate.connection.url", app.getProperty("db.url"));
		database.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");

		Configuration cfg = new Configuration()
				.setProperties(database)
				.addPackage("model")
				.addAnnotatedClass(BoardGame.class)
				.addAnnotatedClass(Booking.class)
				.addAnnotatedClass(PlaySession.class)
				.addAnnotatedClass(Payment.class)
				.addAnnotatedClass(GameTable.class)
				.addAnnotatedClass(Employee.class)
				.addAnnotatedClass(Customer.class);

		StandardServiceRegistryBuilder ssrb = new StandardServiceRegistryBuilder().applySettings(cfg.getProperties());
		sessionFactory = cfg.buildSessionFactory(ssrb.build());
		return sessionFactory;
	}
}
