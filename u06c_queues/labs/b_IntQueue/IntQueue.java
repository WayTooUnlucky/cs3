//© A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date -
//Class -
//Lab  -

//ArrayList of ints
//or
//array of ints

import java.util.ArrayList;
import static java.lang.System.*;
import java.util.Queue;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Arrays;

public class IntQueue extends AbstractCollection<Integer> implements Queue<Integer>
{
	//pick your storage for the queue
	//you can use the an array or an ArrayList

	//option 1
	private int[] rayOfInts;
	private int numInts;

	//option 2
	//private ArrayList<Integer> listOfInts;

	public IntQueue()
	{
      rayOfInts = new int[10];
      numInts = 0;
	}
   public boolean offer(Integer item) {
      if(numInts == rayOfInts.length)
         return false;
      rayOfInts[numInts++] = item;
      return true;
   }
   public Integer poll() {
      if(numInts == 0)
         return null;
      int head = rayOfInts[0];
      for(int i = 1; i < numInts; i++)
         rayOfInts[i - 1] = rayOfInts[i];
      numInts--;
      return Integer.valueOf(head);
   }
   public Integer peek() {
      if(numInts == 0)
         return null;
      return Integer.valueOf(rayOfInts[0]);
   }
   public Integer element() {
      if(peek() == null)
         throw new NoSuchElementException("queue epty");
      return peek();
   }
   public int size() {
      return numInts;
   }
   public Iterator<Integer> iterator() {
      return null;
   }
	public void add(int item)
	{
      offer(item);
	}

	public Integer remove()
	{
      if(poll() == null)
         throw new NoSuchElementException("queue epty");
		return poll();
	}

	public boolean isEmpty()
	{
		return numInts == 0;
	}

	public String toString()
	{
      String output = "[";
      for(int i = 0; i < numInts; i++)
         
		return Arrays.toString(rayOfInts);
	}
}
