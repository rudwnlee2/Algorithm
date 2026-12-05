import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int t = Integer.parseInt(br.readLine());
		
		StringBuilder sb = new StringBuilder();
		
		for(int i = 0; i < t; i++) {
		    String temp = br.readLine();
		    
		    if(temp.length() % 2 != 0) {
		        sb.append("NO").append("\n");
		        continue;
		    }
		    
		    Stack<Character> stack = new Stack<>();
		    
		    boolean check = true;
		    for(int j = 0; j < temp.length(); j++) {
		        if(stack.isEmpty()) {
		            if(temp.charAt(j) == ')') {
		                check = false;
		                break;
		            }
		            
		            stack.push('(');
		        } else {
		            if(temp.charAt(j) == ')') {
    		            stack.pop();
    		        } else {
    		            stack.push('(');
    		        }
		        }
		        
		    }
		    
		    if(!check || !stack.isEmpty()) {
		        sb.append("NO").append("\n");
		        continue;
		    }
		    
		    sb.append("YES").append("\n");
		}
		
		System.out.println(sb);
	}
}