package com.deloitte.beans;
import java.util.List;

public class Team {
	
	private int teamId;
	private String teamName;
	private String homeGround;
	
	private List<Player> players;

	
	
	public Team(int teamId, String teamName, String homeGround, List<Player> players) {
		super();
		this.teamId = teamId;
		this.teamName = teamName;
		this.homeGround = homeGround;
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
