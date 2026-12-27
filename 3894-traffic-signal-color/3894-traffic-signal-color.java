class Solution {
    public String trafficSignal(int timer) {

        String result = "";

        if(timer == 0){
            result = "Green";
        }else if(timer == 30){
            result = "Orange";
        }else if(timer <= 90 && timer > 30){
            result = "Red";
        }else{
            result = "Invalid";
        }

        return result;
        
    }
}