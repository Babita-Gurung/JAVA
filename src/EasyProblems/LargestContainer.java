package EasyProblems;

public class LargestContainer {
    public static int largestContainer(int[] height){
        int max_water;
        int left = 0;
        int right = height.length-1;
        int water;

        water = Math.min(height[0], height[height.length-1]) * ((height.length - 1));
        max_water = water;

        while(left < right){
            water = Math.min(height[left],height[right]) * (right-left);
            max_water = Math.max(max_water, water);
            if(height[left] < height[right]){
                left+=1;
            } else if (height[left] > height[right]){
                right-=1;
            } else {
                left+=1;
                right-=1;
            }
        }

        return max_water;
    }
}
