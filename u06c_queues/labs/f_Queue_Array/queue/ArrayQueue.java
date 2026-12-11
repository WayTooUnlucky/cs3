package queue;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class ArrayQueue<T> implements Queue<T> {
   
   private T[] list;
   private int size;
   
   @SuppressWarnings("unchecked")
   public ArrayQueue() {
      list = (T[])new Object[10];
      size = 0;
   }
   
   @SuppressWarnings("unchecked")
   public ArrayQueue(int capactiy) {
      list = (T[])new Object[capactiy];
      size = 0;
   }
   
	public void enqueue(T item) throws FullQueueException {
      if(full())
         throw new FullQueueException();
      list[size++] = item;
   }
	
	public T dequeue(){
      if(empty())
//          return null;
         throw new NoSuchElementException();
      T temp = list[0];
      for(int i = 0; i < size - 1; i++)
         list[i] = list[i + 1];
      list[size - 1] = null;
      size--;
      return temp;
   }
	
	public T peek() {
      if(empty())
         return null;
      return list[0];
   }
	
	public boolean empty() {
      return size == 0;
   }
	
	public boolean full() {
      return size == list.length;
   }
		
	public void clear() {
      size = 0;
      for(int i = 0; i < list.length; i++)
         list[i] = null;
   }
	
	public Object[] toArray() {
      Object[] ray = new Object[size];
      for(int i = 0; i < size; i++)
         ray[i] = list[i];
      return ray;
   }
   
   public String toString() {
      String output = "[";
      for(int i = 0; i < size; i++)
         if(i != size - 1)
            output += list[i] + ", ";
         else
            output += list[i];
      return output + "]";
   }
}