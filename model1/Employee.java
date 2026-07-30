package model1;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Employee")
public class Employee {

	@Id
	@Column(name = "employee_id")
	private int employeeId;

	@Column(name = "full_name", nullable = false, length = 100)
	private String fullName;

	@Column(name = "phone", nullable = false, length = 20)
	private String phone;

	@Column(name = "position", nullable = false, length = 50)
	private String position;

	@Column(name = "salary", nullable = false)
	private double salary;

	@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
	private List<PlaySession> playSessions = new ArrayList<>();

	public Employee() {
	}

	public Employee(String fullName, String phone, String position, double salary) {
		this.fullName = fullName;
		this.phone = phone;
		this.position = position;
		this.salary = salary;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public List<PlaySession> getPlaySessions() {
		return playSessions;
	}

	public void setPlaySessions(List<PlaySession> playSessions) {
		this.playSessions = playSessions;
	}
}