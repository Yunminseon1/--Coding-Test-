import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Solution {
    public static void main(String[] args) throws IOException {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
         String str = br.readLine();
        
         StringBuilder sb = new StringBuilder(str.length() * 2);
           for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i)).append('\n');
        }
        System.out.print(sb);
    }
}