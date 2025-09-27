package com.bparashar.learningtime.dsa.basic;

public class ShortestPath {
    public static void main(String[] args) {
        String path = "WNEENESENNN";
        String path1 = "NS";
        System.out.println(getShortestPath(path1));
    }

    public static float getShortestPath(String path) {
        int x = 0, y=0;
        for(int i = 0; i<path.length(); i++) {
            char direction = path.charAt(i);
             if(direction == 'S') {
                 y--;
             }
             if (direction == 'N') {
                 y++;
             }
             if (direction == 'E') {
                 x++;
             }
             if (direction == 'W') {
                 x--;
             }
        } int x2 = x*x;
        int y2 = y*y;
        return (float)Math.sqrt(x2+y2) ;
    }

    //time complexity of this program is O(n) - The number of characters in the string will be the complextiy.

}
