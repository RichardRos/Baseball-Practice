public class CleanupHitter extends Player {

    private String signatureMove;
    private int powerRating;

    public CleanupHitter(){
        super();

    }

    public CleanupHitter(String name, String team, double battingAverage, int stamina, String signatureMove, int powerRating){
        super(name, team, battingAverage, stamina);
        this.signatureMove = signatureMove;
        this.powerRating = powerRating;

    }

    public String getSignatureMove(){
        return signatureMove;
    }

    public int getPowerRating(){
        return powerRating;
    }

    public void setSignatureMove(String signatureMove){
        this.signatureMove = signatureMove;
    }

    public void setPowerRating(int powerRating){
        this.powerRating = powerRating;
    }


    public String toString(){
        return super.toString() + "\nSignature Move: " + signatureMove + "\nPower Rating: " + powerRating;

    }

    //Bonus
    public void bat(Pitch pitch){
        System.out.println(getName() + " uses " + getSignatureMove() + " and swings at a " + pitch.getPitchType() + "!");
        setStamina(getStamina() - getPowerRating());
        System.out.println("Stamina Remaining: " + getStamina());


    }



}
