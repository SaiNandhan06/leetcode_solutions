class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;
        int childrenRemaining = numChildren + 1;
        while(true){
            int adultCandies = 4;
            int childrenCandies = 8;
            
            if(numAdults < 4){
                childrenCandies += (4 - numAdults);
            }
            if(numChildren < 8){
                adultCandies += (8 - childrenCandies);
            }

            numAdults = Math.max(0,numAdults - adultCandies);
            childrenRemaining -= childrenCandies;

            if(childrenRemaining <= 0){
                return time;
            }
            time += 5;
        }
    }
}
