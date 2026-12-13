class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
         /*Each car is moving toward the same target, but a faster car cannot pass a slower car ahead of it. When it catches up, the two cars travel together as a fleet at the slower car’s speed.
         The key insight is to process cars from closest to the target to farthest away.*/
         int n = position.length;
         int[][] cars = new int[n][2];
         
         for(int i = 0;i<n;i++){
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
         }  
         Arrays.sort(cars, (a, b) -> Integer.compare(a[0], b[0]));
         int fleets = 0;
         double fleetTime = 0.0;
         for(int i = n-1;i>=0;i--){
            double time = (double)(target - cars[i][0]) / cars[i][1];
            if(time > fleetTime){
                fleets++;
                fleetTime = time;
            }
         }       
         return fleets;
    }
}