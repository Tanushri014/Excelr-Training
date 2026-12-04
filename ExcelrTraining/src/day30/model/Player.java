package day30.model;

import org.springframework.stereotype.Component;

@Component
public class Player {

	private int jerseyNumber;
	private String playerName;
	private int matchesPlayed;
	private int runsScored;
	public Player() {}
	public Player(int jerseyNumber, String playerName, int matchesPlayed, int runsScored) {
		super();
		this.jerseyNumber = jerseyNumber;
		this.playerName = playerName;
		this.matchesPlayed = matchesPlayed;
		this.runsScored = runsScored;
	}
	public int getJerseyNumber() {
		return jerseyNumber;
	}
	public void setJerseyNumber(int jerseyNumber) {
		this.jerseyNumber = jerseyNumber;
	}
	public String getPlayerName() {
		return playerName;
	}
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}
	public int getMatchesPlayed() {
		return matchesPlayed;
	}
	public void setMatchesPlayed(int matchesPlayed) {
		this.matchesPlayed = matchesPlayed;
	}
	public int getRunsScored() {
		return runsScored;
	}
	public void setRunsScored(int runsScored) {
		this.runsScored = runsScored;
	}
	
	@Override
	public String toString() {
		return "Player [jerseyNumber=" + jerseyNumber + ", playerName=" + playerName + ", matchesPlayed="
				+ matchesPlayed + ", runsScored=" + runsScored + "]";
	}
}

//default construcor
//int 0
//double 0.0
//string null
//boolean false