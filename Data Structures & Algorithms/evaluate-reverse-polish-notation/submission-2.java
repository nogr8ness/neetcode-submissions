class Solution {
    public int evalRPN(String[] tokens) {
        
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < tokens.length; i++) {
            if(!tokens[i].equals("+") && !tokens[i].equals("-") && 
                !tokens[i].equals("*") && !tokens[i].equals("/")) {
                    stack.push(Integer.valueOf(tokens[i]));
                }
            else {
                //Addition
                if(tokens[i].equals("+")) {
                    int num1 = stack.pop();
                    int num2 = stack.pop();
                    stack.push(num1 + num2);
                }

                //Subtraction
                else if(tokens[i].equals("-")) {
                    int num1 = stack.pop();
                    int num2 = stack.pop();
                    stack.push(num2 - num1);
                }

                //Multiplication
                else if(tokens[i].equals("*")) {
                    int num1 = stack.pop();
                    int num2 = stack.pop();
                    stack.push(num1 * num2);
                }

                //Division
                else if(tokens[i].equals("/")) {
                    int num1 = stack.pop();
                    int num2 = stack.pop();

                    System.out.println("num1: " + num1 + " num2: " + num2);

                    stack.push(num2 / num1);
                }
            }
        }

        return stack.pop();
    }
}
