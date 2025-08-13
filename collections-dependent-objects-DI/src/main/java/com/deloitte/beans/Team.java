package com.deloitte.beans;
import java.util.List;

public class Team {
	
	private int teamId;
	private String teamName;
	private String homeGround;
	
	private List<Player> players;

	public void setTeamId(int teamId) {
		this.teamId = teamId;
	}

	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}

	public void setHomeGround(String homeGround) {
		this.homeGround = homeGround;
	}

	public void setPlayers(List<Player> players) {
		this.players = players;
	}
	
	public void print() {
		System.out.println(teamId);
		System.out.println(teamName);
		System.out.println(homeGround);
		
		System.out.println("Players of"+teamName+"are:");
		players.forEach(System.out::println);
	}

}
