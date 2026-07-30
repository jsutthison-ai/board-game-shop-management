package model1;

import jakarta.persistence.*;
import java.util.Calendar;

@Entity
@Table(name = "Payment")
public class Payment {

	@Id
	@Column(name = "payment_id")
	private int paymentId;

	@Column(name = "amount", nullable = false)
	private double amount;

	@Temporal(TemporalType.DATE)
	@Column(name = "payment_date", nullable = false)
	private Calendar paymentDate;

	@Column(name = "payment_method", nullable = false, length = 30)
	private String paymentMethod;

	@Column(name = "payment_status", nullable = false, length = 30)
	private String paymentStatus;

	@OneToOne
	@JoinColumn(name = "session_id", unique = true)
	private PlaySession playSession;

	public Payment() {
	}

	public Payment(double amount, Calendar paymentDate, String paymentMethod, String paymentStatus) {
		this.amount = amount;
		this.paymentDate = paymentDate;
		this.paymentMethod = paymentMethod;
		this.paymentStatus = paymentStatus;
	}

	public int getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public Calendar getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Calendar paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public PlaySession getPlaySession() {
		return playSession;
	}

	public void setPlaySession(PlaySession playSession) {
		this.playSession = playSession;
	}

}