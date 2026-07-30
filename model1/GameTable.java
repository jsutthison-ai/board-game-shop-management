package model1;

import jakarta.persistence.*;
import model.Booking;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "GameTable")
public class GameTable {

	@Id
	@Column(name = "table_id")
	private int tableId;

	@Column(name = "table_name", nullable = false, length = 50)
	private String tableName;

	@Column(name = "capacity", nullable = false)
	private int capacity;

	@Column(name = "zone", length = 50)
	private String zone;

	@Column(name = "status", length = 30)
	private String status;

	@OneToMany(mappedBy = "gameTable", cascade = CascadeType.ALL)
	private List<Booking> bookings = new ArrayList<>();

	@OneToMany(mappedBy = "gameTable", cascade = CascadeType.ALL)
	private List<PlaySession> playSessions = new ArrayList<>();

	public GameTable() {
	}

	public GameTable(String tableName, int capacity, String zone, String status) {
		this.tableName = tableName;
		this.capacity = capacity;
		this.zone = zone;
		this.status = status;
	}

	public int getTableId() {
		return tableId;
	}

	public void setTableId(int tableId) {
		this.tableId = tableId;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}

	public List<PlaySession> getPlaySessions() {
		return playSessions;
	}

	public void setPlaySessions(List<PlaySession> playSessions) {
		this.playSessions = playSessions;
	}
}