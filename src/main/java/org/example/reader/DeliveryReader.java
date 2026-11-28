package org.example.reader;

import org.example.data.Delivery;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class DeliveryReader {

    private final String filePath;

    public DeliveryReader(String filePath) {
        this.filePath = filePath;
    }

    public List<Delivery> readDeliveries() throws IOException {

        List<Delivery> deliveries = new ArrayList<>();

        CSVFormat.Builder builder = CSVFormat.DEFAULT.builder();

        builder.setHeader();
        builder.setSkipHeaderRecord(true);

        CSVFormat format = builder.get();

        try (
                BufferedReader br = new BufferedReader(
                        new FileReader(this.filePath, StandardCharsets.UTF_8)
                );
                CSVParser parser = new CSVParser(br, format)
        ) {

            for (CSVRecord record : parser) {

                Delivery delivery = new Delivery(
                        Integer.parseInt(record.get("match_id")),
                        Integer.parseInt(record.get("inning")),

                        record.get("batting_team"),
                        record.get("bowling_team"),

                        Integer.parseInt(record.get("over")),
                        Integer.parseInt(record.get("ball")),

                        record.get("batsman"),
                        record.get("non_striker"),
                        record.get("bowler"),

                        Integer.parseInt(record.get("is_super_over")),
                        Integer.parseInt(record.get("wide_runs")),
                        Integer.parseInt(record.get("bye_runs")),
                        Integer.parseInt(record.get("legbye_runs")),
                        Integer.parseInt(record.get("noball_runs")),
                        Integer.parseInt(record.get("penalty_runs")),
                        Integer.parseInt(record.get("batsman_runs")),
                        Integer.parseInt(record.get("extra_runs")),
                        Integer.parseInt(record.get("total_runs")),

                        record.get("player_dismissed"),
                        record.get("dismissal_kind"),
                        record.get("fielder")
                );

                deliveries.add(delivery);
            }
        }

        return deliveries;
    }
}
