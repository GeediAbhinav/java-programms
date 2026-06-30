package com.javaintro;

public class cricketplayer {
	static String team_name="India";
	String player_name;
	int runs;
	public static void main(String[]args) {
		cricketplayer player1=new cricketplayer();
		player1.player_name="virat";
		player1.runs=300;
		cricketplayer player2=new cricketplayer();
		player2.player_name="dhoni";
		player2.runs=400;
		cricketplayer player3=new cricketplayer();
		player3.player_name="rohit";
		player3.runs=500;
		System.out.println("player1 details");
		System.out.println("Team Name:"+team_name);
		System.out.println("Player Name:"+player1.player_name);
		System.out.println("Total Runs:"+player1.runs);
		
		System.out.println("player2 details");
		System.out.println("Team Name:"+team_name);
		System.out.println("Player Name:"+player2.player_name);
		System.out.println("Total Runs:"+player2.runs);System.out.println();
		System.out.println("player3 details");
		System.out.println("Team Name:"+team_name);
		System.out.println("Player Name:"+player3.player_name);
		System.out.println("Total Runs:"+player3.runs);
		
		
		
		
		
	}

}
