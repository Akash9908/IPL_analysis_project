package org.example.service;

import org.example.data.Delivery;
import org.example.data.Match;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class OptionSelector {

        public void getIplAnalysis(List<Delivery> deliveries, Map<Integer, Match> matches){
            StatisticalAnalysis statistics=new StatisticalAnalysis();

            Scanner sc=new Scanner(System.in);
            System.out.println("===========================================================================================");
            System.out.println("                             IPL DATA ANALYSIS");
            System.out.println("===========================================================================================");
            System.out.println("1. Number of matches played per year");
            System.out.println("2. Number of matches won by each team");
            System.out.println("3. Extra runs conceded by each team in 2016");
            System.out.println("4. Top 10 economical bowlers in 2015");
            System.out.println("5. Toss won by each team in the year 2017");
            System.out.println("All. to see all the outputs ");
            System.out.println("0. Exit");
            System.out.println("===========================================================================================");
            System.out.print("Enter your choice: ");
            String input=sc.next();
            switch(input){
                case "1": System.out.println("===========================================================================================");
                    statistics.matchesPlayed(matches);
                    System.out.println("===========================================================================================");
                    break;
                case "2":System.out.println("===========================================================================================");
                    statistics.matchesWonByTeams(matches);
                    System.out.println("===========================================================================================");
                    break;
                case "3":System.out.println("===========================================================================================");
                    statistics.runsConceded(matches,deliveries);
                    System.out.println("===========================================================================================");
                    break;
                case "4":System.out.println("===========================================================================================");
                    statistics.getTopEconomicalBowlers(matches,deliveries);
                    System.out.println("===========================================================================================");
                    break;
                case "5":System.out.println("===========================================================================================");
                    statistics.tossWinsByTeams(matches);
                    System.out.println("===========================================================================================");
                    break;
                case "All":System.out.println("===========================================================================================");
                    statistics.matchesPlayed(matches);
                    System.out.println("===========================================================================================");
                    statistics.matchesWonByTeams(matches);
                    System.out.println("===========================================================================================");
                    statistics.runsConceded(matches,deliveries);
                    System.out.println("===========================================================================================");
                    statistics.getTopEconomicalBowlers(matches,deliveries);
                    System.out.println("===========================================================================================");
                    statistics.tossWinsByTeams(matches);
                    System.out.println("===========================================================================================");
                    break;
                case "0":System.exit(0);
                    break;
                default: System.out.println("enter an valid choice");
                    break;
            }
            sc.close();
            System.out.println("----------------------------------THANK YOU--------------------------------------------------");
        }
    }

