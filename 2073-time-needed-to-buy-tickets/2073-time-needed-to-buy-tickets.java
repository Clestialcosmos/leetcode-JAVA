class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q1 = new LinkedList<>();
        for(int i = 0;i<tickets.length;i++){
            q1.add(i);
        }
        int time = 0;
        while(tickets[k] > 0){
            int a = q1.remove();
            tickets[a]--;
            time++;
            if(tickets[a] > 0) q1.add(a);
        }
        return time;
    }
}