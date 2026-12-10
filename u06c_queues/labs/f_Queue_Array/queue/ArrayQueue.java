package queue;

import java.util.ArrayList;

public class ArrayQueue<T> implements Queue<T> {
   
   private T[] list;
   private int size;
   
   @SupressWarnings("unckecked")
   public ArrayQueue() {
      list = new (T[])Object[10];
      size = 0;
   }
   
   private void resize() {
   
   }
	public void enqueue(T item) {
      
   }
	
	public T dequeue();
	
	public T peek();
	
	public boolean empty();
	
	public boolean full();
		
	public void clear();
	
	public Object[] toArray();
}