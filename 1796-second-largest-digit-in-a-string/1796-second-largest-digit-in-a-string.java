class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int f=-1,sec=-1;
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(c>=0 && c<='9'){
                int num=c-'0';
                if(num>f){
                    sec=f;
                    f=num;
                }
                else if(num>sec && num!=f){
                    sec=num;
                }
            }
        }
        return sec;
    }
}