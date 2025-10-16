package nl.hva.ict.sm3.backend.model;

public class PartyVotes {
    private String partyName;
    private String votes;
    private String seats;

    public PartyVotes(String partyName, String votes, String seats) {
        this.partyName = partyName;
        this.votes = votes;
        this.seats = seats;

    }

    public PartyVotes(String RegisteredAppellation){

    }

    public String getPartyName() {
        return partyName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public String getVotes(){
        return votes;
    }

    public void setVotes(String Votes){
        this.votes = Votes;
    }

    public String getSeats(){
        return seats;
    }

    public void setSeats(String seats){
        this.seats = seats;
    }

}
