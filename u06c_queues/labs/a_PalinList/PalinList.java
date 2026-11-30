import java.util.Deque;
import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;

public class PalinList {
   // Use a queue and stack to determine whether the string
   // represents a palindrome.
   public static boolean isPalin2(String list) {
      Stack<String> stack = new Stack<>();
      Queue<String> queue = new LinkedList<String>();
      for(String s : list.split(" ")) {
         stack.push(s);
         queue.add(s); //oor queue.offer(s);
      }  
      while(!queue.isEmpty())
         if(!queue.poll().equals(stack.pop()))
            return false;
      return true;
   }
   
   /* Once you've implemented isPalin using a stack and queue,
    * try to do so using just a stack. Then try using a deque.
    */
   public static boolean isPalin(String list) {
      Stack<String> stack = new Stack<>();
      Queue<String> queue = new LinkedList<String>();
      for(String s : list.split(" ")) {
         stack.push(s);
         queue.offer(s);
      }
      while(!queue.isEmpty())
         if(!queue.remove().equals(stack.pop()))
            return false;
      return true;
   }
}