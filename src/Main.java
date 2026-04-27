import java.util.Random;

public class Main {

    public static DaysOfTheWeek getRandomDay() {
        int  random = new Random().nextInt(7);
        var allDays = DaysOfTheWeek.values();

        return allDays[random];
    }
    public static void main(String[] args) {

        DaysOfTheWeek weekDay = DaysOfTheWeek.FRIDAY;
        System.out.println(weekDay);

        System.out.printf("Name is %s, ordinal value = %d%n", weekDay.name(), weekDay.ordinal());
    }
}