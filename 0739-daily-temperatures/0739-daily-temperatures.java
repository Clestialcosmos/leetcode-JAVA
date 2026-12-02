import java.util.Stack;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int[] result = new int[temperatures.length];
        Stack<Integer> stk = new Stack<>();

        for (int i = 0; i < temperatures.length; i++) {

            while (!stk.isEmpty() && temperatures[i] > temperatures[stk.peek()]) {

                int index = stk.pop();
                result[index] = i - index;
            }

            stk.push(i);
        }

        return result;
    }
}