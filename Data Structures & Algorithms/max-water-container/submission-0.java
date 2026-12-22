class Solution {
    public int maxArea(int[] heights) {
        int l = 0, r = heights.length-1;
        int area = 0;

        while(l<r){
            int length = r-l;
            int breadth = Math.min(heights[l],heights[r]);
            area = Math.max(area, length*breadth);

            if(heights[l]<heights[r]) l++;
            else r--;
        }
        return area;
    }
}
