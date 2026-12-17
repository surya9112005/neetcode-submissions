class Solution {
    public String minWindow(String s, String t) {

        HashMap<Character,Integer> map = new HashMap<>();

        for(char ch : t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int n = s.length();

        HashMap<Character,Integer> map1 = new HashMap<>();

        int left = 0;
        int mini = Integer.MAX_VALUE;
        int start = 0;

        int required = map.size();
        int formed = 0;

        for(int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            map1.put(ch, map1.getOrDefault(ch, 0) + 1);

            if(map.containsKey(ch) &&
               map1.get(ch).intValue() == map.get(ch).intValue()) {
                formed++;
            }

            while(formed == required) {

                mini = Math.min(mini, i - left + 1);

                if(mini == i - left + 1) {
                    start = left;
                }

                char chi = s.charAt(left);

                map1.put(chi, map1.get(chi) - 1);

                if(map.containsKey(chi) &&
                   map1.get(chi) < map.get(chi)) {
                    formed--;
                }

                left++;
            }
        }

        return mini == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + mini);
    }
}