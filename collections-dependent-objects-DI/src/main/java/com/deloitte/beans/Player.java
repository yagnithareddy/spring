package com.deloitte.beans;

public class Player {
	
	private int playerId;
	private String playerName;
	private String Country;
	
	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}
	public void setCountry(String country) {
		Country = country;
	}
	
	@Override
	public String toString() {
		return "Player [playerId=" + playerId + ", playerName=" + playerName + ", Country=" + Country + "]";
	}
	
	

}
