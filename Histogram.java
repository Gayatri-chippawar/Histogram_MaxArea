package Stack;

import java.util.Stack;

public class Histogram {
    public static int[] nextSmallerLeft(int arr[]){
        Stack<Integer> s = new Stack<>();
        int[] res = new int[arr.length];

        for (int i=0; i<arr.length; i++){
            while (!s.isEmpty() && arr[i]<=arr[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                res[i] = -1;
            }
            else {
                res[i] = s.peek();
            }
            s.push(i);
        }
        return res;
    }

    public static int[] nextSmallerRight(int arr[]){
        Stack<Integer> s = new Stack<>();
        int[] res = new int[arr.length];

        for (int i=arr.length-1; i>=0; i--){
            while (!s.isEmpty() && arr[i]<=arr[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                res[i] = arr.length;
            }
            else {
                res[i] = s.peek();
            }
            s.push(i);
        }
        return res;
    }
    public static int getMaxArea(int heights[]){
        int[] nextLeft = nextSmallerLeft(heights);
        int[] nextRight = nextSmallerRight(heights);
        int maxArea = Integer.MIN_VALUE;

        for(int i=0; i<heights.length; i++){
            int width = nextRight[i]-nextLeft[i]-1;
            int area = heights[i]*width;
            maxArea = Math.max(maxArea,area);
        }
        return maxArea;
    }
    public static void main(String[] args) {

        int heights[] = {2,1,5,6,2,3};
        System.out.println( getMaxArea(heights));

    }
}
