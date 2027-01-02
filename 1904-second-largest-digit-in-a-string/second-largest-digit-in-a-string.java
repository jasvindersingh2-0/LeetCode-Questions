class Solution {
    public int secondHighest(String s) {
        int large = -1;
        int second = -1;
        for(char c : s.toCharArray()){
            int num = c - '0';
            if(num>=0 && num <=9){
                if(num>large){
                    second = large;
                    large = num;
                }
                else if(num<large && num>second)second = num;
            }
        }
        return second;

    }
}