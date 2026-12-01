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
      this(16);
   }
   
   public CappedIntQueue(int size) {
      myQueue = new Integer[size];
   }
   
   // Returns the number of elements, not the capacity.
   public int size() {
      return size;
   }

   public boolean offer(Integer item) { 
      if(size == myQueue.length)
         return false;
      myQueue[size++] = item;
      return true;
   }

   public Integer poll() {
      if(size == 0)
         return null;
      Integer head = myQueue[0];
      for(int i = 1; i < size; i++)
         myQueue[i - 1] = myQueue[i];
      size--;
      return head;
   }

   public Integer peek() {
      if(size == 0)
         return null;
      return myQueue[0];
   }
   
   // This should call offer() and throw an exception when offer returns false.
   public boolean add(Integer item) {
      if(!offer(item))
         throw new IllegalStateException();
      return true;
   }

   // This should call poll() and throw an exception when offer returns null.
   public Integer remove() {
      Integer poll = poll();
      if(poll == null)
         throw new NoSuchElementException();
      return poll;
   }

   // This should call peek() and throw an exception when offer returns null.
   public Integer element() {
      if(peek() == null)
         throw new NoSuchElementException();
      return peek();
   }

   public boolean isEmpty() {
      return size == 0;
   }
   
   // Loop thru array and store null everywhere.
   public void clear() {
      Arrays.fill(myQueue, null);
      size = 0;
   } 
   
   public String toString() {
      String output = "[";
      for(int i = 0; i < size; i++) {
         output += myQueue[i];
         if(i < size - 1)
            output += ", ";
      }
      return output + "]";
   }

   public Iterator<Integer> iterator() {
      return new IntQueueIterator();
   }
    
   class IntQueueIterator implements Iterator<Integer> {
      private int currentIndex = 0;
   
       // prevent creating a synthetic constructor
      IntQueueIterator() { }
   
      @Override
      public boolean hasNext() {
         return currentIndex < size;
      }
   
      @Override
      public Integer next() {
         if(hasNext())
            return myQueue[currentIndex++];
         throw new NoSuchElementException();
      }
   
      @Override
      public void remove() {
         throw new UnsupportedOperationException("Remove operation is not supported.");
      }
   }
}