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
    public int minMeetingRooms(List<Interval> intervals) {
        int n=intervals.size();
        int[]start=new int[n];
        int[]end=new int[n];
        for(int i=0;i<intervals.size();i++){
        start[i]=intervals.get(i).start;
        end[i]=intervals.get(i).end;
        }
        int i=0;
        int j=0;
        int count=0;
        int maxi=0;
        Arrays.sort(start);
        Arrays.sort(end);
        while(i<n&&j<n){
            if(start[i]<end[j]){
                i++;
                count++;
            }
            else{
                j++;
                count--;
            }
            maxi=Math.max(maxi,count);
        }
        return maxi;
    }
}
