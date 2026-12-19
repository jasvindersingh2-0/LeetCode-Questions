class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder prefix = new StringBuilder();
        boolean flag = false;
        for(String str : words){
            prefix.append(str);
            if(flag == false && prefix.toString().equals(s))flag = true;
        }
        return flag;
    }
}