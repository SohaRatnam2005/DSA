class Solution {
    public int calPoints(String[] operations) {
      Stack<Integer> stack = new Stack<>();
      int sum = 0 ;
      for(String ch : operations){
        if(!stack.isEmpty() && ch.equals("+")){
           int first = stack.pop();
           int second = stack.pop();
           int ad = first + second ;
           stack.push(second);
           stack.push(first);
            stack.push(ad);
        }
        else if(!stack.isEmpty() && ch.equals("D")){
            int first = stack.pop();
            int db = 2 * first ;
            stack.push(first);
            stack.push(db);
        }
        else if(!stack.isEmpty() && ch.equals("C") ){
            stack.pop();
        }
        else{
            stack.push(Integer.parseInt(ch));
        }
      }  
      while(!stack.isEmpty()){
        sum+= stack.pop();
      }
      return sum ;
    }
}