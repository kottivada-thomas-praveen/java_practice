package enums;

public enum weekdays {
    SUNDAY,
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
}

class days {
    public static void main(String[] args) {
        weekdays today = weekdays.SUNDAY;

        switch (today) {
            case SUNDAY:
                System.out.println("today is " + today);
                break;

            case TUESDAY:
                System.out.println("today is " + today);
                break;

            case WEDNESDAY:
                System.out.println("today is " + today);
                break;

            case THURSDAY:
                System.out.println("today is " + today);
                break;

            case FRIDAY:
                System.out.println("today is " + today);
                break;

            case SATURDAY:
                System.out.println("today is " + today);
                break;
            default:
                break;
        }
        System.out.println("today is " + today);

        for (weekdays d : weekdays.values())
            System.out.println(d);

    }
}
