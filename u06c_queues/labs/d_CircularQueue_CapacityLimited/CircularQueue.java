import java.util.NoSuchElementException;
import java.util.Arrays;


public class CircularQueue<T> implements Queue<T>
{
   private T[] ray;
   int head = 0;
   int tail = -1; //when it is -1 then size() == 0
   
   public CircularQueue() {
      this(5);
   }
   
   @SuppressWarnings("unchecked")
   public CircularQueue(int size) {
      ray = (T[]) new Object[size];
   }
   
   public T peek() throws NoSuchElementException {
      if(isEmpty())
         throw new NoSuchElementException();
      return ray[head];
   }
   
   public void enqueue(T item) throws FullQueueException {
      if(isFull())
         throw new FullQueueException();
      if(size() == 0) {
         ray[head] = item;
         tail = head;
      }
      else {
         tail++;
         tail %= ray.length;
         ray[tail] = item;
      }
   }
   
   public T dequeue() throws java.util.NoSuchElementException {
      if(isEmpty())
         throw new NoSuchElementException();
      if(size() == 1)
         tail = -1;
      T obj = ray[head];
      head++;
      head %= ray.length;
      return obj;
   }
   
   public int size() {
      if(tail == -1)
         return 0;
      if(tail < head)
         return ray.length - (head - tail - 1);
      return 1 + tail - head;
   }
   
   public boolean isEmpty() {
      return size() == 0;
   }
   
   public boolean isFull() {
      return size() == ray.length;
   }
   
   public void clear() {
      head = 0;
      tail = -1;
      Arrays.fill(ray, null);
   }
   
   public Object[] toArray() {
      Object[] objRay = new Object[size()];
      if(size() == 0)
         return objRay;
      if(size() == 1) {
         objRay[0] = ray[head];
         return objRay;
      }
      if(head < tail) {
         for(int i = head; i <= tail; i++)
            objRay[i - head] = ray[i];
         return objRay;
      }
      //tail < head
      for(int i = head; i < ray.length; i++)
         objRay[i - head] = ray[i];
      for(int i = 0; i <= tail; i++)
         objRay[i + ray.length - head] = ray[i];
      return objRay;
         
   }
   
   public T[] toArray(T[] inArray) {
      return inArray;
   }
   
   public String toString() {
      return Arrays.toString(toArray());
   }
}