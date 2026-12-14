
public class Penalty {

    private final double ratePerDay = 20.0;

    public double calculate(int daysLate) {
        return daysLate * ratePerDay;
    }
}