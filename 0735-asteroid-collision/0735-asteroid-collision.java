class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for(int a: asteroids){
            
            boolean remain = true;

            while(!stack.isEmpty() && a <0 && stack.peek() > 0){
                if(stack.peek() == -a){
                    stack.pop();
                    remain = false;
                    break;
                } else if(stack.peek() > -a){
                    remain = false;
                    break;
                } else{
                    stack.pop();
                    continue;
                }
            }
            if(remain){
                stack.push(a);
            }
            
        }
        int[] res = stack.stream().mapToInt(Integer::intValue).toArray();
        return res;

    }
}