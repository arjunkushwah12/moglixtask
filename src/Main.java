import java.util.*;
public class Main {

    public static int lengthOfValidString(String str)
    {

        // (())

        int j=0;
        int count=0;
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<str.length();i++)
        {
            char ch = (char)str.charAt(i);
            if(i==j && ch==')')
            {
                continue;
            }
            else if(ch=='('&& i != str.length()-1)
            {
                stack.push(ch);
            }
            else if(ch==')' && !stack.isEmpty())
            {
                count+=2;

                stack.pop();
            }
        }


        return count;

    }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("enter the string");
        Scanner sc = new Scanner(System.in);
        String str =  sc.nextLine();
        int len = Main.lengthOfValidString(str);
        System.out.println(len);
    }
}