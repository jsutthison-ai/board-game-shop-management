package model1;

import jakarta.persistence.*;
import model.Booking;

import java.util.Calendar;

@Entity
@Table(name = "PlaySession")
public class PlaySession {

	@Id
	@Column(name = "session_id")
	private int sessionId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "start_time", nullable = false)
	private Calendar startTime;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "end_time", nullable = false)
	private Calendar endTime;

	@Column(name = "hours_played", nullable = false)
	private double hoursPlayed;

	@Column(name = "player_count", nullable = false)
	private int playerCount;

	@Column(name = "session_status", nullable = false, length = 30)
	private String sessionStatus;

	@OneToOne
	@JoinColumn(name = "booking_id", nullable = false, unique = true)
	private Booking booking;

	@ManyToOne
	@JoinColumn(name = "game_id", nullable = false)
	private BoardGame boardGame;

	@ManyToOne
	@JoinColumn(name = "table_id", nullable = false)
	private GameTable gameTable;

	@ManyToOne
	@JoinColumn(name = "employee_id", nullable = false)
	private Employee employee;

	@OneToOne(mappedBy = "playSession", cascade = CascadeType.ALL)
	private Payment payment;

	public PlaySession() {
	}

	public PlaySession(Calendar startTime, Calendar endTime, double hoursPlayed, int playerCount,
			String sessionStatus) {
		this.startTime = startTime;
		this.endTime = endTime;
		this.hoursPlayed = hoursPlayed;
		this.playerCount = playerCount;
		this.sessionStatus = sessionStatus;
	}

	public int getSessionId() {
		return sessionId;
	}

	public void setSessionId(int sessionId) {
		this.sessionId = sessionId;
	}

	public Calendar getStartTime() {
		return startTime;
	}

	public void setStartTime(Calendar startTime) {
		this.startTime = startTime;
	}

	public Calendar getEndTime() {
		return endTime;
	}

	public void setEndTime(Calendar endTime) {
		this.endTime = endTime;
	}

	public double getHoursPlayed() {
		return hoursPlayed;
	}

	public void setHoursPlayed(double hoursPlayed) {
		this.hoursPlayed = hoursPlayed;
	}

	public int getPlayerCount() {
		return playerCount;
	}

	public void setPlayerCount(int playerCount) {
		this.playerCount = playerCount;
	}

	public String getSessionStatus() {
		return sessionStatus;
	}

	public void setSessionStatus(String sessionStatus) {
		this.sessionStatus = sessionStatus;
	}

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

	public BoardGame getBoardGame() {
		return boardGame;
	}

	public void setBoardGame(BoardGame boardGame) {
		this.boardGame = boardGame;
	}

	public GameTable getGameTable() {
		return gameTable;
	}

	public void setGameTable(GameTable gameTable) {
		this.gameTable = gameTable;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

}