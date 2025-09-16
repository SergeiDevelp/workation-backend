package com.workation.platform.config;

import com.workation.platform.model.Workation;
import com.workation.platform.repository.WorkationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(WorkationRepository repository) {
        return args -> {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            getClass().getResourceAsStream("/workations.csv")
                    )
            );
            String line;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                String[] data = line.split(",");
                Workation workation = new Workation();
                workation.setWorkationId(data[0]);
                workation.setEmployee(data[1]);
                workation.setOrigin(data[2]);
                workation.setDestination(data[3]);
                workation.setStartDate(LocalDate.parse(data[4], formatter));
                workation.setEndDate(LocalDate.parse(data[5], formatter));
                workation.setWorkingDays(Integer.parseInt(data[6]));
                workation.setRisk(data[7]);
                repository.save(workation);
            }
        };
    }
}