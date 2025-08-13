package com.deloitte.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.deloitte.beans.Player;
import com.deloitte.beans.Team;

@Configuration
public class AppConfig {

	@Bean
	public Team getTeam() {

        List<Player> playerList = new ArrayList<>();
		playerList.add(getPlayer1());
		playerList.add(getPlayer2());
		playerList.add(getPlayer3());

		Team team = new Team(1, "RCB", "Bangalore", playerList);
		return team;
	}

	@Bean
	public Player getPlayer1() {
		Player player = new Player(121, "Siraj", "India");
		return player;
	}

	@Bean
	public Player getPlayer2() {
		Player player = new Player(122, "Kohli", "India");
		return player;
	}

	@Bean
	public Player getPlayer3() {
		Player player = new Player(123, "ABD", "SA");
		return player;
	}

}