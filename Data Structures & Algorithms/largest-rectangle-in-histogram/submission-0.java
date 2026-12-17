class Solution {
    public int largestRectangleArea(int[] heights) {
         int n = heights.length, max = 0, top = -1;
        int[] stack = new int[n];

        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : heights[i]; // sentinel flushes the stack

            while (top >= 0 && heights[stack[top]] >= h) {
                int height = heights[stack[top--]];
                int width = (top < 0) ? i : i - stack[top] - 1;
                max = Math.max(max, height * width);
            }

            if (i < n) stack[++top] = i;
        }
        return max;
    }
}
