import java.util.Arrays;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Queue;
import java.util.NoSuchElementException;

public class CappedIntQueue extends AbstractCollection<Integer> implements Queue<Integer>
{
   private Integer[] myQueue;
   int size = 0;
   
   // No-arg constructor should use a default size of 16.
   public CappedIntQueue() {

   }
   
   public CappedIntQueue(int size) {

   }
   
   // Returns the number of elements, not the capacity.
   public int size() {
      return 0;
   }

   public boolean offer(Integer item) { 
      return false;
   }

   public Integer poll() {
      return null;
   }

   public Integer peek() {
      return null;
   }
   
   // This should call offer() and throw an exception when offer returns false.
   public boolean add(Integer item) {
      return false;
   }

   // This should call poll() and throw an exception when offer returns null.
   public Integer remove() {
      return null;
   }

   // This should call peek() and throw an exception when offer returns null.
   public Integer element() {
      return null;
   }

   public boolean isEmpty() {
      return false;
   }
   
   // Loop thru array and store null everywhere.
   public void clear() {
   } 
   
   public String toString() {
      return Arrays.toString(myQueue);
   }

   public Iterator<Integer> iterator() {
      return null;
   }
    
   class IntQueueIterator implements Iterator<Integer> {
      private int currentIndex = 0;
   
       // prevent creating a synthetic constructor
      IntQueueIterator() { }
   
      @Override
      public boolean hasNext() {
         return false;
      }
   
      @Override
      public Integer next() {
         return null;
      }
   
      @Override
      public void remove() {
         throw new UnsupportedOperationException("Remove operation is not supported.");
      }
   }
}