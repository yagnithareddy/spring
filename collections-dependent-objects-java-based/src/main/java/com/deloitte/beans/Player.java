package com.deloitte.beans;

public class Player {
	
	private int playerId;
	private String playerName;
	private String Country;
	
	
	
	public Player(int playerId, String playerName, String country) {
		super();
		this.playerId = playerId;
		this.playerName = playerName;
		Country = country;
	}



	@Override
	public String toString() {
		return "Player [playerId=" + playerId + ", playerName=" + playerName + ", Country=" + Country + "]";
	}
	
	

}
