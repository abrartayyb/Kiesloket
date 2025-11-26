package com.example.electionsbackend.config;

import com.example.electionsbackend.model.Party;
import com.example.electionsbackend.repository.PartyRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final PartyRepository partyRepository;

    public DataLoader(PartyRepository partyRepository) {
        this.partyRepository = partyRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (partyRepository.count() == 0) {
            ObjectMapper mapper = new ObjectMapper();
            TypeReference<List<Party>> typeReference = new TypeReference<>() {
            };
            InputStream inputStream = getClass().getResourceAsStream("/JsonFiles/partijen.json");

            try {
                List<Party> parties = mapper.readValue(inputStream, typeReference);
                partyRepository.saveAll(parties);
                System.out.println(parties.size() + " partijen geladen in de database.");
            } catch (Exception e) {
                System.err.println("Fout bij laden JSON: " + e.getMessage());
            }
        } else {
            System.out.println("Database bevat al partijen — geen data geladen.");
        }
    }
}
