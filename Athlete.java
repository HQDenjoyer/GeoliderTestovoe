public class Athlete {

    private final String fullname;
    private final String team;

    public Athlete(String fullname, String team){
        this.fullname = fullname;
        this.team = team;
    }

    public String getFullname() {
        return fullname;
    }

    public String getTeam(){
        return team;
    }

    @Override
    public String toString(){
        return fullname + "," + team;
    }

    

}
