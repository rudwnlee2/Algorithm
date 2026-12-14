import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  
        int n = Integer.parseInt(br.readLine());
        int count = 0;
        
        for(int i = 0; i < n; i++) {
            String line = br.readLine();
            
            boolean[] arr = new boolean[26];
            boolean check = true;
            
            int temp = line.charAt(0) - 'a';
            arr[temp] = true;
            
            for(int j = 1; j < line.length(); j++) {
                int current = line.charAt(j) - 'a';
                
                if (temp != current) {
                    if(arr[current]) {
                        check = false;
                        break;
                    }
                    
                    arr[current] = true;
                    temp = current;
                }
            }
            
            if(check) count++;
        }
  
        System.out.println(count);
    }
}