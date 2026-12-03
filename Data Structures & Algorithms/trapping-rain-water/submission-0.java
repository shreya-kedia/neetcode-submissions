class Solution {
    public int trap(int[] height) {

        int totalWater = 0;
        int  left = 0,right = height.length-1, lmax = 0, rmax = 0;


        while(right>left){

            lmax= Math.max(lmax, height[left]);
            rmax= Math.max(rmax, height[right]);

            if(lmax < rmax){
                totalWater += lmax-height[left];
                left++;
            }
            else{
               totalWater += rmax-height[right];
                right--; 
            } 
               

            //System.out.println("totalWater: "+ totalWater);
           
        }

        return totalWater;
        
    }
}
