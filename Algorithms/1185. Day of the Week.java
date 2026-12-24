public class Solution {

    public String dayOfTheWeek(int day, int month, int year) {
        String[] names = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        int sum = 4;
        for (int i = 1971; i < year; i++) sum += isLeapYear(i) ? 366 : 365;
        for (int m = 1; m < month; m++) sum += days[m - 1];

        return names[((month > 2 && isLeapYear(year) ? sum + 1 : sum) + day) % 7];
    }

    private boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

}
