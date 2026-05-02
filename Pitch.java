public class Pitch {
    private String pitchType;
    private int speed;
    private int difficulty;

    public Pitch(){

    }

    public Pitch(String pitchType, int speed, int difficulty){
        this.pitchType = pitchType;
        this.speed = speed;
        this.difficulty = difficulty;
    }

    public String getPitchType(){
        return pitchType;
    }

    public int getSpeed(){
        return speed;
    }

    public int getDifficulty(int difficulty){
        return difficulty;
    }

    public void setPitchType(){
        this.pitchType = pitchType;
    }

    public void setSpeed(){
        this.speed = speed;
    }

    public void setDifficulty(){
        this.difficulty = difficulty;
    }


}
