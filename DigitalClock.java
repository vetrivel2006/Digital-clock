public class DigitalClock {
    public static void main(String[] args) {

        int hour = 0;
        int minute = 0;
        int second = 0;

        while (true) {

            System.out.printf("%02d:%02d:%02d\n", hour, minute, second);

            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                e.printStackTrace();
            }

            second++;

            if (second == 60) {
                second = 0;
                minute++;
            }

            if (minute == 60) {
                minute = 0;
                hour++;
            }

            if (hour == 12) {
                hour = 0;
            }
        }
    }
}




