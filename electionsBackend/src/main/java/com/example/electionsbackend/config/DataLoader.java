package com.example.electionsbackend.config;

import com.example.electionsbackend.model.PartyInformation;
import com.example.electionsbackend.repository.PartyInformationalRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final PartyInformationalRepository partyInformationalRepository;

    public DataLoader(PartyInformationalRepository partyInformationalRepository) {
        this.partyInformationalRepository = partyInformationalRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (partyInformationalRepository.count() == 0) {
            ObjectMapper mapper = new ObjectMapper();
            TypeReference<List<PartyInformation>> typeReference = new TypeReference<>() {
            };
            InputStream inputStream = getClass().getResourceAsStream("/JsonFiles/partijen.json");

            try {
                List<PartyInformation> parties = mapper.readValue(inputStream, typeReference);
                partyInformationalRepository.saveAll(parties);
                System.out.println(parties.size() + " partijen geladen in de database.");
            } catch (Exception e) {
                System.err.println("Fout bij laden JSON: " + e.getMessage());
            }
        } else {
            System.out.println("Database bevat al partijen — geen data geladen.");
        }
    }
}
