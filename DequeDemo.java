import java.util.ArrayDeque;
import java.util.Deque;

public class DequeDemo 
{
    public static void main(String[] args) 
    {
        DemoDeque();
    }
    
    public static void DemoDeque()
    {
        Deque<Integer> myqueue = new ArrayDeque<Integer>() ;

        //Insertion
        myqueue.push(10);
        System.out.println(myqueue);

        //Methods return true or false
        myqueue.offer(2);//return boolean
        System.out.println(myqueue);

        myqueue.offerFirst(3);
        System.out.println(myqueue);

        myqueue.offerLast(4);
        System.out.println(myqueue);

        //If empty return null
        System.out.println(myqueue.poll());

        System.out.println(myqueue.pollFirst());

        System.out.println(myqueue.pollLast());

        myqueue.add(5);//throws exception
        System.out.println(myqueue);

        myqueue.addFirst(6);
        System.out.println(myqueue);

        myqueue.add(7);
        System.out.println(myqueue);
        
        System.out.println(myqueue.remove());

        System.out.println(myqueue.removeFirst());

        System.out.println(myqueue.removeLast());

        myqueue.push(10);

        System.out.println(myqueue.pop());

        System.out.println(myqueue.peek());        

    }
}
