class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> ans = new Stack<>();
        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("C")){
              if(!ans.isEmpty()){
                ans.pop();
                }
              }else if(operations[i].equals("+")){
                if(!ans.isEmpty()){
                    int value = ans.pop();
                    int value2 =0;
                    if(!ans.isEmpty()){
                       value2 = ans.peek();

                    }
                    value2=value2+value;
                    ans.push(value);
                    ans.push(value2);
                    }
                }
              else if(operations[i].equals("D")){
                int value =0;
                if(!ans.isEmpty()){
                    value = ans.peek()*2;
                }
                ans.push(value);
              }  
            else{
                int num = Integer.parseInt(operations[i]);
                ans.push(num);
            }
        }

        int total = 0;
        while(!ans.isEmpty()){
            total+=ans.pop();
        }
        return total;
    }
}