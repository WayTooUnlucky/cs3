import java.util.ArrayList;
import java.util.Iterator;
import static java.lang.System.*;

public class CappedIntQueueRunner
{
   public static void main( String[] args )
   {
      out.println("Testing normal functionality:");
      CappedIntQueue test = new CappedIntQueue();
      test.add(5);
      test.add(7);
      test.add(9);
      out.println("The queue:  " + test);
      out.print("Testing iterator():  ");
      Iterator<Integer> itr = test.iterator();
      while (itr.hasNext()) {
         out.print(itr.next() + " ");
      }
      out.println("\n");
      out.println("isEmpty? --> " + test.isEmpty());
      out.println("remove() --> " + test.remove());
      out.println("peek()   --> " + test.peek());
      out.println("remove() --> " + test.remove());
      out.println("remove() --> " + test.remove());
      out.println("isEmpty? --> " + test.isEmpty());
      out.println("The queue:  " + test);
   }
   
   public static void main2(String[] args) {
      out.println("Testing behavior in exceptional circumstances: ");
      CappedIntQueue test = new CappedIntQueue(3);
      test.add(5);
      test.add(7);
      test.add(9);
      out.println("The queue is full:  " + test); 
      out.println("Let's attempt to add another element.");
      out.println("offer(8) should return false --> " + test.offer(8));
      out.println("add(8) should throw an exception:");
      //out.println("add(8) --> " + test.add(8));
      out.println();
      out.println("Let's test the clear() method, ensuring we can add new elements after clearing:");
      test.clear();
      out.println("The queue after clearing:  " + test);
      test.add(8);
      out.println("The queue after add(8):  " + test);
      test.poll();
      out.println("The queue after polling:  " + test);
      out.println();
      out.println("Now let's test polling/removing and peeking/elementing when the queue is empty.");
      out.println("poll() should return null --> " + test.poll());
      out.println("peek() should return null --> " + test.peek());
      out.println("remove() and element() should throw an exception:");      
      //out.println("remove() --> " + test.remove());
      //out.println("element() --> " + test.element());
   }
}
/*
Summary of Queue methods

         Throws exception	Returns special value
Insert	add(e)	         offer(e)
Remove	remove()	         poll()
Examine	element()	      peek()

*/