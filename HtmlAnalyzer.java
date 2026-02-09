import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Stack;

public class HtmlAnalyzer {
    
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("URL connection error");
            return;
        }
        
        try {
            URL url = new URL(args[0]);
            BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));
            
            Stack<String> stack = new Stack<>();
            int maxLevel = 0;
            String resultText = "";
            
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                
                if (line.isEmpty()) continue;
                
                if (line.startsWith("</")) {
                    String tag = line.substring(2, line.length() - 1);
                    
                    if (stack.isEmpty() || !stack.pop().equals(tag)) {
                        System.out.println("malformed HTML");
                        reader.close();
                        return;
                    }
                } 
                else if (line.startsWith("<")) {
                    String tag = line.substring(1, line.length() - 1);
                    stack.push(tag);
                } 
                else {
                    int currentLevel = stack.size();
                    if (currentLevel > maxLevel) {
                        maxLevel = currentLevel;
                        resultText = line;
                    }
                }
            }
            
            reader.close();
            
            if (!stack.isEmpty()) {
                System.out.println("malformed HTML");
            } else {
                System.out.println(resultText);
            }
            
        } catch (Exception e) {
            System.out.println("URL connection error");
        }
    }
}
