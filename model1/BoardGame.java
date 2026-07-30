package model1;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "BoardGame")
public class BoardGame {

	@Id
	@Column(name = "game_id")
	private int gameId;

	@Column(name = "game_name", nullable = false, length = 100)
	private String gameName;

	@Column(name = "gameType", length = 50)
	private String gameType;

	@Column(name = "min_players", nullable = false)
	private int minPlayers;

	@Column(name = "max_players", nullable = false)
	private int maxPlayers;

	@Column(name = "difficulty_level", length = 30)
	private String difficultyLevel;

	@Column(name = "price_per_hour", nullable = false)
	private double pricePerHour;

	@Column(name = "stock_qty", nullable = false)
	private int stockQty;

	@OneToMany(mappedBy = "boardGame", cascade = CascadeType.ALL)
	private List<PlaySession> playSessions = new ArrayList<>();

	public BoardGame() {
	}

	public BoardGame(int gameId, String gameName, String gameType, int minPlayers, int maxPlayers,
			String difficultyLevel, double pricePerHour, int stockQty) {
		super();
		this.gameId = gameId;
		this.gameName = gameName;
		this.gameType = gameType;
		this.minPlayers = minPlayers;
		this.maxPlayers = maxPlayers;
		this.difficultyLevel = difficultyLevel;
		this.pricePerHour = pricePerHour;
		this.stockQty = stockQty;
	}

	public int getGameId() {
		return gameId;
	}

	public void setGameId(int gameId) {
		this.gameId = gameId;
	}

	public String getGameName() {
		return gameName;
	}

	public void setGameName(String gameName) {
		this.gameName = gameName;
	}

	public String getGameType() {
		return gameType;
	}

	public void setGameType(String gameType) {
		this.gameType = gameType;
	}

	public int getMinPlayers() {
		return minPlayers;
	}

	public void setMinPlayers(int minPlayers) {
		this.minPlayers = minPlayers;
	}

	public int getMaxPlayers() {
		return maxPlayers;
	}

	public void setMaxPlayers(int maxPlayers) {
		this.maxPlayers = maxPlayers;
	}

	public String getDifficultyLevel() {
		return difficultyLevel;
	}

	public void setDifficultyLevel(String difficultyLevel) {
		this.difficultyLevel = difficultyLevel;
	}

	public double getPricePerHour() {
		return pricePerHour;
	}

	public void setPricePerHour(double pricePerHour) {
		this.pricePerHour = pricePerHour;
	}

	public int getStockQty() {
		return stockQty;
	}

	public void setStockQty(int stockQty) {
		this.stockQty = stockQty;
	}

	public List<PlaySession> getPlaySessions() {
		return playSessions;
	}

	public void setPlaySessions(List<PlaySession> playSessions) {
		this.playSessions = playSessions;
	}

}