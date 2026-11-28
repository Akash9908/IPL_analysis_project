package org.example.reader;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.example.data.Match;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MatchReader {

    private final String filePath;

    public MatchReader(String filePath) {
        this.filePath = filePath;
    }

    public Map<Integer, Match> readMatches() throws IOException {

        Map<Integer, Match> matches = new HashMap<>();

        CSVFormat.Builder builder = CSVFormat.DEFAULT.builder();

        builder.setHeader();
        builder.setSkipHeaderRecord(true);

        CSVFormat format = builder.get();

        try (BufferedReader br =
                     new BufferedReader(new FileReader(this.filePath));
             CSVParser parser = new CSVParser(br, format)) {

            for (CSVRecord record : parser) {

                int id = Integer.parseInt(record.get("id"));
                int season = Integer.parseInt(record.get("season"));

                Match match = new Match(
                        id,
                        season,
                        record.get("city"),
                        record.get("date"),
                        record.get("team1"),
                        record.get("team2"),
                        record.get("toss_winner"),
                        record.get("toss_decision"),
                        record.get("result"),
                        Integer.parseInt(record.get("dl_applied")),
                        record.get("winner"),
                        Integer.parseInt(record.get("win_by_runs")),
                        Integer.parseInt(record.get("win_by_wickets")),
                        record.get("player_of_match"),
                        record.get("venue"),
                        record.get("umpire1"),
                        record.get("umpire2"),
                        record.get("umpire3")
                );
                matches.put(id,match);
            }

        }
        return matches;
    }
}

