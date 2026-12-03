class Solution {
    public int maxArea(int[] heights) {
        int maxWater = 0;
        int  left = 0,right = heights.length-1;


        while(right>left){
            int width= right - left;
            int currWater = Math.min(heights[right], heights[left]) * width;

            // System.out.println("heights[right]: "+ heights[right]);
            // System.out.println("heights[left]: "+ heights[left]);
            // System.out.println("(right-left): " + width);

            // System.out.println("currWater: "+ currWater);       

            maxWater= Math.max(maxWater, currWater);
            //System.out.println("maxWater: "+ maxWater);
            if(heights[right]<heights[left]) right--;
            else left++;
        }

        return maxWater;
    }
}
