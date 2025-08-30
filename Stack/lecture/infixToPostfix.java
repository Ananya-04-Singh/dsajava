package Stack.lecture;
import java.util.Stack;
public class infixToPostfix {
    public static void main(String[] args) {
                 String s = "9-(5+3)*4/6";
                        Stack <String> val = new Stack <>();
                        Stack <Character> op = new Stack<>();
                
                        for(int i=0 ; i<s.length() ; i++){
                
                            char ch = s.charAt(i);
                            int ascii = (int) ch;
                
                            if(ascii >= 48 && ascii <= 57 ) {
                                String t = "" + ch;
                                 val.push(t);
                            }
                
                            else if(op.isEmpty() || ch == '(' || op.peek() == '(')  op.push(ch);
                
                            else if(ch == ')'){
                                while (op.peek() != '('){
                                    //work
                                    String v2 = val.pop();
                                    String v1 = val.pop();
                                    char o = op.pop();
                                    String t = v1 + v2 + o ;
                                    val.push(t);
                                }
                                op.pop(); //'(' remove kr rhee
                            }
                            else {
                                if(ch == '*' || ch == '/'){
                                    //checking what is at the peek
                                 if(op.peek() == '*' || op.peek() == '/'){
                                    //work
                                     String v2 = val.pop();
                                    String v1 = val.pop();
                                    char o = op.pop();
                                    String t = v1 + v2 + o;
                                    val.push(t);
                                    op.push(ch);
                                } 
                                    else op.push(ch);
                            }
                           
                                if(ch == '+' || ch == '-'){
                                  //work
                                    String v2 = val.pop();
                                    String v1 = val.pop();
                                    char o = op.pop();
                                    String t = v1 + v2 + o;
                                    val.push(t);
                                    op.push(ch);
                                }
                                }
                            }
                        while(val.size()>1) {
                            //work
                             String v2 = val.pop();
                                    String v1 = val.pop();
                                    char o = op.pop();
                                    String t = v1 + v2 + o ;
                                    val.push(t);
                                }
                                s = val.pop();
                        System.out.println(s);
                            }
            
        }
