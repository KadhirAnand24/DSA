class Solution {
    public int[] searchRange(int[] nums, int target) {
        int size =nums.length;

        int low =0;
        int high=size-1;
        int[] result = new int[]{-1,-1};
        int middle =0;
        
        while(low <= high){
            middle = low +(high -low)/2;

            if(nums[middle] == target){
                break;
            }else if(nums[middle] <target){
                low =middle +1;
            }else{
                high = middle-1;
            }
        }
        // when the target is not found
        if(low > high) return result;

        // current range for first occurnace is low and middle
        int tempHigh =middle;
        int tempLow = low;
        int firstOccuredAt =middle;
        while(tempLow <=tempHigh){
            int tempMiddle = tempLow + (tempHigh-tempLow)/2;
            if(nums[tempMiddle]==target ){
                firstOccuredAt = tempMiddle;
                // should move toward left to find the firstoccurance
                tempHigh = tempMiddle-1;
            }else if(nums[tempMiddle] < target){
                tempLow = tempMiddle +1;
            }else{
                 tempHigh = tempMiddle-1;
            }
        }   

        result[0] = firstOccuredAt;
        

        // current range for last occurnace is middle and middle

        tempHigh =high;
        tempLow = middle;
        int lastOccuredAt=middle;

        while(tempLow <=tempHigh){
            int tempMiddle = tempLow +(tempHigh-tempLow)/2;

            if(nums[tempMiddle] == target){
                lastOccuredAt =tempMiddle;
                // should move towards right to find the last occurance
                tempLow = tempMiddle+1;
            }else if(nums[tempMiddle] < target){
                tempLow =tempMiddle +1;
            }else{
                tempHigh = tempMiddle-1;
            }
        }

        result[1] =lastOccuredAt;

        return result;
    }

}