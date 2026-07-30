package model1;

import jakarta.persistence.*;
import java.util.Calendar;

@Entity
@Table(name = "Booking")
public class Booking {

	@Id
	@Column(name = "booking_id")
	private int bookingId;

	@Temporal(TemporalType.DATE)
	@Column(name = "booking_date", nullable = false)
	private Calendar bookingDate;

	@Temporal(TemporalType.TIME)
	@Column(name = "booking_time", nullable = false)
	private Calendar bookingTime;

	@Column(name = "number_of_players", nullable = false)
	private int numberOfPlayers;

	@Column(name = "booking_status", nullable = false, length = 30)
	private String bookingStatus;

	@ManyToOne
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

	@ManyToOne
	@JoinColumn(name = "table_id", nullable = false)
	private GameTable gameTable;

	@OneToOne(mappedBy = "booking", cascade = CascadeType.ALL)
	private PlaySession playSession;

	public Booking() {
	}

	public Booking(Calendar bookingDate, Calendar bookingTime, int numberOfPlayers, String bookingStatus) {
		this.bookingDate = bookingDate;
		this.bookingTime = bookingTime;
		this.numberOfPlayers = numberOfPlayers;
		this.bookingStatus = bookingStatus;
	}

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public Calendar getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(Calendar bookingDate) {
		this.bookingDate = bookingDate;
	}

	public Calendar getBookingTime() {
		return bookingTime;
	}

	public void setBookingTime(Calendar bookingTime) {
		this.bookingTime = bookingTime;
	}

	public int getNumberOfPlayers() {
		return numberOfPlayers;
	}

	public void setNumberOfPlayers(int numberOfPlayers) {
		this.numberOfPlayers = numberOfPlayers;
	}

	public String getBookingStatus() {
		return bookingStatus;
	}

	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public GameTable getGameTable() {
		return gameTable;
	}

	public void setGameTable(GameTable gameTable) {
		this.gameTable = gameTable;
	}

	public PlaySession getPlaySession() {
		return playSession;
	}

	public void setPlaySession(PlaySession playSession) {
		this.playSession = playSession;
	}
}