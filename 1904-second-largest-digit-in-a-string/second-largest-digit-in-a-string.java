class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;

        List<Integer> distinct = new ArrayList<>();

        for(int i = 0; i < s.length(); i++) {
            int num = s.charAt(i) - '0';
            if(num > 9) continue;

            if(!distinct.contains(num))
                distinct.add(num);
        }

        for (int num: distinct) {
            if(first < num) {
                second = first;
                first = num;
            } else if(second < num) {
                second = num;
            }
        }

        return second;
    }
}