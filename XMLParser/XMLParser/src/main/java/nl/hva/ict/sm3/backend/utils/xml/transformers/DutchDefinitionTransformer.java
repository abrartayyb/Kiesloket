package nl.hva.ict.sm3.backend.utils.xml.transformers;

import nl.hva.ict.sm3.backend.model.*;
//
import nl.hva.ict.sm3.backend.utils.xml.DefinitionTransformer;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;

import java.util.Map;

/**
 * Just prints to content of electionData to the standard output.>br/>
 * <b>This class needs heavy modification!</b>
 */
public class DutchDefinitionTransformer implements DefinitionTransformer, TagAndAttributeNames {
    private final Election election;

    /**
     * Creates a new transformer for handling the structure of the constituencies, municipalities and the parties.
     * It expects an instance of Election that can be used for storing the results.
     * @param election the election in which the votes wil be stored.
     */
    public DutchDefinitionTransformer(Election election) {
        this.election = election;
    }

    @Override
    public void registerRegion(Map<String, String> electionData) {
        String category = electionData.get("Region-" + TagAndAttributeNames.REGION_CATEGORY);
        String name = electionData.get(REGION_NAME);
        String regionNumberStr = electionData.get("Region-" + TagAndAttributeNames.REGION_NUMBER);
        String superiorRegionNumberStr = electionData.get("Region-" + TagAndAttributeNames.SUPERIOR_REGION_NUMBER);

        switch (category) {
            case "STAAT" -> {

                if (election.getNational() == null) {
                    election.setNational(new National(name));
                }
            }

            case "KIESKRING" -> {
                long kieskringNumber = Long.parseLong(regionNumberStr);
                National national = election.getNational();
                if (national == null) {
                    national = new National("Nederland");
                    election.setNational(national);
                }

                boolean exists = national.getConstituencies().stream()
                        .anyMatch(c -> c.getRegionNumber() == kieskringNumber);
                if (!exists) {
                    Constituency constituency = new Constituency(name, kieskringNumber);
                    national.addConstituency(constituency);
                }
            }

            case "GEMEENTE" -> {
                long municipalityNumber = Long.parseLong(regionNumberStr);
                long parentNumber = Long.parseLong(superiorRegionNumberStr);

                National national = election.getNational();
                if (national == null) {
                    throw new RuntimeException("National region must exist before adding municipalities");
                }

                Constituency parent = national.getConstituencies().stream()
                        .filter(c -> c.getRegionNumber() == parentNumber)
                        .findFirst()
                        .orElseThrow(() -> new RuntimeException("Parent constituency not found for municipality " + name));

                boolean exists = parent.getMunicipalities().stream()
                        .anyMatch(m -> m.getName().equals(name));
                if (!exists) {
                    Municipality municipality = new Municipality(name, parent);
                    parent.addMunicipality(municipality);
                }
            }

            default -> System.out.println("Unknown region category: " + category);
        }
    }

    @Override
    public void registerParty(Map<String, String> electionData) {

//        Party party = new Party(electionData.get("RegisterdAppelation"));
//      election.getParties().add(party);
//        String partyName = electionData.get("PARTY_NAME");
//        String PartyId = electionData.get("PARTY_ID");

      System.out.println("Party: " + electionData);
    }
}
