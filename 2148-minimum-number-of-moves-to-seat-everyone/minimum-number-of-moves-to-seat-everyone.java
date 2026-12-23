class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int i=0;
        int cnt=0;
        while(i<seats.length)
        {
            cnt+=Math.abs(seats[i]-students[i]);
            i++;
        }
        return cnt;
    }
}