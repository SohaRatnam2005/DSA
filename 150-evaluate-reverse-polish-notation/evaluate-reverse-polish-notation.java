class Solution {
    public int evalRPN(String[] tokens) {
     Stack<Integer> stack = new Stack<>();
     for(String token : tokens ){
        if(!stack.isEmpty() && token.equals("+")){
            int first = stack.pop();
            int second = stack.pop();
            stack.push(first + second);
        }
        else if(!stack.isEmpty() && token.equals("*")){
            int first = stack.pop();
            int second = stack.pop();
            stack.push(first * second);
        }
        else if(!stack.isEmpty() && token.equals("-")){
            int first =  stack.pop();
            int second = stack.pop();
            stack.push(second - first);
        }
        else if(!stack.isEmpty() && token.equals("/")){
            int first = stack.pop();
            int second = stack.pop();
            int ans = first == 0 ? 0 : second / first ;
            stack.push(ans);
        }
        else{
            stack.push(Integer.parseInt(token));
        }
     }
    return stack.pop();
    }
}