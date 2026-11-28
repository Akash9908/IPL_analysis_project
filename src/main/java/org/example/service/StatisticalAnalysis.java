package org.example.service;

import org.example.data.Delivery;
import org.example.data.Match;

import java.util.*;

public class StatisticalAnalysis {

    public Map<Integer,Integer> matchesPlayed(Map<Integer, Match> matches) {
        Map<Integer, Integer> result = new HashMap<>();

        for (Match match : matches.values()) {
            result.put(match.getSeason(), result.getOrDefault(match.getSeason(), 0) + 1);
        }

        System.out.println("Total matches played in each year:");
        for(Integer match: result.keySet()){

            System.out.println(result.get(match)+" games were played in the year, "+match);

        }
        return result;

    }

    public Map<String,Integer> matchesWonByTeams(Map<Integer, Match> matches) {

        Map<String, Integer> result = new HashMap<>();

        for (Match match : matches.values()) {

            result.putIfAbsent(match.getTeam1(), 0);
            result.putIfAbsent(match.getTeam2(), 0);

        }

        for (Match match : matches.values()) {
            String winner = match.getWinner();
            if (winner != null && !winner.isBlank()) {
                result.put(winner, result.get(winner) + 1);
            }
        }

        System.out.println("Number of matches won by all teams over all the years in IPL till 2017:");
        for(String key: result.keySet()){
            System.out.println(key+" has won "+result.get(key)+" matches");
        }
        return result;

    }

    public  Map<String,Integer> runsConceded(Map<Integer, Match> matches, List<Delivery> deliveries) {

        Set<Integer> match_id = new HashSet<>();

        Map<String, Integer> result = new HashMap<>();

        for (Match match : matches.values()) {
            if (match.getSeason() == 2016) {
                match_id.add(match.getId());
            }

        }

        for (Delivery delivery : deliveries) {
            if (match_id.contains(delivery.getMatchId())) {
                if (delivery.getExtraRuns() > 0) {
                    result.put(delivery.getBowlingTeam(), result.getOrDefault(delivery.getBowlingTeam(), 0) + delivery.getExtraRuns());
                }
            }
        }
        System.out.println("Extra runs conceded by each team in 2016: ");
        for(String key : result.keySet()){
            System.out.println(key+" has conceded "+result.get(key)+" runs");
        }
        return result;

    }

    public Map<String, Double> getTopEconomicalBowlers(
            Map<Integer, Match> matches,
            List<Delivery> deliveries) {

        // Step 1: Collect match IDs for 2015
        Set<Integer> matchIds = new HashSet<>();

        for (Match match : matches.values()) {

            if (match.getSeason() == 2015) {
                matchIds.add(match.getId());
            }
        }

        // Step 2: Maintain runs and legal balls for each bowler
        Map<String, Integer> runsConceded = new HashMap<>();
        Map<String, Integer> legalBalls = new HashMap<>();
        for (Delivery delivery : deliveries) {

            if (!matchIds.contains(delivery.getMatchId())) {
                continue;
            }

            String bowler = delivery.getBowler();

            int wideRuns = delivery.getWideRuns();
            int noBallRuns = delivery.getNoballRuns();


            int runs = delivery.getBatsmanRuns()
                    + wideRuns
                    + noBallRuns;


            runsConceded.put(
                    bowler,
                    runsConceded.getOrDefault(bowler, 0) + runs
            );

            if (wideRuns == 0 && noBallRuns == 0) {

                legalBalls.put(
                        bowler,
                        legalBalls.getOrDefault(bowler, 0) + 1
                );
            }
        }


        Map<String, Double> economyRates = new HashMap<>();

        for (String bowler : runsConceded.keySet()) {

            int balls = legalBalls.getOrDefault(bowler, 0);

            if (balls > 11) {
                System.out.println(runsConceded.get(bowler)+" "+balls+" "+bowler);
                double economy =
                        (runsConceded.get(bowler) * 6.0) / balls;
                economy = Math.round(economy * 100) / 100.0;

                economyRates.put(bowler, economy);
            }
        }


        List<Map.Entry<String, Double>> entries =
                new ArrayList<>(economyRates.entrySet());



        entries.sort(new Comparator<Map.Entry<String, Double>>() {

            @Override
            public int compare(
                    Map.Entry<String, Double> e1,
                    Map.Entry<String, Double> e2) {

                return Double.compare(
                        e1.getValue(),
                        e2.getValue()
                );
            }
        });

        Map<String, Double> sortedResult = new LinkedHashMap<>();

        for (Map.Entry<String, Double> entry : entries) {

            sortedResult.put(
                    entry.getKey(),
                    entry.getValue()
            );
        }

        System.out.println("Bowlers according to their economy in the year, 2015");
        for(String key:sortedResult.keySet()){
            System.out.println(key+" had an economy of "+sortedResult.get(key));
        }
        return sortedResult;
    }

    public Map<String, Integer> tossWinsByTeams(Map<Integer, Match> matches) {
        HashMap<String, Integer> result = new HashMap<>();

        for (Match match : matches.values()) {
            if (match.getSeason() == 2017) {
                result.put(match.getTeam1(), 0);
                result.put(match.getTeam2(), 0);
            }
        }

        for (Match match : matches.values()) {
            if (match.getSeason() == 2017) {
                String team = match.getTossWinner();

                result.put(team, result.get(team) + 1);
            }
        }

        System.out.println("The number of tosses won by each team in the year, 2017");
        for(String key:result.keySet()){
            System.out.println(key+" has won "+result.get(key)+" tosses");
        }
        return result;
    }
//    public void topBatsman(Map<Integer,Match>matches,List<Delivery>deliveries){
//
//            List<Integer> match_id = new ArrayList<>();
//            for(Match match:matches.values()){
//                if(match.getSeason()==2017){
//                    match_id.add(match.getId());
//                }
//            }
//            Map<String,Map<String,Integer>> batsman = new HashMap<>();
//            for(Integer id:match_id){
//                for(Delivery d:deliveries){
//                    if(d.getMatchId()==id){
//                        batsman.computeIfAbsent(d.getBowlingTeam(),k->new HashMap<String,Integer>());
//                        Map<String,Integer> runs= batsman.get(d.getBowlingTeam());
//                        batsman.get(d.getBowlingTeam()).put(d.getBatsman(),runs.getOrDefault(d.getBatsman(),0)+d.getBatsmanRuns());
//
//                    }
//                }
//
//            }
//            for(String s:batsman.keySet()){
//                Map<String,Integer> dummy=new HashMap<>();
//                dummy=batsman.get(s);
//                List<Map.Entry<String, Integer>> entries =
//                        new ArrayList<>(dummy.entrySet());
//                entries.sort(new Comparator<Map.Entry<String, Integer>>() {
//                                 @Override
//                                 public int compare(
//                                         Map.Entry<String, Integer> t1,
//                                         Map.Entry<String, Integer> t2) {
//
//                                     return Integer.compare(
//                                             t2.getValue(),
//                                             t1.getValue()
//                                     );
//                                 }
//                             });
//
//
//
//                Map<String,Integer> result=new LinkedHashMap<>();
//                int c=0;
//
//                    for (Map.Entry<String,Integer> entry: entries){
//                        c+=1;
//
//                        result.put(entry.getKey(),entry.getValue());
//                        if (c==5) break;
//
//                    }
//                    batsman.put(s,result);
//
//                    }
//            System.out.println(batsman);
//
//            }


        }






