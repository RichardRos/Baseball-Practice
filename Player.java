public class Player {
    private String name;
    private String team;
    private double battingAverage;
    private int stamina;

    public Player(){

    }

    public Player(String name, String team, double battingAverage, int stamina){
        this.name = name;
        this.team = team;
        this.battingAverage = battingAverage;
        this.stamina = stamina;
    }

    public String getName(){
        return name;
    }

    public String getTeam(){
        return team;
    }

    public double getBattingAverage(){
        return battingAverage;
    }

    public int getStamina(){
        return stamina;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setTeam(String team){
        this.team = team;
    }

    public void setBattingAverage(double battingAverage){
        this.battingAverage = battingAverage;
    }

    public void setStamina(int stamina){
        this.stamina = stamina;
    }

    public String toString(){
        return "Player Name: " + name + "\n" +
                "Team: " + team + "\n" +
                "Batting Average: " + battingAverage + "\n" +
                "Stamina: " + stamina;
    }










}
