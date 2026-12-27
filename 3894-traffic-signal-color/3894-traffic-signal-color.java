class Solution {
    public String trafficSignal(int timer) {
        String a = "Green";
        String b = "Orange";
        String c = "Red";
        String d = "Invalid";
        if(timer == 0){
            return a;
        }else if(timer == 30){
            return b;
        }else if(timer > 30 & timer <= 90){
            return c;
        }
            return d;
        
    }
}