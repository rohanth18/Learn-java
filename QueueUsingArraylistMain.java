public class QueueUsingArraylistMain 
{
    public static void main(String[] args) 
    {
        QueueUsingArraylist queue = new QueueUsingArraylist(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();

        queue.enqueue(40);
        queue.enqueue(50);

        queue.display();

        queue.enqueue(60);

        System.out.println(queue.dequeue());

        queue.display();

        System.out.println(queue.peek());

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());

        
    }
    
}
