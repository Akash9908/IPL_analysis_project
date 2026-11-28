package org.example;


import org.example.data.Delivery;
import org.example.data.Match;
import org.example.reader.DeliveryReader;
import org.example.reader.MatchReader;
import org.example.service.OptionSelector;
import org.example.service.StatisticalAnalysis;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {


        DeliveryReader deliveryreader=new DeliveryReader("/home/akash/Downloads/deliveries.csv");
        MatchReader matchreader =new MatchReader("/home/akash/Downloads/matches.csv");

        List<Delivery> deliveries= deliveryreader.readDeliveries();
        Map<Integer, Match> matches= matchreader.readMatches();

        OptionSelector optionSelector = new OptionSelector();
        optionSelector.getIplAnalysis(deliveries,matches);

        }



    }
