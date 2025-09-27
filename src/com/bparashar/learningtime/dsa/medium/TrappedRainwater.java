package com.bparashar.learningtime.dsa.medium;

public class TrappedRainwater {
    public static int trappedRainwater(int height[]) { //TC - O(n)
        int n = height.length;
        //calculate the left max boundary - array
        int[] leftMax = new int[height.length];
        leftMax[0] =  height[0];
        for(int i = 1; i<height.length; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }
        //calculate the right max boundary - array
        int[] rightMax = new int[height.length];
        rightMax[n-1] = height[n-1];
        for(int i = n-2; i>=0; i--) {
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }
        int trappedWater = 0;
        //loop
        for(int i = 0; i<n; i++) {
            //calculate the waterLevel = min(leftMaxBoundary - rightMaxBoundary)
           int waterLevel = Math.min(leftMax[i], rightMax[i]);
            //trappedWater = waterLevel - height[i]
            trappedWater += waterLevel-height[i];
        }
        return  trappedWater;
    }
    public static void main(String[] args) {
        int height[] = { 4, 2, 0, 6, 3, 2, 5};
        System.out.println(trappedRainwater(height));

    }
}
