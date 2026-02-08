package com.tka.jan15;

public class TeamArray {
	
	    public static void main(String[] args) {

	        Player[] players = new Player[11];

	        // ===== MI Players =====
	        players[0] = new Player(45, "Rohit", 5400, 15, "MI");
	        players[1] = new Player(93, "Ishan", 3200, 5,  "MI");
	        players[2] = new Player(63, "Surya", 4100, 8,  "MI");
	        players[3] = new Player(9,  "Bumrah", 300,  145,"MI");
	        
	        // ===== Gujarat Titans =====
	        players[4] = new Player(33, "Gill",   4200, 5,  "Gujarat");
	        players[5] = new Player(19, "Hardik", 3500, 60, "Gujarat");
	        players[6] = new Player(23, "Shami",  200,  140,"Gujarat");
	        players[7] = new Player(3,  "Rashid", 400,  150,"Gujarat");

	        // ===== Punjab Kings =====
	        players[8]  = new Player(10, "Dhawan", 5000, 10, "Punjab");
	        players[9]  = new Player(7,  "Curran", 2500, 90, "Punjab");
	        players[10] = new Player(18, "Arshdeep",150, 110,"Punjab");

	        // Print all players
	        for (int i = 0; i < players.length; i++) {
	            System.out.println(
	                players[i].teamName + " | Jersey: " + players[i].jerseyNo +
	                " | Name: " + players[i].name +
	                " | Runs: " + players[i].runs +
	                " | Wickets: " + players[i].wickets
	            );
	        }
	    }
	}



