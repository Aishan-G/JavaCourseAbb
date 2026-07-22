package lesson10.model;

public class RiskCheckLog {
    public int score;
    public String result;

    public RiskCheckLog(int score, String result) {
        this.score = score;
        this.result = result;
    }
    @Override
    public String toString() {
        return " {score=" + score + ", result='" + result + "'}";
    }

}
