package nl.hva.ict.sm3.backend.utils.xml.transformers;

import java.util.Map;

import nl.hva.ict.sm3.backend.model.Constituency;
import nl.hva.ict.sm3.backend.model.Election;
import nl.hva.ict.sm3.backend.model.Municipality;
import nl.hva.ict.sm3.backend.model.National;
import nl.hva.ict.sm3.backend.model.Party;
import nl.hva.ict.sm3.backend.utils.xml.DefinitionTransformer;
import nl.hva.ict.sm3.backend.utils.xml.TagAndAttributeNames;

/**
 * Just prints to content of electionData to the standard output.>br/>
 * <b>This class needs heavy modification!</b>
 */
public class DutchDefinitionTransformer implements DefinitionTransformer, TagAndAttributeNames {
    private final Election election;

    /**
     * Creates a new transformer for handling the structure of the constituencies, municipalities and the parties.
     * It expects an instance of Election that can be used for storing the results.
     *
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
                    National national = new National(name);
                    national.setElection(election);
                    election.setNational(national);
                }
            }



            case "KIESKRING" -> {
                if (regionNumberStr == null || name == null) {
                    System.err.println("Skipping invalid KIESKRING: missing name or region number -> " + electionData);
                    return;
                }

                long kieskringNumber = Long.parseLong(regionNumberStr);

                National national = election.getNational();
                if (national == null) {
                    national = new National("Nederland");
                    election.setNational(national);
//                    election.addNational(national);
                }

                boolean exists = national.getConstituencies().stream()
                        .anyMatch(c -> c.getRegionNumber() == kieskringNumber);
                if (!exists) {
                    Constituency constituency = new Constituency(name, kieskringNumber);
                    constituency.setElection(election);
                    national.addConstituency(constituency);
                    election.addConstituency(constituency);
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
                    Municipality municipality = new Municipality(name, parent, municipalityNumber);
                    municipality.setElection(election);
                    parent.addMunicipality(municipality);
                    election.addMunicipality(municipality);
                }
            }

        }
    }


    @Override
    public void registerParty(Map<String, String> electionData) {
        String appellation = electionData.get(TagAndAttributeNames.REGISTERED_APPELLATION);
        String affiliationIdStr = electionData.get(TagAndAttributeNames.AFFILIATION_IDENTIFIER_ID);

        System.out.println(">>> Registering party: name='" + appellation + "', affiliationIdStr='" + affiliationIdStr + "'");

        boolean exists = election.getParty().stream()
                .anyMatch(p -> p.getName().equals(appellation));

        if (!exists) {
            Party party = new Party(appellation);
            
            // Set the affiliation ID from XML if available
            if (affiliationIdStr != null && !affiliationIdStr.isEmpty()) {
                try {
                    long affiliationId = Long.parseLong(affiliationIdStr);
                    party.setAffiliationId(affiliationId);
                    System.out.println(">>> Set affiliationId=" + affiliationId + " for party '" + appellation + "'");
                } catch (NumberFormatException e) {
                    System.err.println(">>> ERROR: Invalid affiliation ID for party " + appellation + ": " + affiliationIdStr);
                }
            } else {
                System.out.println(">>> WARNING: No affiliation ID provided for party '" + appellation + "'");
            }
            
            election.addParty(party);  // ✅ Use addParty() to set both sides
            System.out.println(">>> Party '" + appellation + "' added to election. Party now has affiliationId=" + party.getAffiliationId());
        } else {
            System.out.println("Party " + appellation + " already exists in election " + election.getId());
        }
    }


    }




