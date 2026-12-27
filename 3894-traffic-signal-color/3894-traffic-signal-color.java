class Solution {
    public String trafficSignal(int timer) {
        // String a = "Green";
        // String b = "Orange";
        // String c = "Red";
        // String d = "Invalid";
        if(timer == 0){
            return "Green";
        }else if(timer == 30){
            return "Orange";
        }else if(timer > 30 & timer <= 90){
            return "Red";
        }
        else{
            return "Invalid";
        }
        
    }
}