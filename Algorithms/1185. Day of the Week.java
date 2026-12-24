public class Solution {

    public String dayOfTheWeek(int day, int month, int year) {
        String[] names = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        int sum = 4;
        for (int i = 1971; i < year; i++) sum += isLeapYear(i) ? 366 : 365;
        for (int i = 1; i < month; i++) sum += i == 2 && isLeapYear(year) ? days[i - 1] + 1 : days[i - 1];

        return names[(sum + day) % 7];
    }

    private boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

}
