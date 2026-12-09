/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {

        if(intervals.size() <= 1) return true;

        intervals.sort((a,b) -> Integer.compare(a.end, b.end));

        int count = 0;

        for(int i = 1; i < intervals.size(); i++) {

            Interval arr = intervals.get(i-1);

            int end = arr.end;
            int start = intervals.get(i).start;

            if(end > start) {
                count++;
            }
        }

        return count == 0;
    }
}
